package com.openlingo.app.data.local.curriculum

import com.openlingo.app.data.local.entities.ChallengeEntity
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.entities.LessonEntity
import com.openlingo.app.data.local.models.ChallengeType
import java.text.Normalizer
import java.util.Locale

/**
 * Generated vocabulary expansion for Spanish A1/A2 (Phase 2).
 *
 * Source of truth: docs/curriculum-scope/es-a1.tsv (514 lemmas) and the first 686
 * non-A1 entries of es-a2.tsv, for 1,200 cumulative taught lemmas. Each lesson is
 * scope words taught as INTRO cards followed by a SELECT recall check; IDs come from
 * dedicated blocks (lessons 1000+, challenges 2,000,000+, options 20,000,000+).
 *
 * Regenerate with duo-android/tools/curriculum/gen_spanish_vocab.py after editing
 * the scope files.
 */
object SpanishA1A2VocabData {

    private data class ScopeWord(val lemma: String, val gloss: String, val pos: String)

    private fun parse(raw: String): List<ScopeWord> = raw.trim().lines().map { line ->
        val parts = line.split('|')
        ScopeWord(parts[0], parts[1], parts[2])
    }

    private val A1_WORDS = parse(
        """
cabeza|head|noun
cara|face|noun
ojo|eye|noun
nariz|nose|noun
boca|mouth|noun
oreja|ear|noun
diente|tooth|noun
pelo|hair|noun
cuello|neck|noun
brazo|arm|noun
mano|hand|noun
dedo|finger|noun
pierna|leg|noun
pie|foot|noun
espalda|back|noun
estómago|stomach|noun
corazón|heart|noun
cuerpo|body|noun
salud|health|noun
dolor|pain|noun
fiebre|fever|noun
catarro|cold|noun
medicina|medicine|noun
pastilla|pill|noun
receta|prescription|noun
descanso|rest|noun
sueño|sleep / dream|noun
color|colour|noun
animal|animal|noun
perro|dog|noun
gato|cat|noun
pájaro|bird|noun
caballo|horse|noun
flor|flower|noun
árbol|tree|noun
hoja|leaf|noun
rojo|red|adj
azul|blue|adj
verde|green|adj
amarillo|yellow|adj
negro|black|adj
blanco|white|adj
gris|grey|adj
marrón|brown|adj
rosa|pink|adj
naranja|orange|adj
grande|big|adj
pequeño|small|adj
nuevo|new|adj
viejo|old|adj
bueno|good|adj
malo|bad|adj
bonito|pretty|adj
feo|ugly|adj
alto|tall|adj
bajo|short / low|adj
largo|long|adj
corto|short|adj
gordo|fat|adj
delgado|thin|adj
joven|young|adj
mayor|older|adj
feliz|happy|adj
triste|sad|adj
cansado|tired|adj
contento|glad|adj
enfermo|ill|adj
ocupado|busy|adj
fácil|easy|adj
difícil|difficult|adj
caro|expensive|adj
barato|cheap|adj
limpio|clean|adj
sucio|dirty|adj
abierto|open|adj
cerrado|closed|adj
caliente|hot|adj
frío|cold|adj
rápido|fast|adj
lento|slow|adj
ser|to be|verb
estar|to be (state/place)|verb
tener|to have|verb
haber|there is / to have (auxiliary)|verb
hacer|to do / make|verb
ir|to go|verb
venir|to come|verb
ver|to see|verb
mirar|to look|verb
oír|to hear|verb
escuchar|to listen|verb
hablar|to speak|verb
decir|to say|verb
contestar|to answer|verb
preguntar|to ask|verb
leer|to read|verb
escribir|to write|verb
aprender|to learn|verb
estudiar|to study|verb
trabajar|to work|verb
descansar|to rest|verb
vivir|to live|verb
comer|to eat|verb
beber|to drink|verb
tomar|to take / drink|verb
cocinar|to cook|verb
preparar|to prepare|verb
comprar|to buy|verb
pagar|to pay|verb
vender|to sell|verb
abrir|to open|verb
cerrar|to close|verb
dar|to give|verb
traer|to bring|verb
llevar|to carry / take|verb
poner|to put|verb
sacar|to take out|verb
entrar|to enter|verb
salir|to leave / go out|verb
llegar|to arrive|verb
volver|to return|verb
caminar|to walk|verb
correr|to run|verb
viajar|to travel|verb
conducir|to drive|verb
esperar|to wait / hope|verb
buscar|to look for|verb
encontrar|to find|verb
necesitar|to need|verb
querer|to want / love|verb
poder|to be able to|verb
saber|to know|verb
conocer|to know / meet|verb
gustar|to like|verb
preferir|to prefer|verb
dormir|to sleep|verb
despertar|to wake up|verb
levantarse|to get up|verb
ducharse|to shower|verb
vestirse|to get dressed|verb
lavar|to wash|verb
limpiar|to clean|verb
ayudar|to help|verb
llamar|to call|verb
usar|to use|verb
empezar|to begin|verb
terminar|to finish|verb
jugar|to play|verb
cantar|to sing|verb
bailar|to dance|verb
pensar|to think|verb
entender|to understand|verb
recordar|to remember|verb
olvidar|to forget|verb
amar|to love|verb
llorar|to cry|verb
reír|to laugh|verb
sonreír|to smile|verb
doler|to hurt|verb
toser|to cough|verb
nadar|to swim|verb
dibujar|to draw|verb
subir|to go up|verb
bajar|to go down|verb
pasear|to stroll|verb
visitar|to visit|verb
invitar|to invite|verb
quedar|to stay / arrange|verb
sentarse|to sit down|verb
pararse|to stop|verb
seguir|to follow / continue|verb
probar|to try / taste|verb
pedir|to ask for / order|verb
felicitar|to congratulate|verb
yo|I|pron
tú|you (informal)|pron
usted|you (formal)|pron
él|he|pron
ella|she|pron
nosotros|we|pron
vosotros|you all|pron
ellos|they|pron
ellas|they (female)|pron
me|me|pron
te|you|pron
se|himself / herself|pron
nos|us|pron
lo|it / him|pron
la|her / it|pron
los|them|pron
las|them|pron
mi|my|pron
tu|your|pron
su|his / her / their|pron
nuestro|our|pron
este|this|pron
ese|that|pron
aquel|that (far)|pron
algo|something|pron
nada|nothing|pron
alguien|someone|pron
nadie|nobody|pron
todo|everything / all|pron
otro|other|pron
mismo|same|pron
el|the|det
un|a|det
una|a|det
unos|some|det
unas|some|det
mucho|much|det
poco|little|det
cada|each|det
algún|some|det
ningún|no|det
en|in / on|prep
de|of / from|prep
a|to|prep
con|with|prep
sin|without|prep
por|for / by|prep
para|for / in order to|prep
hacia|towards|prep
hasta|until|prep
desde|from / since|prep
entre|between|prep
sobre|on / about|prep
delante|in front|prep
detrás|behind|prep
cerca|near|prep
lejos|far|prep
y|and|conj
e|and (before i)|conj
o|or|conj
pero|but|conj
porque|because|conj
si|if|conj
que|that / than|conj
como|as / like|conj
cuando|when|conj
donde|where|conj
muy|very|adv
también|also|adv
tampoco|neither|adv
aquí|here|adv
allí|there|adv
ahora|now|adv
hoy|today|adv
ayer|yesterday|adv
mañana|tomorrow|adv
siempre|always|adv
nunca|never|adv
bien|well|adv
mal|badly|adv
así|like this|adv
luego|then / later|adv
después|after|adv
antes|before|adv
ya|already|adv
todavía|still|adv
solo|only|adv
claro|of course|adv
qué|what|pron
quién|who|pron
dónde|where|pron
cuándo|when|pron
cómo|how|pron
cuánto|how much|pron
cuántos|how many|pron
cuál|which|pron
por qué|why|pron
cero|zero|num
uno|one|num
dos|two|num
tres|three|num
cuatro|four|num
cinco|five|num
seis|six|num
siete|seven|num
ocho|eight|num
nueve|nine|num
diez|ten|num
once|eleven|num
doce|twelve|num
trece|thirteen|num
catorce|fourteen|num
quince|fifteen|num
dieciséis|sixteen|num
diecisiete|seventeen|num
dieciocho|eighteen|num
diecinueve|nineteen|num
veinte|twenty|num
veintiuno|twenty-one|num
treinta|thirty|num
cuarenta|forty|num
cincuenta|fifty|num
sesenta|sixty|num
setenta|seventy|num
ochenta|eighty|num
noventa|ninety|num
cien|one hundred|num
mil|one thousand|num
primero|first|num
segundo|second|num
tercero|third|num
alumno|student (male)|noun
alumna|student (female)|noun
aula|classroom|noun
bocadillo|sandwich|noun
botella|bottle|noun
caja|box|noun
camión|truck|noun
campo|countryside|noun
canción|song|noun
cartera|wallet|noun
compañero|classmate / companion|noun
curso|course / school year|noun
cuadro|picture|noun
dependiente|shop assistant|noun
deporte|sport|noun
edificio|building|noun
ejemplo|example|noun
ejercicio|exercise|noun
entrada|entrance / ticket|noun
fiesta|party|noun
fútbol|football|noun
galleta|biscuit|noun
grupo|group|noun
guitarra|guitar|noun
historia|story / history|noun
invierno|winter|noun
lección|lesson|noun
lengua|language / tongue|noun
letra|letter / lyrics|noun
lista|list|noun
luz|light|noun
maestro|teacher (male)|noun
marido|husband|noun
miel|honey|noun
minuto|minute|noun
mundo|world|noun
naturaleza|nature|noun
nieto|grandson|noun
norte|north|noun
nota|note / grade|noun
número|number|noun
nube|cloud|noun
oeste|west|noun
ola|wave|noun
otoño|autumn|noun
oveja|sheep|noun
país|country|noun
palabra|word|noun
pariente|relative|noun
paz|peace|noun
piedra|stone|noun
policía|police|noun
pregunta|question|noun
premio|prize|noun
primavera|spring|noun
programa|programme|noun
razón|reason|noun
regalo|present / gift|noun
regla|rule / ruler|noun
revista|magazine|noun
ruido|noise|noun
sabor|flavour|noun
sendero|path|noun
sitio|place|noun
sobrino|nephew|noun
sorpresa|surprise|noun
sur|south|noun
tarea|task / homework|noun
televisión|television|noun
tierra|earth / land|noun
toro|bull|noun
verano|summer|noun
vida|life|noun
vino|wine|noun
visita|visit|noun
voz|voice|noun
zona|area|noun
andar|to walk|verb
apagar|to switch off|verb
arreglar|to fix|verb
barrer|to sweep|verb
cambiar|to change|verb
cenar|to have dinner|verb
comenzar|to begin|verb
compartir|to share|verb
contar|to count / tell|verb
cortar|to cut|verb
cuidar|to look after|verb
desayunar|to have breakfast|verb
encender|to switch on|verb
enseñar|to teach / show|verb
explicar|to explain|verb
fumar|to smoke|verb
ganar|to win / earn|verb
gastar|to spend|verb
guardar|to keep|verb
llenar|to fill|verb
llover|to rain|verb
parar|to stop|verb
perder|to lose|verb
prestar|to lend|verb
quitar|to remove|verb
regresar|to return|verb
romper|to break|verb
sentir|to feel|verb
tocar|to touch / play|verb
alegre|cheerful|adj
amable|kind|adj
antiguo|old / ancient|adj
atento|attentive|adj
cercano|nearby|adj
cómodo|comfortable|adj
correcto|correct|adj
débil|weak|adj
divertido|fun|adj
dulce|sweet|adj
duro|hard|adj
encantado|delighted|adj
enorme|huge|adj
equivocado|wrong|adj
estrecho|narrow|adj
estupendo|great|adj
fino|fine / thin|adj
frágil|fragile|adj
fuerte|strong|adj
guapo|handsome|adj
igual|equal / same|adj
inteligente|intelligent|adj
listo|clever / ready|adj
lleno|full|adj
mejor|better|adj
menor|younger|adj
moderno|modern|adj
necesario|necessary|adj
oscuro|dark|adj
perfecto|perfect|adj
pobre|poor|adj
peligroso|dangerous|adj
peor|worse|adj
pesado|heavy|adj
plano|flat|adj
precioso|beautiful|adj
rico|rich / tasty|adj
rubio|blond|adj
sano|healthy|adj
seco|dry|adj
serio|serious|adj
simpático|nice|adj
suave|soft|adj
tarde|late|adj
temprano|early|adj
tranquilo|calm|adj
último|last|adj
único|only|adj
útil|useful|adj
verdadero|true|adj
abajo|below / downstairs|adv
afuera|outside|adv
ahora mismo|right now|adv
anoche|last night|adv
antes de|before|adv
arriba|upstairs / up|adv
aún|still / yet|adv
bastante|quite / enough|adv
casi|almost|adv
demasiado|too much|adv
despacio|slowly|adv
después de|after|adv
enfrente|opposite|adv
entonces|then|adv
esta noche|tonight|adv
esta tarde|this afternoon|adv
esta mañana|this morning|adv
hoy en día|nowadays|adv
juntos|together|adv
lejos de|far from|adv
mañana por la mañana|tomorrow morning|adv
otra vez|again|adv
poco a poco|little by little|adv
pronto|soon|adv
quien|who|pron
tiempo|time|noun
semana|week|noun
mes|month|noun
año|year|noun
hora|hour|noun
día|day|noun
noche|night|noun
vaca|cow|noun
pez|fish|noun
mariposa|butterfly|noun
estrella|star|noun
luna|moon|noun
bosque|forest|noun
hierba|grass|noun
carpeta|folder|noun
bolsa|bag|noun
paraguas|umbrella|noun
gafas|glasses|noun
traje|suit|noun
corbata|tie|noun
guante|glove|noun
bufanda|scarf|noun
pijama|pyjamas|noun
cinturón|belt|noun
anillo|ring|noun
juguete|toy|noun
pelota|ball|noun
hola|hello|interj
adiós|goodbye|interj
buenos días|good morning|interj
buenas tardes|good afternoon|interj
buenas noches|good night|interj
gracias|thank you|interj
de nada|you're welcome|interj
por favor|please|interj
perdón|sorry / excuse me|interj
sí|yes|interj
no|no|interj
vale|okay|interj
muy bien|very well|interj
mucho gusto|nice to meet you|interj
hasta luego|see you later|interj
hasta mañana|see you tomorrow|interj
bienvenido|welcome|interj
señor|Mr / sir|interj
señora|Mrs / madam|interj
señorita|miss|interj
amigo|friend|interj
amiga|friend (female)|interj
chico|boy|noun
chica|girl|noun
hombre|man|noun
mujer|woman|noun
persona|person|noun
gente|people|noun
familia|family|noun
padre|father|noun
madre|mother|noun
papá|dad|noun
mamá|mom|noun
hijo|son|noun
hija|daughter|noun
hermano|brother|noun
hermana|sister|noun
abuelo|grandfather|noun
abuela|grandmother|noun
tío|uncle|noun
tía|aunt|noun
primo|cousin (male)|noun
prima|cousin (female)|noun
esposo|husband|noun
esposa|wife|noun
niño|boy / child|noun
niña|girl / child|noun
bebé|baby|noun
nombre|name|noun
apellido|surname|noun
edad|age|noun
cumpleaños|birthday|noun
novio|boyfriend|noun
novia|girlfriend|noun
vecino|neighbour|noun
agua|water|noun
café|coffee|noun
té|tea|noun
leche|milk|noun
pan|bread|noun
arroz|rice|noun
huevo|egg|noun
queso|cheese|noun
carne|meat|noun
pollo|chicken|noun
pescado|fish|noun
fruta|fruit|noun
manzana|apple|noun
plátano|banana|noun
fresa|strawberry|noun
uva|grape|noun
verdura|vegetable|noun
tomate|tomato|noun
cebolla|onion|noun
patata|potato|noun
ensalada|salad|noun
sopa|soup|noun
comida|food / meal|noun
desayuno|breakfast|noun
almuerzo|lunch|noun
cena|dinner|noun
restaurante|restaurant|noun
cafetería|café|noun
bar|bar|noun
mesa|table|noun
silla|chair|noun
plato|plate / dish|noun
vaso|glass|noun
taza|cup|noun
tenedor|fork|noun
cuchara|spoon|noun
cuchillo|knife|noun
servilleta|napkin|noun
cuenta|bill|noun
carta|menu / letter|noun
camarero|waiter|noun
cocina|kitchen / cooking|noun
sal|salt|noun
azúcar|sugar|noun
aceite|oil|noun
panadería|bakery|noun
mercado|market|noun
menú|menu|noun
postre|dessert|noun
helado|ice cream|noun
pastel|cake|noun
hambre|hunger|noun
sed|thirst|noun
casa|house / home|noun
piso|flat / floor|noun
habitación|room|noun
dormitorio|bedroom|noun
salón|living room|noun
baño|bathroom|noun
puerta|door|noun
ventana|window|noun
pared|wall|noun
suelo|floor|noun
techo|ceiling|noun
cama|bed|noun
sofá|sofa|noun
armario|wardrobe|noun
estantería|shelf|noun
lámpara|lamp|noun
espejo|mirror|noun
reloj|clock / watch|noun
llave|key|noun
nevera|fridge|noun
lavadora|washing machine|noun
planta|plant|noun
jardín|garden|noun
balcón|balcony|noun
escalera|stairs|noun
llamada|call|noun
teléfono|telephone|noun
libro|book|noun
cuaderno|notebook|noun
bolígrafo|pen|noun
lápiz|pencil|noun
papel|paper|noun
foto|photo|noun
música|music|noun
película|film|noun
juego|game|noun
ropa|clothes|noun
camisa|shirt|noun
camiseta|T-shirt|noun
pantalón|trousers|noun
falda|skirt|noun
vestido|dress|noun
zapato|shoe|noun
calcetín|sock|noun
abrigo|coat|noun
chaqueta|jacket|noun
sombrero|hat|noun
bolso|bag|noun
dinero|money|noun
precio|price|noun
tienda|shop|noun
supermercado|supermarket|noun
compra|purchase|noun
tarjeta|card|noun
efectivo|cash|noun
ciudad|city|noun
pueblo|village / town|noun
calle|street|noun
plaza|square|noun
parque|park|noun
museo|museum|noun
teatro|theatre|noun
cine|cinema|noun
hotel|hotel|noun
estación|station|noun
aeropuerto|airport|noun
autobús|bus|noun
tren|train|noun
coche|car|noun
metro|underground|noun
bicicleta|bicycle|noun
avión|plane|noun
barco|boat|noun
taxi|taxi|noun
camino|path / way|noun
dirección|address / direction|noun
centro|centre|noun
izquierda|left|noun
derecha|right|noun
recto|straight|noun
mapa|map|noun
viaje|journey / trip|noun
billete|ticket|noun
maleta|suitcase|noun
playa|beach|noun
montaña|mountain|noun
río|river|noun
mar|sea|noun
puente|bridge|noun
iglesia|church|noun
hospital|hospital|noun
farmacia|pharmacy|noun
banco|bank|noun
escuela|school|noun
universidad|university|noun
trabajo|work / job|noun
oficina|office|noun
clase|class|noun
examen|exam|noun
deberes|homework|noun
profesor|teacher|noun
estudiante|student|noun
médico|doctor|noun
enfermera|nurse|noun
cielo|sky|noun
sol|sun|noun
lluvia|rain|noun
nieve|snow|noun
viento|wind|noun
lunes|Monday|noun
martes|Tuesday|noun
miércoles|Wednesday|noun
jueves|Thursday|noun
viernes|Friday|noun
sábado|Saturday|noun
domingo|Sunday|noun
enero|January|noun
febrero|February|noun
marzo|March|noun
abril|April|noun
mayo|May|noun
junio|June|noun
julio|July|noun
agosto|August|noun
septiembre|September|noun
octubre|October|noun
noviembre|November|noun
diciembre|December|noun
encima|above|adv
        """.trimIndent(),
    )

