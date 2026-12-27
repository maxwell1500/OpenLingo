#!/usr/bin/env python3
"""Automated QA for the Spanish graded reading and grammar content.

Not a substitute for native review, but catches what a reviewer would catch first:
 1. LanguageTool (es) grammar/spelling check on every passage body and on each
    B1 grammar item with its correct option filled into the blank.
 2. spaCy Spanish lemmatisation + scope coverage: how much of each passage's
    vocabulary is in docs/curriculum-scope/es-*.tsv.
 3. Multilingual sentence-embedding triage of comprehension questions: flags
    items where the marked correct option is semantically less similar to the
    passage than a distractor.

Requires: pip install language-tool-python spacy sentence-transformers
          python -m spacy download es_core_news_sm
Run from anywhere:
    python duo-android/tools/curriculum/check_spanish_content.py
"""
from __future__ import annotations

import csv
import pathlib
import re
import sys
import unicodedata

ROOT = pathlib.Path(__file__).resolve().parents[3]
CURRICULUM = ROOT / "duo-android/app/src/main/java/com/openlingo/app/data/local/curriculum"
SCOPE = ROOT / "docs/curriculum-scope"

STR_RE = re.compile(r'"((?:[^"\\]|\\.)*)"')


def unescape(s: str) -> str:
    return s.replace('\\"', '"').replace('\\$', '$').replace('\\\\', '\\')


def strings(block: str) -> list[str]:
    return [unescape(m.group(1)) for m in STR_RE.finditer(block)]


def parse_passages():
    """Return list of dict(level, pid, title, body, questions)."""
    out = []
    # A1/A2 first batch
    text = (CURRICULUM / "SpanishReadingA1A2Data.kt").read_text(encoding="utf-8")
    for chunk in text.split("ReadingSpec(")[1:]:
        ss = strings(chunk)
        pid_m = re.search(r"passageId = (\d+)", chunk)
        if not pid_m or len(ss) < 2:
            continue
        pid = int(pid_m.group(1))
        title, body = ss[0], ss[1]
        qs = []
        for qm in re.finditer(r'Question\("((?:[^"\\]|\\.)*)",\s*"((?:[^"\\]|\\.)*)",\s*listOf\((.*?)\)\)', chunk):
            opts = strings("listOf(" + qm.group(3))
            qs.append((unescape(qm.group(1)), unescape(qm.group(2)), opts))
        level = "A1" if pid <= 910005 else "A2"
        out.append(dict(level=level, file="A1A2", pid=pid, title=title, body=body, questions=qs))

    # Additional A1/A2 batch + B1 batch
    for fname, default_level in [("SpanishReadingA1A2MoreData.kt", None), ("SpanishB1ReadingData.kt", "B1")]:
        text = (CURRICULUM / fname).read_text(encoding="utf-8")
        for chunk in text.split("Spec(")[1:]:
            ss = strings(chunk)
            if len(ss) < 2:
                continue
            m = re.match(r"\s*(\d+),\s*(\d+),", chunk)
            if not m:
                continue
            unit, pid = int(m.group(1)), int(m.group(2))
            title, body = ss[0], ss[1]
            qs = []
            for qm in re.finditer(
                r'q\("((?:[^"\\]|\\.)*)",\s*"((?:[^"\\]|\\.)*)",\s*"((?:[^"\\]|\\.)*)",\s*"((?:[^"\\]|\\.)*)"\)',
                chunk,
            ):
                opts = [unescape(qm.group(3)), unescape(qm.group(4))]
                qs.append((unescape(qm.group(1)), unescape(qm.group(2)), opts))
            level = default_level if default_level else ("A1" if unit <= 17 else "A2")
            out.append(dict(level=level, file=fname, pid=pid, title=title, body=body, questions=qs))

    # B2 graded reading: original + extension + stretch batches, questions are STORY challenges.
    for fname in ["SpanishB2VocabData.kt", "SpanishB2ExtensionVocabData.kt", "SpanishB2StretchVocabData.kt"]:
        text = (CURRICULUM / fname).read_text(encoding="utf-8")
        by_pid = {}
        for m in re.finditer(
            r'challenge\(id = \d+, lessonId = \d+, type = ChallengeType\.STORY, question = "((?:[^"\\]|\\.)*)",[^\n]*passageId = (\d+)\) \{(.*?)\n            \}',
            text,
            re.S,
        ):
            prompt = unescape(m.group(1))
            pid = int(m.group(2))
            opts = []
            correct_index = 0
            for om in re.finditer(r'option\(id = \d+, text = "((?:[^"\\]|\\.)*)", correct = (true|false)', m.group(3)):
                if om.group(2) == "true":
                    correct_index = len(opts)
                opts.append(unescape(om.group(1)))
            by_pid.setdefault(pid, []).append((prompt, opts, correct_index))
        for m in re.finditer(
            r'passage\(id = (\d+), title = "((?:[^"\\]|\\.)*)", body = "((?:[^"\\]|\\.)*)"',
            text,
        ):
            pid = int(m.group(1))
            qs = []
            for prompt, opts, correct_index in by_pid.get(pid, []):
                if opts and 0 <= correct_index < len(opts):
                    qs.append((prompt, opts[correct_index], [o for i, o in enumerate(opts) if i != correct_index]))
            out.append(dict(level="B2", file=fname, pid=pid, title=unescape(m.group(2)), body=unescape(m.group(3)), questions=qs))
    return out


