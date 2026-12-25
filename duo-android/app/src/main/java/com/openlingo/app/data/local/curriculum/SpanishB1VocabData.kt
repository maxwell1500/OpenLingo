package com.openlingo.app.data.local.curriculum

import com.openlingo.app.data.local.entities.ChallengeEntity
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.entities.LessonEntity
import com.openlingo.app.data.local.models.ChallengeType
import java.util.Locale

/**
 * Spanish B1 vocabulary expansion (Phase 3): the 1,300 scope lemmas not already
 * taught by SpanishA1A2VocabData, bringing cumulative taught lemmas to 2,500.
 * Each lesson teaches its words as INTRO cards followed by SELECT recall checks.
 */
object SpanishB1VocabData {

    private data class ScopeWord(val lemma: String, val gloss: String, val pos: String)

    private fun parse(raw: String): List<ScopeWord> = raw.trim().lines().map { line ->
        val parts = line.split('|')
        ScopeWord(parts[0], parts[1], parts[2])
    }

    private val WORDS: List<ScopeWord> = parse(
        """
abolir|to abolish|verb
abollar|to dent|verb
abofetear|to slap|verb
abrumar|to overwhelm|verb
abstenerse|to abstain|verb
acampar|to camp|verb
aclamar|to acclaim|verb
acoger|to welcome|verb
acometer|to undertake|verb
acoplar|to couple|verb
acorralar|to corner|verb
acreditar|to accredit|verb
acudir|to go to|verb
acumular|to accumulate|verb
adjudicar|to award|verb
administrar|to administer|verb
adornar|to decorate|verb
afianzar|to strengthen|verb
afinar|to tune|verb
afligir|to afflict|verb
aflorar|to surface|verb
agilizar|to speed up|verb
agobiar|to overwhelm|verb
agotar|to exhaust|verb
agravar|to aggravate|verb
agrupar|to group|verb
aguardar|to await|verb
ahogar|to drown|verb
ahondar|to deepen|verb
aislar|to isolate|verb
alabar|to praise|verb
alargar|to lengthen|verb
alentar|to encourage|verb
aliar|to ally|verb
aligerar|to lighten|verb
alinear|to align|verb
alistar|to enlist|verb
almacenar|to store|verb
aludir|to allude|verb
alzar|to raise|verb
amarrar|to tie|verb
amortizar|to amortise|verb
ampliar|to expand|verb
amputar|to amputate|verb
angustiar|to distress|verb
anhelar|to long for|verb
anidar|to nest|verb
aniquilar|to annihilate|verb
anotar|to note down|verb
anticipar|to anticipate|verb
anudar|to knot|verb
apaciguar|to pacify|verb
apadrinar|to sponsor|verb
apalear|to beat|verb
aparcar|to park|verb
aparentar|to pretend|verb
apelar|to appeal|verb
apenar|to sadden|verb
aplastar|to flatten|verb
aplaudir|to applaud|verb
aplazar|to postpone|verb
aplicar|to apply|verb
apoderarse|to seize|verb
aportar|to contribute|verb
apostar|to bet|verb
aprehender|to apprehend|verb
apresar|to capture|verb
aprisionar|to imprison|verb
apropiarse|to appropriate|verb
apuntar|to point / note|verb
apurar|to hurry|verb
arañar|to scratch|verb
arar|to plough|verb
arbitrar|to referee|verb
archivar|to file|verb
arder|to burn|verb
armar|to arm / assemble|verb
armonizar|to harmonise|verb
arrancar|to start / pull out|verb
arrasar|to raze|verb
arrastrar|to drag|verb
arrebatar|to snatch|verb
arrendar|to rent|verb
arrimar|to bring near|verb
arrojar|to throw|verb
arrollar|to roll over|verb
arropar|to wrap up|verb
arruinar|to ruin|verb
articular|to articulate|verb
asaltar|to assault|verb
asar|to roast|verb
ascender|to ascend|verb
asegurar|to assure|verb
asemejar|to resemble|verb
asentar|to settle|verb
asesorar|to advise|verb
asfixiar|to suffocate|verb
asignar|to assign|verb
asimilar|to assimilate|verb
asociar|to associate|verb
asolar|to devastate|verb
asomar|to appear|verb
asombrar|to amaze|verb
aspirar|to aspire|verb
atacar|to attack|verb
atar|to tie|verb
atascar|to jam|verb
atenuar|to attenuate|verb
aterrizar|to land|verb
atestiguar|to testify|verb
atisbar|to glimpse|verb
atontar|to daze|verb
atormentar|to torment|verb
atrapar|to catch|verb
atrasar|to delay|verb
atribuir|to attribute|verb
atropellar|to run over|verb
aturdir|to stun|verb
auditar|to audit|verb
autenticar|to authenticate|verb
automatizar|to automate|verb
autorizar|to authorise|verb
avalar|to endorse|verb
avivar|to enliven|verb
ayunar|to fast|verb
azotar|to whip|verb
balbucear|to stammer|verb
bambolear|to wobble|verb
barajar|to shuffle|verb
basar|to base|verb
batallar|to battle|verb
bautizar|to baptise|verb
bendecir|to bless|verb
beneficiar|to benefit|verb
bifurcar|to fork|verb
blindar|to armour|verb
bloquear|to block|verb
bordar|to embroider|verb
bostezar|to yawn|verb
boxear|to box|verb
bromear|to joke|verb
brotar|to sprout|verb
bucear|to dive|verb
bufar|to snort|verb
burlar|to mock|verb
calibrar|to calibrate|verb
calificar|to qualify|verb
calumniar|to slander|verb
camuflar|to camouflage|verb
cancelar|to cancel|verb
capacitar|to train|verb
captar|to capture|verb
capturar|to capture|verb
catalogar|to catalogue|verb
cautivar|to captivate|verb
cavar|to dig|verb
cazar|to hunt|verb
ceder|to yield|verb
ceñir|to gird|verb
certificar|to certify|verb
cesar|to cease|verb
chillar|to squeal|verb
citar|to cite|verb
civilizar|to civilise|verb
clarificar|to clarify|verb
clavar|to nail|verb
clausurar|to close|verb
clonar|to clone|verb
coagular|to clot|verb
cobijar|to shelter|verb
codiciar|to covet|verb
codificar|to encode|verb
coger|to take|verb
cohesionar|to unite|verb
colapsar|to collapse|verb
colar|to strain|verb
coleccionar|to collect|verb
colisionar|to collide|verb
colmar|to fill|verb
colonizar|to colonise|verb
colorear|to colour|verb
combatir|to fight|verb
combinar|to combine|verb
comerciar|to trade|verb
compadecer|to pity|verb
compaginar|to combine|verb
compensar|to compensate|verb
complacer|to please|verb
comprimir|to compress|verb
comprometer|to compromise|verb
conceder|to grant|verb
concentrar|to concentrate|verb
concertar|to arrange|verb
conciliar|to reconcile|verb
concretar|to specify|verb
condensar|to condense|verb
condicionar|to condition|verb
confeccionar|to make|verb
configurar|to configure|verb
confinar|to confine|verb
confiscar|to confiscate|verb
conformar|to form|verb
confortar|to comfort|verb
congregar|to gather|verb
conjugar|to conjugate|verb
conmover|to move emotionally|verb
conquistar|to conquer|verb
consagrar|to consecrate|verb
consignar|to consign|verb
consolidar|to consolidate|verb
conspirar|to conspire|verb
constar|to consist|verb
constatar|to verify|verb
constituir|to constitute|verb
contactar|to contact|verb
contaminar|to pollute|verb
contemplar|to contemplate|verb
contentar|to satisfy|verb
contradecir|to contradict|verb
contraer|to contract|verb
contrariar|to upset|verb
contrastar|to contrast|verb
contratar|to hire|verb
convenir|to agree|verb
conversar|to converse|verb
convidar|to invite|verb
convocar|to convene|verb
cooperar|to cooperate|verb
coordinar|to coordinate|verb
coronar|to crown|verb
corromper|to corrupt|verb
cortejar|to court|verb
costear|to pay for|verb
criar|to raise|verb
criticar|to criticise|verb
crujir|to crunch|verb
cultivar|to cultivate|verb
cumplimentar|to complete|verb
debatir|to debate|verb
decaer|to decline|verb
declarar|to declare|verb
decorar|to decorate|verb
deducir|to deduce|verb
deformar|to deform|verb
defraudar|to disappoint|verb
degradar|to degrade|verb
delatar|to inform on|verb
delegar|to delegate|verb
demoler|to demolish|verb
demorar|to delay|verb
denegar|to deny|verb
denominar|to name|verb
derivar|to derive|verb
derribar|to knock down|verb
derrocar|to overthrow|verb
derrotar|to defeat|verb
derrumbar|to collapse|verb
desafiar|to challenge|verb
desalojar|to evict|verb
desanimar|to discourage|verb
desbordar|to overflow|verb
descargar|to unload / download|verb
descartar|to rule out|verb
descolgar|to unhook|verb
descomponer|to decompose|verb
desconcertar|to disconcert|verb
desconfiar|to distrust|verb
descuidar|to neglect|verb
desdibujar|to blur|verb
desembarcar|to disembark|verb
desencadenar|to trigger|verb
desengañar|to disillusion|verb
desenredar|to untangle|verb
desertar|to desert|verb
desfallecer|to weaken|verb
desfilar|to parade|verb
desgastar|to wear out|verb
deshacerse|to get rid of|verb
desheredar|to disinherit|verb
desilusionar|to disappoint|verb
desistir|to desist|verb
deslizar|to slide|verb
deslumbrar|to dazzle|verb
desmentir|to deny|verb
desmenuzar|to crumble|verb
desnudar|to undress|verb
desobedecer|to disobey|verb
desolar|to devastate|verb
despedazar|to tear apart|verb
despegar|to take off|verb
desperdiciar|to waste|verb
despistar|to mislead|verb
desplazar|to displace|verb
desplegar|to unfold|verb
despoblar|to depopulate|verb
despreciar|to despise|verb
desprender|to detach|verb
desterrar|to exile|verb
destinar|to allocate|verb
destrozar|to destroy|verb
desvelar|to reveal|verb
desviar|to divert|verb
detallar|to detail|verb
detectar|to detect|verb
deteriorar|to deteriorate|verb
determinar|to determine|verb
detestar|to detest|verb
devaluar|to devalue|verb
devastar|to devastate|verb
devenir|to become|verb
devorar|to devour|verb
difamar|to defame|verb
diferenciar|to differentiate|verb
difundir|to spread|verb
digerir|to digest|verb
dignificar|to dignify|verb
dilatar|to dilate|verb
diluir|to dilute|verb
discernir|to discern|verb
disciplinar|to discipline|verb
discrepar|to disagree|verb
discurrir|to flow|verb
discutir|to discuss|verb
diseminar|to disseminate|verb
disentir|to dissent|verb
disfrazar|to disguise|verb
disgustar|to displease|verb
disimular|to conceal|verb
disolver|to dissolve|verb
disparar|to shoot|verb
dispersar|to disperse|verb
disputar|to dispute|verb
distanciar|to distance|verb
distorsionar|to distort|verb
distraer|to distract|verb
divagar|to ramble|verb
divergir|to diverge|verb
diversificar|to diversify|verb
divertir|to amuse|verb
divisar|to make out|verb
divulgar|to divulge|verb
dominar|to dominate|verb
donar|to donate|verb
dormitar|to doze|verb
dosificar|to dose|verb
dramatizar|to dramatise|verb
duplicar|to duplicate|verb
durar|to last|verb
edificar|to build|verb
editar|to edit|verb
educar|to educate|verb
efectuar|to carry out|verb
ejecutar|to execute|verb
ejemplificar|to exemplify|verb
ejercer|to exercise|verb
elaborar|to elaborate|verb
elevar|to raise|verb
elogiar|to praise|verb
embarcar|to board|verb
embellecer|to beautify|verb
embestir|to charge|verb
emboscar|to ambush|verb
embotellar|to bottle|verb
embrollar|to entangle|verb
emigrar|to emigrate|verb
emitir|to emit|verb
emocionar|to move emotionally|verb
empapar|to soak|verb
emparejar|to match|verb
empatar|to draw|verb
empeñar|to pawn|verb
empeorar|to worsen|verb
empobrecer|to impoverish|verb
emprender|to undertake|verb
empujar|to push|verb
encadenar|to chain|verb
encajar|to fit|verb
encaminar|to guide|verb
encandilar|to dazzle|verb
encarcelar|to imprison|verb
encarecer|to raise the price|verb
encauzar|to channel|verb
encestar|to score a basket|verb
enchufar|to plug in|verb
encoger|to shrink|verb
encolar|to glue|verb
encomendar|to entrust|verb
encorvar|to bend|verb
encriptar|to encrypt|verb
enfatizar|to emphasise|verb
enfocar|to focus|verb
enfrentar|to confront|verb
enfriar|to cool|verb
enganchar|to hook|verb
engendrar|to engender|verb
engordar|to fatten|verb
engrandecer|to enlarge|verb
engrasar|to grease|verb
enhebrar|to thread|verb
enjuagar|to rinse|verb
enlazar|to link|verb
enloquecer|to drive mad|verb
enmarcar|to frame|verb
enmendar|to amend|verb
enorgullecer|to make proud|verb
enredar|to entangle|verb
enriquecer|to enrich|verb
enrollar|to roll up|verb
ensalzar|to exalt|verb
ensanchar|to widen|verb
ensayar|to rehearse|verb
ensuciar|to dirty|verb
entablar|to strike up|verb
entorpecer|to hinder|verb
entrañar|to entail|verb
entretener|to entertain|verb
entrever|to glimpse|verb
entristecer|to sadden|verb
entrometer|to meddle|verb
entusiasmar|to enthuse|verb
enumerar|to enumerate|verb
enunciar|to state|verb
envasar|to package|verb
envejecer|to age|verb
envenenar|to poison|verb
envidiar|to envy|verb
envolver|to wrap|verb
equilibrar|to balance|verb
equiparar|to equate|verb
erigir|to erect|verb
erosionar|to erode|verb
erradicar|to eradicate|verb
errar|to err|verb
esbozar|to sketch|verb
escabullir|to slip away|verb
escampar|to clear up|verb
escandalizar|to scandalise|verb
escarbar|to scratch|verb
esclarecer|to clarify|verb
escudriñar|to scrutinise|verb
esculpir|to sculpt|verb
escupir|to spit|verb
escurrir|to drain|verb
esforzar|to strive|verb
esfumar|to blur|verb
esgrimir|to wield|verb
esmerar|to polish|verb
espaciar|to space out|verb
espantar|to frighten|verb
esparcir|to scatter|verb
especificar|to specify|verb
especular|to speculate|verb
espeluznar|to terrify|verb
espesar|to thicken|verb
espiar|to spy|verb
espolear|to spur|verb
espolvorear|to dust|verb
esposar|to handcuff|verb
esquivar|to dodge|verb
estabilizar|to stabilise|verb
establecer|to establish|verb
estallar|to explode|verb
estampar|to stamp|verb
estancar|to stagnate|verb
estandarizar|to standardise|verb
esterilizar|to sterilise|verb
estibar|to stow|verb
estigmatizar|to stigmatise|verb
estimar|to estimate|verb
estimular|to stimulate|verb
estirar|to stretch|verb
estornudar|to sneeze|verb
estrangular|to strangle|verb
estropear|to spoil|verb
estructurar|to structure|verb
estrellar|to smash|verb
estremecer|to shake|verb
estresar|to stress|verb
etiquetar|to label|verb
evaluar|to evaluate|verb
evacuar|to evacuate|verb
evadir|to evade|verb
evaporar|to evaporate|verb
evidenciar|to evidence|verb
evocar|to evoke|verb
evolucionar|to evolve|verb
exacerbar|to exacerbate|verb
exagerar|to exaggerate|verb
exaltar|to exalt|verb
examinar|to examine|verb
excavar|to excavate|verb
exceder|to exceed|verb
excluir|to exclude|verb
excusar|to excuse|verb
exhalar|to exhale|verb
exhibir|to exhibit|verb
exhortar|to exhort|verb
exiliar|to exile|verb
eximir|to exempt|verb
exonerar|to exonerate|verb
expandir|to expand|verb
expatriar|to expatriate|verb
expedir|to dispatch|verb
expirar|to expire|verb
explicitar|to make explicit|verb
explorar|to explore|verb
explotar|to exploit / explode|verb
exportar|to export|verb
exprimir|to squeeze|verb
expulsar|to expel|verb
extasiar|to enrapture|verb
extenuar|to exhaust|verb
exterminar|to exterminate|verb
extinguir|to extinguish|verb
extorsionar|to extort|verb
extraer|to extract|verb
extrapolar|to extrapolate|verb
extraviar|to mislay|verb
extremar|to maximise|verb
exudar|to exude|verb
falsificar|to falsify|verb
familiarizar|to familiarise|verb
fantasear|to fantasise|verb
fatigar|to tire|verb
fecundar|to fertilise|verb
fermentar|to ferment|verb
fertilizar|to fertilise|verb
festejar|to celebrate|verb
fiar|to trust|verb
filtrar|to filter|verb
finalizar|to finalise|verb
financiar|to finance|verb
fiscalizar|to inspect|verb
flaquear|to weaken|verb
flotar|to float|verb
fluctuar|to fluctuate|verb
fluir|to flow|verb
fomentar|to promote|verb
forjar|to forge|verb
formalizar|to formalise|verb
formatear|to format|verb
formular|to formulate|verb
fortalecer|to strengthen|verb
forzar|to force|verb
fotocopiar|to photocopy|verb
fotografiar|to photograph|verb
amabilidad|kindness|noun
columpio|swing|noun
definitivo|definitive|adj
infantil|children's|adj
mural|mural|noun
práctico|practical|adj
vacío|empty|adj
capaz|capable|adj
carrera|career / degree|noun
completamente|completely|adv
diferente|different|adj
instituto|secondary school|noun
opción|option|noun
impresionante|impressive|adj
unido|united / close|adj
par|pair|noun
abuso|abuse|noun
atención|attention|noun
enfado|anger|noun
ingresar|to deposit / enter|verb
mínimo|minimum|noun
sucursal|branch|noun
cabra|goat|noun
cerámica|ceramics|noun
lavanda|lavender|noun
tradicional|traditional|adj
acceso|access|noun
antelación|advance|noun
cola|queue|noun
sonrisa|smile|noun
ventanilla|ticket window|noun
broma|joke|noun
consulta|consultation|noun
debajo|underneath|adv
espera|wait|noun
garganta|throat|noun
jarabe|syrup|noun
recetar|to prescribe|verb
actual|current|adj
deportivo|sporty|adj
manera|way|noun
material|material|noun
encanto|charm|noun
reformado|renovated|adj
dispuesto|willing|adj
encantador|charming|adj
mueble|piece of furniture|noun
reforma|renovation|noun
reformar|to renovate|verb
apetecer|to feel like|verb
máster|master's degree|noun
posible|possible|adj
encuentro|meeting|noun
importancia|importance|noun
inesperado|unexpected|adj
magisterio|teaching degree|noun
agricultor|farmer|noun
canal|canal|noun
depósito|deposit / tank|noun
procurar|to try to|verb
riego|irrigation|noun
valorar|to value|verb
agotador|exhausting|adj
apunte|note|noun
familiar|family / familiar|adj
fotografía|photography|noun
huerta|vegetable garden|noun
inmediatamente|immediately|adv
intercambiar|to exchange|verb
interesante|interesting|adj
japonés|Japanese|adj
personalmente|personally|adv
repetir|to repeat|verb
reunir|to gather|verb
probarse|to try on|verb
calendario|calendar|noun
calidad|quality|noun
calor|heat|noun
callejón|alley|noun
cámara|camera|noun
camarera|waitress|noun
camello|camel|noun
campana|bell|noun
cancelación|cancellation|noun
cangrejo|crab|noun
cansancio|tiredness|noun
cantidad|amount|noun
cantina|canteen|noun
capital|capital|noun
carácter|character|noun
caramelo|sweet|noun
carbón|coal|noun
carnicería|butcher's|noun
carretera|road|noun
carrito|trolley|noun
cartero|postman|noun
casa de campo|country house|noun
cascada|waterfall|noun
casco|helmet|noun
castillo|castle|noun
catedral|cathedral|noun
causa|cause|noun
ceja|eyebrow|noun
cementerio|cemetery|noun
cerebro|brain|noun
cereza|cherry|noun
cerveza|beer|noun
césped|grass|noun
cesta|basket|noun
cicatriz|scar|noun
ciencia|science|noun
científico|scientist|noun
cima|summit|noun
cintura|waist|noun
circo|circus|noun
cirujano|surgeon|noun
cita|appointment|noun
ciudadano|citizen|noun
cliente|customer|noun
clima|climate|noun
cocodrilo|crocodile|noun
codo|elbow|noun
col|cabbage|noun
colección|collection|noun
colegio|school|noun
colina|hill|noun
collar|necklace|noun
columna|column|noun
comedia|comedy|noun
comedor|dining room|noun
comentario|comment|noun
comerciante|merchant|noun
comercio|trade|noun
comisaría|police station|noun
comisión|commission|noun
compañía|company|noun
comparación|comparison|noun
competencia|competition|noun
comportamiento|behaviour|noun
competición|competition|noun
compromiso|commitment|noun
comunidad|community|noun
concierto|concert|noun
conclusión|conclusion|noun
condición|condition|noun
conductor|driver|noun
conferencia|lecture|noun
confianza|trust|noun
conflicto|conflict|noun
congreso|congress|noun
conjunto|set|noun
conocimiento|knowledge|noun
consecuencia|consequence|noun
consejo|advice|noun
contacto|contact|noun
contaminación|pollution|noun
continente|continent|noun
contrario|opposite|noun
contrato|contract|noun
control|control|noun
copa|glass|noun
copia|copy|noun
cordero|lamb|noun
cordillera|mountain range|noun
coro|choir|noun
correo|mail|noun
corriente|current|noun
cortina|curtain|noun
cosecha|harvest|noun
costa|coast|noun
costumbre|custom|noun
crema|cream|noun
crimen|crime|noun
crisis|crisis|noun
cristal|glass material|noun
cruz|cross|noun
cuadra|stable|noun
cualidad|quality|noun
cuarto|room|noun
cuenta bancaria|bank account|noun
cuerda|rope|noun
cuestión|matter|noun
cuidado|care|noun
culpa|blame|noun
cultura|culture|noun
cuna|cot|noun
cuota|fee|noun
charla|chat|noun
cheque|cheque|noun
chuleta|chop|noun
dama|lady|noun
daño|damage|noun
danza|dance|noun
datos|data|noun
decano|dean|noun
decisión|decision|noun
declaración|statement|noun
decoración|decoration|noun
derecho|right|noun
desarrollo|development|noun
desastre|disaster|noun
descripción|description|noun
descubrimiento|discovery|noun
descuento|discount|noun
deseo|wish|noun
desgracia|misfortune|noun
desierto|desert|noun
despacho|office|noun
despedida|farewell|noun
destino|destination|noun
detalle|detail|noun
detergente|detergent|noun
diario|newspaper|noun
diccionario|dictionary|noun
diferencia|difference|noun
dificultad|difficulty|noun
dinero en efectivo|cash|noun
director|director|noun
disco|record|noun
discusión|argument|noun
diseño|design|noun
disgusto|upset|noun
distancia|distance|noun
división|division|noun
documento|document|noun
dominó|dominoes|noun
droga|drug|noun
ducha|shower|noun
dueño|owner|noun
duda|doubt|noun
durazno|peach|noun
eco|echo|noun
economía|economy|noun
editorial|publisher|noun
educación|education|noun
efecto|effect|noun
eficacia|efficiency|noun
elefante|elephant|noun
elemento|element|noun
embajada|embassy|noun
embarazo|pregnancy|noun
emergencia|emergency|noun
emoción|emotion|noun
empresa|company|noun
encomienda|parcel|noun
enemigo|enemy|noun
energía|energy|noun
enfermedad|illness|noun
engaño|deception|noun
ensayo|essay|noun
entrega|delivery|noun
entrevista|interview|noun
envase|container|noun
envío|shipment|noun
equipaje|luggage|noun
equipo|team|noun
error|error|noun
escándalo|scandal|noun
escena|scene|noun
escenario|stage|noun
escritor|writer|noun
escritorio|desk|noun
escultura|sculpture|noun
espacio|space|noun
especie|species|noun
espectáculo|show|noun
esperanza|hope|noun
espía|spy|noun
espina|thorn|noun
espíritu|spirit|noun
esquina|corner|noun
estación de autobuses|bus station|noun
estado|state|noun
estanque|pond|noun
estatua|statue|noun
estilo|style|noun
etapa|stage|noun
euro|euro|noun
evidencia|evidence|noun
excepción|exception|noun
éxito|success|noun
explicación|explanation|noun
exportación|export|noun
exposición|exhibition|noun
expresión|expression|noun
extranjero|foreigner|noun
fábrica|factory|noun
fachada|facade|noun
fallo|failure|noun
fama|fame|noun
faro|lighthouse|noun
fase|phase|noun
favor|favour|noun
fecha|date|noun
felicidad|happiness|noun
feria|fair|noun
festival|festival|noun
figura|figure|noun
fila|row|noun
filosofía|philosophy|noun
final|end|noun
firma|signature|noun
física|physics|noun
flecha|arrow|noun
flota|fleet|noun
fondo|bottom|noun
forma|shape|noun
fortuna|fortune|noun
frontera|border|noun
fuego|fire|noun
fuente|fountain|noun
fuerza|strength|noun
función|function|noun
furia|fury|noun
futuro|future|noun
galería|gallery|noun
ganador|winner|noun
ganancia|profit|noun
gasolina|petrol|noun
gasto|expense|noun
gemelo|twin|noun
género|genre|noun
geografía|geography|noun
gerente|manager|noun
gesto|gesture|noun
gigante|giant|noun
gimnasio|gym|noun
gira|tour|noun
gobierno|government|noun
golfo|gulf|noun
golpe|blow|noun
goma|rubber|noun
gorra|cap|noun
gota|drop|noun
grado|degree|noun
gráfico|graph|noun
grano|grain|noun
gripe|flu|noun
grito|shout|noun
guerra|war|noun
guía|guide|noun
guisante|pea|noun
gusto|pleasure|noun
habitante|inhabitant|noun
habla|speech|noun
harina|flour|noun
helicóptero|helicopter|noun
herencia|inheritance|noun
herida|wound|noun
herramienta|tool|noun
hierro|iron|noun
higiene|hygiene|noun
hilo|thread|noun
hogar|home|noun
hombro|shoulder|noun
hongo|mushroom|noun
honor|honour|noun
horario|timetable|noun
horizonte|horizon|noun
hormiga|ant|noun
horno|oven|noun
hoyo|hole|noun
hueco|gap|noun
huelga|strike|noun
huella|footprint|noun
hueso|bone|noun
humo|smoke|noun
idioma|language|noun
igualdad|equality|noun
ilusión|excitement|noun
imagen|image|noun
imaginación|imagination|noun
impuesto|tax|noun
incendio|fire|noun
inconveniente|drawback|noun
industria|industry|noun
infancia|childhood|noun
información|information|noun
informe|report|noun
ingeniero|engineer|noun
inicio|beginning|noun
inmigrante|immigrant|noun
invitación|invitation|noun
isla|island|noun
jabón|soap|noun
jamón|ham|noun
jarra|jug|noun
jaula|cage|noun
jefe|boss|noun
jinete|rider|noun
jornada|working day|noun
joya|jewel|noun
juez|judge|noun
jugador|player|noun
junta|board|noun
justicia|justice|noun
juventud|youth|noun
laboratorio|laboratory|noun
ladrón|thief|noun
lago|lake|noun
lágrima|tear|noun
lana|wool|noun
lástima|pity|noun
lectura|reading|noun
legumbre|vegetable|noun
lejía|bleach|noun
lenguaje|language|noun
leña|firewood|noun
león|lion|noun
liberación|liberation|noun
libertad|freedom|noun
librería|bookshop|noun
licencia|licence|noun
líder|leader|noun
liga|league|noun
límite|limit|noun
limón|lemon|noun
línea|line|noun
lino|linen|noun
línea aérea|airline|noun
literatura|literature|noun
litro|litre|noun
llanura|plain|noun
llegada|arrival|noun
lobo|wolf|noun
loción|lotion|noun
lodo|mud|noun
lógica|logic|noun
lona|canvas|noun
lote|lot|noun
lucha|fight|noun
madera|wood|noun
madrugada|dawn|noun
maíz|maize|noun
malla|mesh|noun
mancha|stain|noun
manga|sleeve|noun
manta|blanket|noun
mantel|tablecloth|noun
mantequilla|butter|noun
máquina|machine|noun
maratón|marathon|noun
marca|brand|noun
marco|frame|noun
margen|margin|noun
mármol|marble|noun
martillo|hammer|noun
máscara|mask|noun
mascota|pet|noun
matemáticas|mathematics|noun
materia|subject|noun
matrícula|registration|noun
mayoría|majority|noun
mecánico|mechanic|noun
medida|measure|noun
mediodía|midday|noun
mejilla|cheek|noun
melón|melon|noun
memoria|memory|noun
mensaje|message|noun
mente|mind|noun
mentira|lie|noun
mercancía|goods|noun
merienda|snack|noun
método|method|noun
mezcla|mixture|noun
miedo|fear|noun
miembro|member|noun
militar|soldier|noun
millón|million|noun
mineral|mineral|noun
mirada|look|noun
misa|mass|noun
misión|mission|noun
misterio|mystery|noun
mitad|half|noun
mochila|backpack|noun
moda|fashion|noun
modelo|model|noun
modo|way|noun
molde|mould|noun
molino|mill|noun
moneda|coin|noun
mono|monkey|noun
monstruo|monster|noun
monte|mount|noun
monto|amount|noun
monumento|monument|noun
mosca|fly|noun
mostrador|counter|noun
motivo|reason|noun
motor|engine|noun
móvil|mobile phone|noun
muchacho|boy|noun
muchedumbre|crowd|noun
muelle|dock|noun
muestra|sample|noun
muñeca|doll|noun
muñeco|doll|noun
muro|wall|noun
músculo|muscle|noun
muslo|thigh|noun
nación|nation|noun
nadador|swimmer|noun
nata|cream|noun
natación|swimming|noun
navegación|navigation|noun
navidad|Christmas|noun
necesidad|need|noun
negocio|business|noun
nervio|nerve|noun
nido|nest|noun
niebla|fog|noun
niñez|childhood|noun
nivel|level|noun
norma|rule|noun
noticia|news|noun
novela|novel|noun
nudo|knot|noun
nutrición|nutrition|noun
oasis|oasis|noun
objeto|object|noun
obra|work|noun
obrero|worker|noun
ocasión|occasion|noun
ocio|leisure|noun
oficio|trade|noun
oferta|offer|noun
oficial|official|noun
oficina de correos|post office|noun
oído|ear|noun
olfato|smell|noun
olivo|olive tree|noun
olor|smell|noun
olvido|forgetfulness|noun
olla|pot|noun
operación|operation|noun
opinión|opinion|noun
oportunidad|opportunity|noun
oración|sentence|noun
orden|order|noun
ordenador|computer|noun
organización|organisation|noun
orgullo|pride|noun
origen|origin|noun
orilla|shore|noun
oro|gold|noun
orquesta|orchestra|noun
oscuridad|darkness|noun
oso|bear|noun
ovillo|ball of wool|noun
pabellón|pavilion|noun
paciencia|patience|noun
pacto|pact|noun
paella|paella|noun
pago|payment|noun
paisaje|landscape|noun
página|page|noun
pala|spade|noun
palacio|palace|noun
paleta|palette|noun
palillo|toothpick|noun
palma|palm|noun
palmera|palm tree|noun
palo|stick|noun
paloma|dove|noun
panal|honeycomb|noun
pantalla|screen|noun
pantano|swamp|noun
pantera|panther|noun
pañuelo|scarf|noun
papelería|stationery shop|noun
paquete|parcel|noun
paraíso|paradise|noun
parada|stop|noun
pareja|couple|noun
párrafo|paragraph|noun
parte|part|noun
participante|participant|noun
partido|match|noun
pasado|past|noun
pasajero|passenger|noun
pasaporte|passport|noun
paseo|walk|noun
pasillo|corridor|noun
paso|step|noun
pata|animal leg|noun
patria|homeland|noun
pavo|turkey|noun
peatón|pedestrian|noun
pecado|sin|noun
pecho|chest|noun
pedido|order|noun
peinado|hairstyle|noun
peine|comb|noun
peligro|danger|noun
peluquería|hairdresser|noun
pena|shame|noun
pendiente|earring|noun
península|peninsula|noun
pensamiento|thought|noun
pensión|guesthouse|noun
pera|pear|noun
percepción|perception|noun
pérdida|loss|noun
perejil|parsley|noun
pereza|laziness|noun
perfume|perfume|noun
periódico|newspaper|noun
periodista|journalist|noun
perla|pearl|noun
permiso|permission|noun
personalidad|personality|noun
pesadilla|nightmare|noun
pescador|fisherman|noun
peso|weight|noun
petróleo|oil|noun
picante|spicy|noun
piel|skin|noun
pieza|piece|noun
pila|battery|noun
pimienta|pepper|noun
pino|pine|noun
pintura|painting|noun
pinza|clothespin|noun
piscina|swimming pool|noun
pista|track|noun
placer|pleasure|noun
plan|plan|noun
planeta|planet|noun
plantilla|template|noun
plástico|plastic|noun
plata|silver|noun
plazo|term|noun
pluma|feather|noun
población|population|noun
pobreza|poverty|noun
poema|poem|noun
poesía|poetry|noun
política|politics|noun
polvo|dust|noun
pómulo|cheekbone|noun
punto|point|noun
portada|cover|noun
portal|portal|noun
portátil|laptop|noun
portero|doorman|noun
porvenir|future|noun
posición|position|noun
potro|foal|noun
prado|meadow|noun
prenda|garment|noun
preocupación|worry|noun
preparación|preparation|noun
presa|prey|noun
presencia|presence|noun
presente|present|noun
presidente|president|noun
princesa|princess|noun
principio|beginning|noun
prisa|hurry|noun
prisión|prison|noun
privacidad|privacy|noun
probabilidad|probability|noun
problema|problem|noun
procedimiento|procedure|noun
proceso|process|noun
producción|production|noun
producto|product|noun
profesión|profession|noun
progreso|progress|noun
promedio|average|noun
promesa|promise|noun
pronóstico|forecast|noun
prueba|test|noun
publicidad|advertising|noun
puerto|port|noun
puesto|post|noun
pulmón|lung|noun
pulso|pulse|noun
punta|tip|noun
pupila|pupil|noun
quiosco|kiosk|noun
ración|portion|noun
radiador|radiator|noun
radio|radio|noun
raíz|root|noun
rama|branch|noun
ramo|bouquet|noun
rana|frog|noun
rancho|ranch|noun
rapidez|speed|noun
ratón|mouse|noun
rayo|lightning|noun
raza|breed|noun
reacción|reaction|noun
realidad|reality|noun
rebelde|rebel|noun
recado|message|noun
recibo|receipt|noun
recuerdo|memory|noun
red|net|noun
reducción|reduction|noun
referencia|reference|noun
región|region|noun
regreso|return|noun
reina|queen|noun
relación|relationship|noun
relámpago|lightning|noun
relato|story|noun
relojero|watchmaker|noun
remedio|remedy|noun
remo|oar|noun
rendimiento|performance|noun
reparación|repair|noun
repaso|review|noun
repetición|repetition|noun
reportero|reporter|noun
representante|representative|noun
reserva|reservation|noun
resfriado|cold|noun
residencia|residence|noun
resistencia|resistance|noun
respeto|respect|noun
respiración|breathing|noun
respuesta|answer|noun
resultado|result|noun
resumen|summary|noun
retiro|retirement|noun
reunión|meeting|noun
revelación|revelation|noun
revolución|revolution|noun
rey|king|noun
riesgo|risk|noun
rinoceronte|rhinoceros|noun
riqueza|wealth|noun
risa|laughter|noun
ritmo|rhythm|noun
rito|rite|noun
rival|rival|noun
robo|theft|noun
roca|rock|noun
rodilla|knee|noun
rollo|roll|noun
rompecabezas|puzzle|noun
rostro|face|noun
rueda|wheel|noun
ruina|ruin|noun
rumbo|course|noun
rumor|rumour|noun
ruta|route|noun
sábana|sheet|noun
saco|sack|noun
salario|salary|noun
        """.trimIndent(),
    )