    private val A2_NEW_WORDS = parse(
        """
acabar|to finish|verb
acompañar|to accompany|verb
aconsejar|to advise|verb
acordar|to agree|verb
acostarse|to go to bed|verb
acostumbrarse|to get used to|verb
adelgazar|to lose weight|verb
admirar|to admire|verb
adoptar|to adopt|verb
afectar|to affect|verb
afeitarse|to shave|verb
agarrar|to grab|verb
agradecer|to thank|verb
aguantar|to bear|verb
ahorrar|to save|verb
alegrarse|to be glad|verb
alejarse|to move away|verb
aliviar|to relieve|verb
almorzar|to have lunch|verb
alojarse|to stay|verb
alquilar|to rent|verb
amanecer|to dawn|verb
amenazar|to threaten|verb
añadir|to add|verb
anunciar|to announce|verb
aparecer|to appear|verb
apartar|to move aside|verb
apoyar|to support|verb
apreciar|to appreciate|verb
aprender de memoria|to memorise|verb
apresurarse|to hurry|verb
apretar|to squeeze|verb
aprobar|to approve|verb
aprovechar|to take advantage of|verb
arrepentirse|to regret|verb
arriesgar|to risk|verb
asistir|to attend|verb
asustar|to frighten|verb
atender|to attend to|verb
atravesar|to cross|verb
atreverse|to dare|verb
aumentar|to increase|verb
avanzar|to advance|verb
averiguar|to find out|verb
avisar|to warn|verb
bastar|to be enough|verb
besar|to kiss|verb
brillar|to shine|verb
brindar|to toast|verb
caber|to fit|verb
caer|to fall|verb
calcular|to calculate|verb
calentar|to heat|verb
callar|to be quiet|verb
cansarse|to get tired|verb
carecer|to lack|verb
cargar|to load|verb
casarse|to get married|verb
castigar|to punish|verb
causar|to cause|verb
celebrar|to celebrate|verb
cepillarse|to brush|verb
charlar|to chat|verb
chocar|to crash|verb
clasificar|to classify|verb
cobrar|to charge|verb
coincidir|to coincide|verb
colaborar|to collaborate|verb
colgar|to hang|verb
colocar|to place|verb
comentar|to comment|verb
comenzar a|to begin to|verb
cometer|to commit|verb
comparar|to compare|verb
competir|to compete|verb
complicar|to complicate|verb
componer|to compose|verb
comportarse|to behave|verb
comprender|to understand|verb
comprobar|to check|verb
comunicar|to communicate|verb
concluir|to conclude|verb
condenar|to condemn|verb
confesar|to confess|verb
confiar|to trust|verb
confirmar|to confirm|verb
confundir|to confuse|verb
congelar|to freeze|verb
conseguir|to achieve|verb
consentir|to allow|verb
conservar|to keep|verb
considerar|to consider|verb
consistir|to consist|verb
construir|to build|verb
consultar|to consult|verb
consumir|to consume|verb
contagiar|to infect|verb
contar con|to count on|verb
contener|to contain|verb
continuar|to continue|verb
contribuir|to contribute|verb
controlar|to control|verb
convencer|to convince|verb
convertirse|to become|verb
convivir|to live together|verb
copiar|to copy|verb
corregir|to correct|verb
crear|to create|verb
crecer|to grow|verb
creer|to believe|verb
cruzar|to cross|verb
cubrir|to cover|verb
cuidarse|to take care|verb
cumplir|to fulfil|verb
curar|to cure|verb
dañar|to damage|verb
dar a conocer|to announce|verb
dar con|to find|verb
dar igual|to not matter|verb
dar las gracias|to thank|verb
dar miedo|to scare|verb
dar permiso|to give permission|verb
dar un paseo|to take a walk|verb
darse cuenta|to realise|verb
deber|to owe|verb
decidir|to decide|verb
decidirse|to make up one's mind|verb
dedicar|to dedicate|verb
dejar de|to stop|verb
demostrar|to demonstrate|verb
denunciar|to report|verb
depender|to depend|verb
derretir|to melt|verb
desaparecer|to disappear|verb
desarrollar|to develop|verb
describir|to describe|verb
descubrir|to discover|verb
desear|to wish|verb
deshacer|to undo|verb
despedirse|to say goodbye|verb
despertarse|to wake up|verb
destruir|to destroy|verb
detener|to stop|verb
devolver|to return|verb
dirigir|to direct|verb
disfrutar|to enjoy|verb
disminuir|to decrease|verb
disponer|to have available|verb
distinguir|to distinguish|verb
distribuir|to distribute|verb
divertirse|to have fun|verb
dividir|to divide|verb
doblar|to fold|verb
echar|to throw|verb
echar de menos|to miss|verb
elegir|to choose|verb
eliminar|to eliminate|verb
enamorarse|to fall in love|verb
encantar|to delight|verb
encargar|to order|verb
encerrar|to lock in|verb
encontrarse|to meet|verb
enfadarse|to get angry|verb
enfrentarse|to face|verb
engañar|to deceive|verb
enterarse|to find out|verb
entregar|to deliver|verb
entrenar|to train|verb
enviar|to send|verb
equivocarse|to be mistaken|verb
escaparse|to escape|verb
escoger|to choose|verb
esconder|to hide|verb
esperar a|to wait for|verb
evitar|to avoid|verb
exigir|to demand|verb
existir|to exist|verb
experimentar|to experience|verb
exponer|to expose|verb
expresar|to express|verb
extender|to extend|verb
fabricar|to manufacture|verb
faltar|to be missing|verb
fascinar|to fascinate|verb
fijarse|to pay attention|verb
fingir|to pretend|verb
firmar|to sign|verb
florecer|to bloom|verb
formar|to form|verb
frecuentar|to frequent|verb
freír|to fry|verb
funcionar|to work|verb
fundar|to found|verb
girar|to turn|verb
gritar|to shout|verb
guardar cama|to stay in bed|verb
guiar|to guide|verb
hacer caso|to pay attention|verb
hacer daño|to hurt|verb
hacer ejercicio|to exercise|verb
hacer falta|to be necessary|verb
hacer las compras|to do the shopping|verb
hacer un favor|to do a favour|verb
hacerse cargo|to take charge|verb
herir|to injure|verb
heredar|to inherit|verb
huir|to flee|verb
imaginar|to imagine|verb
impedir|to prevent|verb
importar|to matter|verb
imprimir|to print|verb
incluir|to include|verb
indicar|to indicate|verb
insistir|to insist|verb
instalar|to install|verb
intentar|to try|verb
interesar|to interest|verb
interrumpir|to interrupt|verb
inventar|to invent|verb
investigar|to investigate|verb
irse|to leave|verb
juntar|to join|verb
jurar|to swear|verb
ladrar|to bark|verb
lamentar|to regret|verb
lanzar|to throw|verb
lastimar|to hurt|verb
librar|to free|verb
lograr|to achieve|verb
luchar|to fight|verb
lucir|to wear|verb
madrugar|to get up early|verb
mandar|to send|verb
mantener|to maintain|verb
maquillarse|to put on makeup|verb
marcar|to mark|verb
matar|to kill|verb
mejorar|to improve|verb
mentir|to lie|verb
merecer|to deserve|verb
meterse|to get into|verb
mezclar|to mix|verb
molestar|to bother|verb
montar|to ride|verb
morir|to die|verb
mover|to move|verb
moverse|to move around|verb
mudarse|to move house|verb
nacer|to be born|verb
negar|to deny|verb
negociar|to negotiate|verb
notar|to notice|verb
obedecer|to obey|verb
obligar|to force|verb
observar|to observe|verb
obtener|to obtain|verb
ocurrir|to happen|verb
ofrecer|to offer|verb
opinar|to think|verb
oponerse|to oppose|verb
organizar|to organise|verb
parecer|to seem|verb
participar|to participate|verb
pasar|to pass|verb
pasarlo bien|to have a good time|verb
patinar|to skate|verb
pedir disculpas|to apologise|verb
pegar|to hit|verb
peinarse|to comb hair|verb
pelear|to fight|verb
perdonar|to forgive|verb
permanecer|to remain|verb
permitir|to allow|verb
pertenecer|to belong|verb
pesar|to weigh|verb
pescar|to fish|verb
picar|to chop|verb
pintar|to paint|verb
planear|to plan|verb
plantar|to plant|verb
ponerse|to put on|verb
ponerse de acuerdo|to agree|verb
practicar|to practise|verb
predecir|to predict|verb
preocuparse|to worry|verb
presentar|to present|verb
presentarse|to introduce oneself|verb
prestar atención|to pay attention|verb
pretender|to intend|verb
prever|to foresee|verb
producir|to produce|verb
prohibir|to forbid|verb
prometer|to promise|verb
promover|to promote|verb
pronunciar|to pronounce|verb
proponer|to propose|verb
proteger|to protect|verb
protestar|to protest|verb
provocar|to provoke|verb
publicar|to publish|verb
quedarse|to stay|verb
quebrar|to break|verb
quemar|to burn|verb
querer decir|to mean|verb
realizar|to carry out|verb
rechazar|to reject|verb
recibir|to receive|verb
reciclar|to recycle|verb
recomendar|to recommend|verb
reconocer|to recognise|verb
recostarse|to lie down|verb
recuperar|to recover|verb
referir|to refer|verb
regalar|to give as a gift|verb
regatear|to bargain|verb
registrar|to register|verb
rehusar|to refuse|verb
relajarse|to relax|verb
rellenar|to fill in|verb
renovar|to renew|verb
reparar|to repair|verb
repartir|to distribute|verb
repasar|to review|verb
representar|to represent|verb
reservar|to reserve|verb
resolver|to solve|verb
respirar|to breathe|verb
responder|to answer|verb
resultar|to turn out|verb
resumir|to summarise|verb
retirar|to withdraw|verb
retrasar|to delay|verb
reunirse|to meet|verb
revelar|to reveal|verb
revisar|to check|verb
robar|to steal|verb
rogar|to beg|verb
salir con|to go out with|verb
saludar|to greet|verb
salvar|to save|verb
satisfacer|to satisfy|verb
secar|to dry|verb
seleccionar|to select|verb
señalar|to point out|verb
separar|to separate|verb
servir|to serve|verb
significar|to mean|verb
solicitar|to apply for|verb
soltar|to release|verb
sonar|to sound|verb
soñar|to dream|verb
soportar|to bear|verb
sorprender|to surprise|verb
sospechar|to suspect|verb
sufrir|to suffer|verb
sugerir|to suggest|verb
sumar|to add up|verb
suponer|to suppose|verb
surgir|to arise|verb
suspender|to fail|verb
tapar|to cover|verb
tardar|to take time|verb
temblar|to tremble|verb
temer|to fear|verb
tender|to hang out|verb
tirar|to throw|verb
torcer|to twist|verb
traducir|to translate|verb
tragar|to swallow|verb
tratar|to treat|verb
tratar de|to try to|verb
triunfar|to succeed|verb
tumbarse|to lie down|verb
unir|to unite|verb
utilizar|to use|verb
vaciar|to empty|verb
valer|to be worth|verb
variar|to vary|verb
vendar|to bandage|verb
vencer|to defeat|verb
vestir|to dress|verb
vigilar|to watch|verb
volar|to fly|verb
volverse|to become|verb
votar|to vote|verb
academia|academy|noun
aceite de oliva|olive oil|noun
acera|pavement|noun
acuerdo|agreement|noun
advertencia|warning|noun
aerolínea|airline|noun
afición|hobby|noun
agricultura|agriculture|noun
agua mineral|mineral water|noun
aguja|needle|noun
ahorro|saving|noun
alcohol|alcohol|noun
alegría|joy|noun
alergia|allergy|noun
alfombra|carpet|noun
alimento|food|noun
almacén|store|noun
alquiler|rent|noun
ambiente|environment|noun
amistad|friendship|noun
amor|love|noun
anciano|elderly person|noun
anuncio|advertisement|noun
apetito|appetite|noun
apoyo|support|noun
área|area|noun
arena|sand|noun
argumento|argument|noun
arreglo|repair|noun
arte|art|noun
artículo|article|noun
ascensor|lift|noun
asiento|seat|noun
asistente|assistant|noun
aspecto|appearance|noun
aventura|adventure|noun
aviso|notice|noun
ayuda|help|noun
baile|dance|noun
bandera|flag|noun
bañador|swimsuit|noun
barrio|neighbourhood|noun
basura|rubbish|noun
batería|battery|noun
bebida|drink|noun
beca|scholarship|noun
biblioteca|library|noun
billete de ida|one-way ticket|noun
billete de ida y vuelta|return ticket|noun
biografía|biography|noun
blusa|blouse|noun
boda|wedding|noun
bolsillo|pocket|noun
bombero|firefighter|noun
bota|boot|noun
botiquín|first-aid kit|noun
brisa|breeze|noun
brújula|compass|noun
buzón|mailbox|noun
cabello|hair|noun
cabina|cabin|noun
cable|cable|noun
caja fuerte|safe|noun
calefacción|heating|noun
zumo|juice|noun
        """.trimIndent(),
    )