def parse_b1_grammar():
    text = (CURRICULUM / "SpanishB1GrammarData.kt").read_text(encoding="utf-8")
    items = []
    for m in re.finditer(
        r'i\("((?:[^"\\]|\\.)*)",\s*"((?:[^"\\]|\\.)*)",\s*"((?:[^"\\]|\\.)*)",\s*"([^"]*)",\s*"((?:[^"\\]|\\.)*)",\s*"([^"]*)"\)',
        text,
    ):
        items.append(
            dict(
                prompt=unescape(m.group(1)),
                correct=unescape(m.group(2)),
                wrong1=unescape(m.group(3)),
                tag1=m.group(4),
                wrong2=unescape(m.group(5)),
                tag2=m.group(6),
            )
        )
    focus_by_block = {}
    for m in re.finditer(r'Spec\((\d+),\s*(\d+),\s*"([^"]*)",\s*"([^"]*)",\s*"((?:[^"\\]|\\.)*)",', text):
        focus_by_block[m.group(2)] = m.group(5)
    return items


def load_scope():
    scope = {}
    for level, name in [("A1", "es-a1.tsv"), ("A2", "es-a2.tsv"), ("B1", "es-b1.tsv"), ("B2", "es-b2.tsv")]:
        rows = []
        with open(SCOPE / name, encoding="utf-8") as f:
            next(f)
            for line in f:
                line = line.rstrip("\n")
                if line:
                    rows.append(line.split("\t")[0].lower())
        scope[level] = set(rows)
    return scope


def fold(s: str) -> str:
    return "".join(c for c in unicodedata.normalize("NFD", s.lower()) if unicodedata.category(c) != "Mn")


def extract_spanish_sentence(prompt: str) -> str | None:
    # Single-quoted Spanish clause containing the blank, e.g. 'Si ___ dinero, viajaría.'
    m = re.search(r"'([^']*___[^']*)'", prompt)
    if m:
        return m.group(1)
    if " -> " in prompt:
        tail = prompt.split(" -> ", 1)[1]
        return tail.split(" Which")[0].strip()
    if " Which" in prompt:
        head = prompt.split(" Which", 1)[0]
        head = re.sub(r"\s*\([^)]*\)\s*$", "", head).strip()
        if "___" in head:
            return head
    if "___" in prompt:
        return prompt.strip()
    return None


# Castilian Spanish (Spain) is the course standard. These are the common
# Latin-American-only forms checked against passages, B1 grammar items and scope lists.
DIALECT_MARKERS = {
    "carro": "coche", "computadora": "ordenador", "computador": "ordenador",
    "celular": "móvil", "jugo": "zumo", "platicar": "charlar",
    "enojarse": "enfadarse", "enojado": "enfadado", "estacionar": "aparcar",
    "manejar": "conducir", "acá": "aquí", "frutilla": "fresa",
    "maní": "cacahuete", "palta": "aguacate", "colectivo": "autobús",
    "subte": "metro", "heladera": "nevera", "remera": "camiseta",
    "frijol": "judía", "frijoles": "judías", "boleto": "billete",
    "papa": "patata",
}
DIALECT_RE = re.compile(r"\b(" + "|".join(re.escape(w) for w in DIALECT_MARKERS) + r")\b", re.IGNORECASE)
VOSEO_RE = re.compile(r"\b(vos|tenés|podés|querés|sabés|hacés|decís|venís|andá|mirá|escuchá|hablá|comé|viví)\b", re.IGNORECASE)