    private val FIRST_ORDER = mapOf(
        30 to 3, 31 to 3, 32 to 3, 33 to 4, 34 to 3, 35 to 3, 36 to 3, 37 to 4,
    )

    val payloads: List<ReadingUnitPayload> by lazy {
        var lessonId = 5000
        var challengeId = 10_000_000
        var optionId = 100_000_000

        val units = (30..37).toList()
        val byUnit = mutableMapOf<Int, MutableList<ScopeWord>>()
        units.forEach { byUnit[it] = mutableListOf() }
        WORDS.forEachIndexed { i, w ->
            byUnit.getValue(units[i * units.size / WORDS.size]).add(w)
        }

        units.map { unitId ->
            val lessons = mutableListOf<LessonEntity>()
            val challenges = mutableListOf<ChallengeEntity>()
            val options = mutableListOf<ChallengeOptionEntity>()
            var order = FIRST_ORDER.getValue(unitId)
            chunkLessons(byUnit.getValue(unitId)).forEach { chunk ->
                val id = lessonId++
                lessons += LessonEntity(
                    id = id,
                    unitId = unitId,
                    title = "Vocabulary: " + chunk.first().lemma + " - " + chunk.last().lemma,
                    orderIndex = order++,
                )
                var localOrder = 0
                chunk.forEach { word ->
                    val intro = challengeId++
                    challenges += ChallengeEntity(
                        id = intro,
                        lessonId = id,
                        type = ChallengeType.INTRO,
                        question = word.gloss,
                        orderIndex = localOrder++,
                        exampleSentence = SpanishExampleSentences.forLemma(word.lemma),
                        exampleAudioSrc = SpanishExampleSentences.audioSrcFor(word.lemma),
                    )
                    options += ChallengeOptionEntity(
                        id = optionId++,
                        challengeId = intro,
                        text = word.lemma,
                        correct = true,
                        audioSrc = vocabularyAudioSrc(word.lemma),
                    )
                }
                chunk.forEachIndexed { index, word ->
                    val challenge = challengeId++
                    challenges += ChallengeEntity(
                        id = challenge,
                        lessonId = id,
                        type = ChallengeType.SELECT,
                        question = "Which word means '${word.gloss}'?",
                        orderIndex = localOrder++,
                    )
                    val candidates = (1 until chunk.size)
                        .map { (index + it) % chunk.size }
                        .map { chunk[it] }
                        .filter { it.lemma != word.lemma }
                        .distinctBy { it.lemma.lowercase(Locale.ROOT) }
                    val targetGloss = word.gloss.trim().lowercase(Locale.ROOT)
                    val distinctGloss = candidates.filter { it.gloss.trim().lowercase(Locale.ROOT) != targetGloss }
                    val distractors = (distinctGloss + candidates.filterNot { it in distinctGloss }).take(2)
                    val choices = mutableListOf(word to true)
                    distractors.forEach { choices += it to false }
                    val ordered = choices.sortedBy { it.first.lemma.lowercase(Locale.ROOT) }.toMutableList()
                    val correctEntry = ordered.removeAt(ordered.indexOfFirst { it.second })
                    ordered.add(index % (ordered.size + 1), correctEntry)
                    ordered.forEach { (choice, correct) ->
                        options += ChallengeOptionEntity(
                            id = optionId++,
                            challengeId = challenge,
                            text = choice.lemma,
                            correct = correct,
                            audioSrc = vocabularyAudioSrc(choice.lemma),
                        )
                    }
                }
            }
            ReadingUnitPayload(unitId, lessons, emptyList(), challenges, options)
        }
    }