    /** Unit -> orderIndex of this unit's first new vocabulary lesson. */
    private val FIRST_ORDER = mapOf(
        10 to 3, 11 to 3, 12 to 3, 13 to 3, 14 to 3, 15 to 2, 16 to 2, 17 to 2,
        18 to 4, 19 to 5,
    )

    val payloads: List<ReadingUnitPayload> by lazy {
        var lessonId = 1000
        var challengeId = 2_000_000
        var optionId = 20_000_000

        val byUnit = mutableMapOf<Int, MutableList<ScopeWord>>()
        (10..17).forEach { byUnit[it] = mutableListOf() }
        (18..19).forEach { byUnit[it] = mutableListOf() }

        val a1Units = (10..17).toList()
        A1_WORDS.forEachIndexed { i, w -> byUnit.getValue(a1Units[i * a1Units.size / A1_WORDS.size]).add(w) }
        val a2Units = (18..19).toList()
        A2_NEW_WORDS.forEachIndexed { i, w -> byUnit.getValue(a2Units[i * a2Units.size / A2_NEW_WORDS.size]).add(w) }

        val result = mutableListOf<ReadingUnitPayload>()
        for (unitId in (10..19)) {
            val lessons = mutableListOf<LessonEntity>()
            val challenges = mutableListOf<ChallengeEntity>()
            val options = mutableListOf<ChallengeOptionEntity>()
            var order = FIRST_ORDER.getValue(unitId)
            chunkLessons(byUnit.getValue(unitId)).forEach { chunk ->
                val id = lessonId++
                val title = "Vocabulary: " + chunk.first().lemma + " - " + chunk.last().lemma
                lessons += LessonEntity(id = id, unitId = unitId, title = title, orderIndex = order++)
                var localOrder = 0
                chunk.forEach { word ->
                    val introChallenge = challengeId++
                    challenges += ChallengeEntity(
                        id = introChallenge,
                        lessonId = id,
                        type = ChallengeType.INTRO,
                        question = word.gloss,
                        orderIndex = localOrder++,
                    )
                    options += ChallengeOptionEntity(
                        id = optionId++,
                        challengeId = introChallenge,
                        text = word.lemma,
                        correct = true,
                        audioSrc = pilotAudioSrc(unitId, word.lemma),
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
                    val distractors = (1 until chunk.size)
                        .map { (index + it) % chunk.size }
                        .map { chunk[it] }
                        .filter { it.lemma != word.lemma }
                        .distinctBy { it.lemma.lowercase(Locale.ROOT) }
                        .take(2)
                    val choices = mutableListOf(word to true)
                    distractors.forEach { choices += it to false }
                    val ordered = choices.sortedBy { it.first.lemma.lowercase(Locale.ROOT) }.toMutableList()
                    val correctEntry = ordered.removeAt(ordered.indexOfFirst { it.second })
                    ordered.add((index % (ordered.size + 1)), correctEntry)
                    ordered.forEach { (choice, correct) ->
                        options += ChallengeOptionEntity(
                            id = optionId++,
                            challengeId = challenge,
                            text = choice.lemma,
                            correct = correct,
                            audioSrc = pilotAudioSrc(unitId, choice.lemma),
                        )
                    }
                }
            }
            result += ReadingUnitPayload(unitId, lessons, emptyList(), challenges, options)
        }
        result
    }

    /**
     * Pilot batch: unit 13 vocabulary reads bundled clips. Every other unit
     * still falls back to platform TTS until its audio batch lands.
     */
    private const val PILOT_AUDIO_UNIT = 13

    private fun pilotAudioSrc(unitId: Int, lemma: String): String? =
        if (unitId == PILOT_AUDIO_UNIT) "asset:///audio/es/${audioSlug(lemma)}.ogg" else null

    private fun audioSlug(lemma: String): String {
        val decomposed = Normalizer.normalize(lemma.lowercase(Locale.ROOT), Normalizer.Form.NFD)
        val stripped = buildString {
            decomposed.forEach { c ->
                if (Character.getType(c) != Character.NON_SPACING_MARK.toInt()) append(c)
            }
        }
        return stripped.replace(Regex("[^a-z0-9]+"), "_").trim('_')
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
                    donor[k] = tiny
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