def check_example_punctuation() -> list[str]:
    """Lightweight punctuation and balance triage on Spanish example sentences."""
    path = SCOPE / "spanish-examples.tsv"
    if not path.is_file():
        return []
    issues: list[str] = []
    with path.open(encoding="utf-8", newline="") as stream:
        for line_no, row in enumerate(csv.DictReader(stream, delimiter="\t"), 2):
            sent = (row.get("sentence") or "").strip()
            if not sent:
                continue
            if sent.count("¿") != sent.count("?"):
                issues.append(f"line {line_no}: unbalanced ¿/? in {sent!r}")
            if sent.count("¡") != sent.count("!"):
                issues.append(f"line {line_no}: unbalanced ¡/! in {sent!r}")
            if sent.endswith(","):
                issues.append(f"line {line_no}: trailing comma in {sent!r}")
            elif sent[-1] not in ".?!»\"'…)":
                issues.append(f"line {line_no}: missing end punctuation in {sent!r}")
    return issues


def main() -> int:
    if hasattr(sys.stdout, "reconfigure"):
        sys.stdout.reconfigure(encoding="utf-8", errors="replace")
    import language_tool_python
    import spacy
    from sentence_transformers import SentenceTransformer
    from sentence_transformers.util import cos_sim

    print("Loading models...")
    nlp = spacy.load("es_core_news_md")
    tool_es = language_tool_python.LanguageTool("es")
    embedder = SentenceTransformer("sentence-transformers/paraphrase-multilingual-MiniLM-L12-v2")

    passages = parse_passages()
    scope = load_scope()
    cumulative = {
        "A1": scope["A1"],
        "A2": scope["A2"],
        "B1": scope["B1"],
        "B2": scope["B2"],
    }
    folded = {lvl: {fold(w) for w in words} for lvl, words in cumulative.items()}

    print(f"\n=== LanguageTool Spanish: passage bodies ({len(passages)} passages) ===")
    # Rules reviewed as false positives for this corpus (style preferences or
    # grammar misreads), kept out of the error count:
    #  LAS_NUMBER_MALE: "a las diez" (feminine plural time expression) is correct.
    #  MONOSILABOS: "rió" (preterite of reír) is two syllables and takes the accent.
    #  PORQUE: causal "porque" is correct here; the rule misreads the clause.
    #  AGREEMENT_POSTPONED_ADJ: "llegamos cansados" agrees with the plural subject.
    #  CAPITALIZATION_AFTER_QUESTION_MARK: quoted question mid-sentence (preguntar «¿...?» puede).
    #  COMMA_MARCADOR_DISCURSIVO: "En los últimos años ha crecido" is a time phrase, not a discourse marker.
    ignored_rules = {
        "LAS_NUMBER_MALE", "MONOSILABOS", "PORQUE", "AGREEMENT_POSTPONED_ADJ",
        "CAPITALIZATION_AFTER_QUESTION_MARK", "COMMA_MARCADOR_DISCURSIVO",
    }
    lt_total = 0
    lt_ignored = 0
    for p in passages:
        matches = tool_es.check(p["body"])
        kept = []
        for m in matches:
            if m.rule_id in ignored_rules:
                lt_ignored += 1
            else:
                kept.append(m)
        matches = kept
        if matches:
            lt_total += len(matches)
            print(f"\n[{p['level']} {p['pid']} {p['title']}]")
            for m in matches:
                ctx = p["body"][max(0, m.offset - 25): m.offset + m.error_length + 25].replace("\n", " ")
                print(f"  {m.rule_id}: {m.message} | '{m.matched_text}' -> {m.replacements[:3]} | ...{ctx}...")
    print(f"Passage LanguageTool matches: {lt_total} (ignored reviewed false positives: {lt_ignored})")

    print("\n=== LanguageTool Spanish: B1 grammar items with the correct form filled in ===")
    grammar_items = parse_b1_grammar()
    g_total = 0
    for idx, item in enumerate(grammar_items):
        sent = extract_spanish_sentence(item["prompt"])
        if not sent:
            continue
        filled = re.sub(r"_{2,}", item["correct"], sent)
        matches = tool_es.check(filled)
        # Ignore pure style/punctuation rules that are not errors for a sentence fragment.
        hard = [m for m in matches if m.rule_id not in {"UPPERCASE_SENTENCE_START", "PUNTO_FINAL"}]
        if hard:
            g_total += len(hard)
            print(f"  [{idx}] {filled}")
            for m in hard:
                print(f"     {m.rule_id}: {m.message} | '{m.matched_text}' -> {m.replacements[:3]}")
    print(f"Grammar filled-sentence LanguageTool matches: {g_total}")

    print("\n=== Castilian Spanish dialect lint ===")
    dialect_hits = []
    for p in passages:
        for m in DIALECT_RE.finditer(p["body"]):
            # "efecto colectivo" is standard Castilian (adjective), not the Latin American bus noun.
            if m.group(0).lower() == "colectivo" and "efecto colectivo" in p["body"].lower():
                continue
            dialect_hits.append(f"passage {p['pid']} {p['title']}: '{m.group(0)}' -> {DIALECT_MARKERS[m.group(0).lower()]}")
        for m in VOSEO_RE.finditer(p["body"]):
            dialect_hits.append(f"passage {p['pid']} {p['title']}: voseo '{m.group(0)}'")
    for idx, item in enumerate(grammar_items):
        blob = " ".join([item["prompt"], item["correct"], item["wrong1"], item["wrong2"]])
        for m in DIALECT_RE.finditer(blob):
            dialect_hits.append(f"B1 grammar[{idx}]: '{m.group(0)}' -> {DIALECT_MARKERS[m.group(0).lower()]}")
        for m in VOSEO_RE.finditer(blob):
            dialect_hits.append(f"B1 grammar[{idx}]: voseo '{m.group(0)}'")
    for lvl, name in [("A1", "es-a1.tsv"), ("A2", "es-a2.tsv"), ("B1", "es-b1.tsv"), ("B2", "es-b2.tsv")]:
        with open(SCOPE / name, encoding="utf-8") as f:
            next(f)
            for line in f:
                lemma = line.split("\t")[0].strip()
                if lemma.lower() in DIALECT_MARKERS:
                    dialect_hits.append(f"scope {lvl} {name}: '{lemma}' -> {DIALECT_MARKERS[lemma.lower()]}")
    for hit in dialect_hits:
        print("  " + hit)
    print(f"Dialect lint issues: {len(dialect_hits)}")

    print("\n=== Scope coverage (content words: lemmas vs cumulative scope) ===")
    content_pos = {"NOUN", "VERB", "ADJ", "ADV"}
    clitics = ("selo", "sela", "selos", "selas", "me", "te", "se", "nos", "os", "lo", "la", "los", "las", "le", "les")

    def morph_candidates(surface: str, lemma: str) -> set[str]:
        cands = {surface, lemma}
        bases = set(cands)
        for c in bases:
            for cl in clitics:
                if c.endswith(cl) and len(c) > len(cl) + 2:
                    cands.add(c[: -len(cl)])
        for c in list(cands):
            # plural / gender
            for suf in ("es", "s"):
                if c.endswith(suf) and len(c) > len(suf) + 2:
                    cands.add(c[: -len(suf)])
            if c.endswith("a"):
                cands.add(c[:-1] + "o")
            if c.endswith("o"):
                cands.add(c[:-1] + "a")
            # regular verb endings spaCy's small lemmatiser misses
            # Future and conditional forms leave the infinitive intact before the ending.
            for suf in ("é", "ás", "á", "emos", "éis", "án"):
                if c.endswith(suf) and len(c) > len(suf) + 2:
                    cands.add(c[: -len(suf)])
            # Common irregular stems the small lemmatiser misses.
            irregular = {
                "propus": "proponer", "pus": "poner", "volv": "volver", "reun": "reunir", "tuv": "tener", "estuv": "estar",
                "hic": "hacer", "dij": "decir", "traj": "traer", "conduj": "conducir",
                "quis": "querer", "vin": "venir", "sup": "saber", "pud": "poder",
                "hub": "haber", "anduv": "andar", "cay": "caer", "crey": "creer",
                "ley": "leer", "oy": "oir", "veng": "venir",
            }
            for root, inf in irregular.items():
                if c.startswith(root) and len(c) <= len(root) + 5:
                    cands.add(inf)
            for form, inf in {
                "vimos": "ver", "dimos": "dar", "fuimos": "ir", "somos": "ser",
                "estamos": "estar", "tenemos": "tener", "vamos": "ir",
                "reímos": "reir", "rio": "reir", "rieron": "reir",
                "visto": "ver", "dicho": "decir", "hecho": "hacer", "puesto": "poner",
                "escrito": "escribir", "abierto": "abrir", "muerto": "morir",
            }.items():
                if c == form:
                    cands.add(inf)
            for suf, raz in (
                ("ábamos", ("ar",)),
                ("abamos", ("ar",)),
                ("íamos", ("er", "ir")),
                ("iamos", ("er", "ir")),
                ("ábais", ("ar",)),
                ("íais", ("er", "ir")),
                ("aba", ("ar",)),
                ("abas", ("ar",)),
                ("aban", ("ar",)),
                ("abais", ("ar",)),
                ("ía", ("er", "ir")),
                ("ias", ("er", "ir")),
                ("ian", ("er", "ir")),
                ("iendo", ("er", "ir")),
                ("ando", ("ar",)),
                ("ado", ("ar",)),
                ("ada", ("ar",)),
                ("ados", ("ar",)),
                ("adas", ("ar",)),
                ("ido", ("er", "ir")),
                ("ida", ("er", "ir")),
                ("idos", ("er", "ir")),
                ("idas", ("er", "ir")),
                ("ieron", ("er", "ir")),
                ("aron", ("ar",)),
                ("amos", ("ar", "er", "ir")),
                ("imos", ("er", "ir", "ar")),
                ("aste", ("ar",)),
                ("iste", ("er", "ir")),
                ("é", ("ar",)),
                ("ó", ("ar",)),
                ("o", ("ar", "er", "ir")),
                ("as", ("ar", "er", "ir")),
                ("es", ("er", "ir", "ar")),
                ("e", ("er", "ir", "ar")),
                ("en", ("er", "ir", "ar")),
                ("an", ("ar", "er", "ir")),
            ):
                if c.endswith(suf) and len(c) > len(suf) + 2:
                    stem = c[: -len(suf)]
                    cands.add(stem)
                    for r in raz:
                        cands.add(stem + r)
        return cands

    all_missing = {}
    low_cov = []
    total_tokens = 0
    total_known = 0
    for p in passages:
        doc = nlp(p["body"])
        tokens = [t for t in doc if t.is_alpha and t.pos_ in content_pos]
        lvl = p["level"]
        missing = []
        for t in tokens:
            surface = t.text.lower()
            lemma = t.lemma_.lower()
            cands = morph_candidates(surface, lemma)
            if any(c in cumulative[lvl] or fold(c) in folded[lvl] for c in cands):
                continue
            missing.append(lemma)
        total_tokens += len(tokens)
        total_known += len(tokens) - len(missing)
        for m in missing:
            all_missing[m] = all_missing.get(m, 0) + 1
        cov = 100.0 * (1 - len(missing) / len(tokens)) if tokens else 100.0
        if cov < 95.0:
            low_cov.append((cov, p["level"], p["pid"], p["title"], missing))
    low_cov.sort()
    for cov, lvl, pid, title, missing in low_cov:
        print(f"  {cov:5.1f}% {lvl} {pid} {title}: {sorted(set(missing))}")
    print(f"Passages below 95% content-word scope coverage: {len(low_cov)} / {len(passages)}")
    print(f"Overall content-word coverage: {100.0 * total_known / total_tokens:.1f}% ({total_known}/{total_tokens})")
    top_missing = sorted(all_missing.items(), key=lambda kv: (-kv[1], kv[0]))[:80]
    print("Top out-of-scope content lemmas:", ", ".join(f"{w}({n})" for w, n in top_missing))

    print("\n=== Comprehension QA grounding (multilingual embeddings) ===")
    flagged = 0
    total_q = 0
    min_margin = 99.0
    for p in passages:
        if p["level"] not in ("B1", "B2") or not p["questions"]:
            continue
        doc = nlp(p["body"])
        sents = [s.text.strip() for s in doc.sents if s.text.strip()]
        if not sents:
            continue
        sent_emb = embedder.encode(sents, normalize_embeddings=True)
        for prompt, correct, distractors in p["questions"]:
            total_q += 1
            opts = [correct] + distractors
            opt_emb = embedder.encode(opts, normalize_embeddings=True)
            sims = cos_sim(opt_emb, sent_emb)  # options x sentences
            best_each = sims.max(dim=1).values.tolist()
            correct_best = best_each[0]
            distractor_best = max(best_each[1:])
            margin = correct_best - distractor_best
            min_margin = min(min_margin, margin)
            if margin <= 0.0:
                flagged += 1
                print(
                    f"  [{p['pid']} {p['title']}] Q: {prompt}\n"
                    f"      correct='{correct}' ({correct_best:.3f}) distractors={[(d, round(s, 3)) for d, s in zip(distractors, best_each[1:])]} margin={margin:.3f}"
                )
    print(f"B1/B2 questions checked: {total_q}; flagged (correct not most similar): {flagged}; min margin {min_margin:.3f}")

    print("\n=== Spanish example sentence punctuation (triage) ===")
    punct_issues = check_example_punctuation()
    for issue in punct_issues:
        print("  " + issue)
    print(f"Example punctuation flags: {len(punct_issues)}")

    hard_issues = lt_total + g_total + len(dialect_hits)
    tool_es.close()
    if hard_issues:
        print(
            f"\nFAILED: {hard_issues} hard Spanish QA issue(s): "
            f"passage LanguageTool={lt_total}, grammar LanguageTool={g_total}, dialect={len(dialect_hits)}"
        )
        return 1
    print("\nDone. Automated signals are triage aids, not a substitute for human review.")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