    private fun chunkLessons(words: List<ScopeWord>): List<List<ScopeWord>> {
        val lessons = mutableListOf<MutableList<ScopeWord>>()
        var i = 0
        while (i < words.size) {
            val remaining = words.size - i
            val maxSize = if (remaining <= 12) remaining else 8
            val chunk = mutableListOf<ScopeWord>()
            val glosses = mutableSetOf<String>()
            while (i < words.size && chunk.size < maxSize) {
                val word = words[i]
                val key = word.gloss.trim().lowercase(Locale.ROOT)
                if (key in glosses) break
                chunk.add(word)
                glosses.add(key)
                i++
            }
            if (chunk.isEmpty()) {
                chunk.add(words[i])
                i++
            }
            lessons.add(chunk)
        }
        // Guarantee every lesson has at least two distinct-gloss words: repair any
        // singleton by swapping in a word from another lesson of size >= 3.
        var idx = 0
        while (idx < lessons.size) {
            val chunk = lessons[idx]
            if (chunk.size >= 2) {
                idx++
                continue
            }
            val tiny = chunk.first()
            val tinyKey = tiny.gloss.trim().lowercase(Locale.ROOT)
            var repaired = false
            for (j in lessons.indices) {
                if (j == idx) continue
                val donor = lessons[j]
                if (donor.size < 3) continue
                for (k in donor.indices) {
                    val candidate = donor[k]
                    val candidateKey = candidate.gloss.trim().lowercase(Locale.ROOT)
                    if (candidateKey == tinyKey) continue
                    val donorKeysAfter = donor.mapIndexedNotNull { di, d ->
                        if (di == k) null else d.gloss.trim().lowercase(Locale.ROOT)
                    }.toSet()
                    if (tinyKey in donorKeysAfter) continue
                    donor.removeAt(k)
                    chunk.add(candidate)
                    repaired = true
                    break
                }
                if (repaired) break
            }
            if (!repaired) {
                val other = if (idx + 1 < lessons.size) idx + 1 else idx - 1
                if (other in lessons.indices) {
                    lessons[other].addAll(chunk)
                    lessons.removeAt(idx)
                    if (other < idx) idx--
                    continue
                }
            }
            idx++
        }
        return lessons
    }
}
