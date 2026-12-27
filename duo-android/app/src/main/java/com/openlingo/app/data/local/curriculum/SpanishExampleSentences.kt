package com.openlingo.app.data.local.curriculum

/** Example sentence for every taught Spanish scope lemma (see docs/curriculum-scope/spanish-examples.tsv). */
internal object SpanishExampleSentences {
    private val BY_LEMMA: Map<String, String> = """
cabeza|Tengo demasiadas cosas en la cabeza estos días.
cara|En su cara aparecieron el temor y la preocupación.
ojo|No veo nada con el ojo derecho.
nariz|Pinocho dice: "Ahora me va a crecer la nariz".
boca|Se quedaron con la boca abierta.
oreja|Él escuchaba con la oreja pegada a la puerta.
diente|A caballo regalado no le mires el diente.
pelo|Jane llevaba un lazo amarillo en el pelo.
cuello|Me duele el cuello y no puedo girarlo.
brazo|Él llevaba un libro bajo el brazo.
mano|Más vale pájaro en mano que ciento volando.
dedo|¡Introduce el dedo a través de la garganta!
pierna|La bala acertó al policía en la pierna.
pie|La biblioteca está a cinco minutos a pie.
espalda|La muchacha dio la espalda al hombre.
estómago|Es obvio por qué tienes un dolor de estómago.
corazón|Ojos que no ven, corazón que no siente.
cuerpo|Comer demasiado no es bueno para el cuerpo.
salud|Él es viejo, pero tiene muy buena salud.
dolor|Se me ha ido el dolor de cabeza.
fiebre|Tengo tos y un poco de fiebre.
catarro|Ella estaba ausente simplemente porque cogió un catarro.
medicina|No siempre una medicina amarga es la que funciona.
pastilla|Ir a toda pastilla es propio de fanfarrones.
receta|Aquí tiene usted una receta para unos comprimidos.
descanso|Por favor toma un descanso por unos días.
sueño|Algún día mi sueño se hará realidad.
color|El color que me encanta es el rojo.
animal|El único animal que ríe es el hombre.
perro|El perro estaba olfateando un palo.
gato|Ella tiene un gato. El gato es blanco.
pájaro|Vi a un pájaro volar sobre el árbol.
caballo|Es solitario en la silla desde que el caballo murió.
flor|He ido a ver los cerezos en flor.
árbol|El mono está trepando a un árbol alto.
hoja|Para de escribir y entrega tu hoja.
rojo|Ponme un poco de brandy en el té rojo.
azul|Me gustaría probarme la falda azul rayada.
verde|Bill se enfadó y puso verde a Dick.
amarillo|Tienen la cara pintada de morado y amarillo.
negro|Combinando los tres colores primarios se obtiene el negro.
blanco|—¿Qué pasa? —preguntó el pequeño conejo blanco.
gris|Tenía gris el pelo de la cabeza.
marrón|¿Quién es la mujer del abrigo marrón?
rosa|Esta rosa silvestre desprende un aroma dulce.
naranja|"Sí, zumo de naranja por favor," dice Mike.
grande|Tokio es la ciudad más grande de Japón.
pequeño|—¿Cuál es tu deseo? —preguntó el pequeño conejo blanco.
nuevo|Mi jefe rechazó el presupuesto para el nuevo proyecto.
viejo|Él es el doble de viejo que yo.
bueno|Mi papá me dijo donde sería bueno ir.
malo|El tiempo estuvo malo todos los días.
bonito|La Tierra es un planeta pequeño pero bonito.
feo|No sales feo en las fotos, eres así.
alto|Él es igual de alto que mi padre.
bajo|La buena cosecha bajó el precio del arroz.
largo|Ella tenía el cabello largo y rubio.
corto|Este es el camino más corto a la estación.
gordo|Estaba tan gordo que el cuello no le cerraba.
delgado|Es más cortés decir delgado que flaco.
joven|El pobre joven finalmente se convirtió en un gran artista.
mayor|Ayer me peleé con mi hermano mayor.
feliz|Él no tuvo una muerte feliz.
triste|La película era tan triste que todos lloraron.
cansado|Estoy cansado y no puedo caminar más.
contento|Cada vez que lo veo me pongo muy contento.
enfermo|Para empeorar las cosas, su esposa se enfermó.
ocupado|Cuando le pregunté, él estaba ocupado trabajando.
fácil|Será fácil acabar este trabajo antes del martes.
difícil|Este problema es muy difícil y yo no sé resolverlo.
caro|¿Para qué has comprado este diccionario tan caro?
barato|En París, me hospedé en un hotel barato.
limpio|Ella siempre tiene el suelo barrido y limpio.
sucio|Mamá está lavando al perro porque está sucio.
abierto|Se ha abierto la veda de la trucha ayu.
cerrado|Este museo ha estado cerrado por cinco años.
caliente|Necesito una taza de café caliente.
frío|Ese día hizo frío, además comenzó a llover.
rápido|Corre lo más rápido que puedas.
lento|Él es lento para tomar decisiones, pero rápido actuando.
ser|El aprendizaje no debe ser forzado, sino estimulado.
estar|No se puede estar en misa y repicando.
tener|Siempre me he preguntado cómo será tener hermanos.
haber|Probablemente ella no olvidará haber escuchado esa triste canción.
hacer|No es algo que pueda hacer cualquiera.
ir|Me tengo que ir a la cama.
venir|Es una pena que no puedas venir.
ver|Haré mi tarea después de ver televisión.
mirar|No es correcto mirar fijamente a personas desconocidas.
oír|Ella se entristeció al oír la noticia.
escuchar|Nos sorprendió escuchar lo que había pasado.
hablar|¡Sería genial si pudiera hablar diez idiomas!
decir|"A decir verdad, tengo vértigo." "¡Eres un cobarde!"
contestar|Él era lo bastante inteligente para contestar esa pregunta.
preguntar|Puedes preguntar al chico que está jugando allí.
leer|Hasta aquí es lo que puedo leer.
escribir|Él se equivoca constantemente al escribir en inglés.
aprender|Yo pensaba que te gustaba aprender cosas nuevas.
estudiar|Me voy a Francia a estudiar pintura.
trabajar|El Sr. Kato era demasiado mayor para trabajar.
descansar|Después de tantas visitas queremos descansar un poco.
vivir|Los humanos nunca fueron hechos para vivir eternamente.
comer|No quiero comer fuera esta noche.
beber|Para empeorar las cosas, comenzó a beber sake.
tomar|Fui tonto por tomar en serio lo que él dijo.
cocinar|A él le gusta cocinar para su familia.
preparar|Me tengo que preparar para el examen.
comprar|Creo que él quiere comprar un diccionario nuevo.
pagar|Mira que ella no necesitaba pagar ese dinero.
vender|¿Me podrías vender el libro por quinientos yenes?
abrir|No abrir antes de que pare el tren.
cerrar|Tuvimos que cerrar la ventana por los mosquitos.
dar|Las personas deben dar lo mejor de sí mismas.
traer|Olvidé traer algo con que escribir.
llevar|Deberías llevar a cabo el plan según lo previsto.
poner|Vuelve a poner el libro en su sitio.
sacar|No había forma de sacar el corcho.
entrar|Vi entrar a un desconocido en esa casa.
salir|Oí su ruido al salir de la habitación.
llegar|Thomas salió apresurado para llegar a tiempo al tren.
volver|Mi padre acaba de volver a casa.
caminar|Ella está acostumbrada a caminar largas distancias.
correr|No se debe correr dentro de la escuela.
viajar|Le gusta viajar. A mí me gusta también.
conducir|Es peligroso telefonear y conducir a la vez.
esperar|Vamos a esperar aquí hasta que él vuelva.
buscar|Vaya a buscar un médico inmediatamente, por favor.
encontrar|Intenté encontrar el número de teléfono de ella.
necesitar|Yo creo que un día lo vas a necesitar.
querer|Sin querer, le dijo exactamente lo que quería saber.
poder|Tengo ganas de que llegue el día de poder verte.
saber|Hazme saber si hay algo que yo pueda hacer.
conocer|Los conductores deben conocer las normas de circulación.
gustar|A ella le comenzó a gustar esa casa.
preferir|Va a preferir agua al vino.
dormir|Anoche hacía mucho calor y no pude dormir bien.
despertar|El sonido del timbre me hizo despertar.
levantarse|Levantarse temprano por las mañanas es saludable.
ducharse|María no le gusta ducharse en el club.
vestirse|Ella ayudó a su hija a vestirse.
lavar|A la niña no le gustaba lavar los platos.
limpiar|El profesor nos hizo limpiar la habitación.
ayudar|No te puedo ayudar porque estoy ocupado.
llamar|Estoy pensando en llamar a mis amigos.
usar|"¿Puedo usar tu diccionario?" "Sí, aquí lo tienes".
empezar|Parece que va a empezar a llover.
terminar|Esperábamos terminar el trabajo antes de las fiestas.
jugar|"Tengo ganas de jugar a las cartas." "Yo también."
cantar|Me apetece cantar bajo la lluvia.
bailar|Tengo ganas de bailar en medio del campo.
pensar|No entiendo en absoluto su forma de pensar.
entender|De algún modo conseguí hacerme entender en inglés.
recordar|Todavía no consigo recordar la dirección de ella.
olvidar|Es un espectáculo que no va a olvidar.
amar|Amar a alguien no es nunca un desperdicio.
llorar|Ella se volvió y comenzó a llorar.
reír|Me gusta la forma de reír de ella.
sonreír|Hace mucho tiempo que no te veo sonreír.
doler|Si te empieza a doler, toma un analgésico.
toser|Yo paré de toser luego de dos días.
nadar|No pudieron nadar porque hizo mal tiempo.
dibujar|He aprendido a dibujar siguiendo sus lecciones.
subir|Tenemos suficiente tiempo para subir al tren.
bajar|Haga el favor de avisarme cuando debo bajar.
pasear|Teníamos la costumbre de pasear antes del desayuno.
visitar|El próximo domingo iremos a visitar a nuestra tía.
invitar|Vamos a invitar a Jane y Ellen.
quedar|Hoy me voy a quedar en casa.
sentarse|No había otra opción excepto sentarse y esperar.
pararse|Tom tiene problemas para pararse en una pierna.
seguir|La situación de ellos es de seguir órdenes.
probar|¿Se puede probar la existencia de los basureros?
pedir|Vamos a pedir que nos hagan una foto.
felicitar|No quería irme sin antes felicitar efusivamente a nuestro anfitrión por los excelentes resultados de su empresa.
yo|Esto es lo que yo habría dicho.
tú|¡No, no lo soy! ¡Lo eres tú!
usted|Si usted no dispone de este programa puede descargarlo ahora.
él|A veces él puede ser un chico raro.
ella|"A ella le gusta la música." "A mí también."
nosotros|Es necesario que podamos comunicarnos entre nosotros.
vosotros|Tengo tres veces más dinero que vosotros.
ellos|Ellos incendiaron la casa del vecino en venganza.
ellas|Ellas cuidaban de varios tipos de mascotas.
me|La educación en este mundo me decepciona.
te|La policía te hará encontrar las balas.
se|Aunque él se disculpó, aún estoy enojada.
nos|La respuesta nos lleva a un círculo vicioso.
lo|Eso fue probablemente lo que influenció su decisión.
la|La mayoría de la gente cree que estoy loco.
los|Siempre me gustaron más los personajes misteriosos.
las|Si buscas las letras, realmente no significan mucho.
mi|¡¿Acaso te quieres burlar de mí?!
tu|Tú simplemente huyes de los problemas de la vida.
su|Me gustaría darle un regalo por su cumpleaños.
nuestro|Este es un presente como muestra de nuestro agradecimiento.
este|Este día sólo fue una pérdida de tiempo y de dinero.
ese|Ese anciano cruzó la carretera con gran precaución.
aquel|Aquel profesor tiene habilidad para tratar a los alumnos.
algo|Mi ordenador tiene que ser útil para algo.
nada|Eso no va a cambiar nada.
alguien|Es una pena cuando alguien muere.
nadie|No tengo a nadie que viaje conmigo.
todo|Uno no puede esperarse todo de los colegios.
otro|Les dije que me mandaran otro boleto.
mismo|¡Recordad que estamos todos en el mismo barco!
el|Por alguna razón, el micrófono no había funcionado hasta entonces.
un|Cuando crezca, quiero ser un rey.
una|Me tomaría una eternidad explicarte todo.
unos|Eligió unos calcetines a juego con el traje.
unas|Él siempre va detrás de unas faldas.
mucho|Lo siento, no puedo quedarme mucho tiempo.
poco|Terminamos el trabajo un poco antes de las diez.
cada|No hay que preparar un plato diferente para cada persona.
algún|Nunca hubiera pensado que algún día buscaría "viagra" en Wikipedia.
ningún|Una vida sin amor no tiene ningún sentido.
en|Pensemos en lo peor que podría pasar.
de|No soy un pez de verdad, sólo soy un peluche.
a|Supongo que es diferente cuando lo consideras a largo plazo.
con|Naturalmente, con tanta gente a su alrededor se puso un poco nervioso.
sin|No podría haberlo hecho sin ti. Gracias.
por|Todo el mundo debe aprender por sí mismo al final.
para|Para hacer eso, tienes que arriesgarte.
hacia|Parte de Osaka hacia Tokio a las diez.
hasta|No comienza hasta las ocho y treinta.
desde|Esta bicicleta lleva colocada aquí desde principios de mes.
entre|El deseo emerge entre necesidad y demanda.
sobre|Creo que tengo una teoría sobre eso.
delante|Ellos van y vienen delante de la estación.
detrás|Ella es tímida, y siempre se queda por detrás.
cerca|Cuando venga por aquí cerca, pase a visitarnos.
lejos|Quiero un barco que me lleve lejos de aquí.
y|Todo el mundo tiene fortalezas y debilidades.
e|Irlanda e Inglaterra son separados por el mar.
o|Por fin está más o menos explicado.
pero|Yo seré infeliz, pero no me suicidaría.
porque|Eso es porque no quieres estar solo.
si|Si pudiera enviarte un malvavisco, Trang, lo haría.
que|Tengo que irme a dormir.
como|¡No sé cómo demostrarlo, ya que es tan evidente!
cuando|Los llamaré cuando regrese mañana.
donde|No sabía de dónde venía eso.
muy|Mi mamá no habla muy bien inglés.
también|Hay también clubs nocturnos donde se baila flamenco.
tampoco|"Mi padre no bebe alcohol." "El mío tampoco."
aquí|Salvo que aquí no es tan simple.
allí|Allí venden numerosos productos variados y de alimentación.
ahora|Si no lo hago ahora, nunca lo haré.
hoy|Hoy hemos recibido un montón de llamadas.
ayer|Ayer todos se rieron de mí.
mañana|Sea como sea, mañana toma ese tren.
siempre|Uno siempre puede encontrar tiempo.
nunca|Es la cosa más estúpida que he dicho nunca.
bien|¡No hablo francés lo suficientemente bien!
mal|Ojalá no nos salga nada mal esta vez.
así|Así mato dos pájaros de un tiro.
luego|Hagamos por solucionar ese problema luego.
después|Una hora después, su fiebre era aún más alta.
antes|"¿No nos hemos encontrado antes?", preguntó el estudiante.
ya|No puedo decírselo ahora. Ya no es tan simple.
todavía|El bebé todavía no puede usar una cuchara.
solo|Sólo puedo preguntarme si acaso es lo mismo para todos los demás.
claro|Hablando claro, él no me cae bien.
qué|Es una tarea difícil elegir qué está "bien" o "mal", pero has de hacerlo.
quién|"¿Quién es?" "Es tu madre."
dónde|Me encontraste donde nadie estaba buscando.
cuándo|Cuando me desperté estaba triste.
cómo|Ella pregunta cómo es posible eso.
cuánto|¿Cuánto costaría aproximadamente ir en taxi desde aquí?
cuántos|Me preguntó que cuántos años tengo.
cuál|¿Cuál es la ventaja de esta tecnología?
por qué|¿Por qué lamentas algo que no has hecho?
cero|El marcador final fue de dos a cero.
uno|Yamamoto también es uno de mis amigos.
dos|Esa revista se publica dos veces al mes.
tres|Uno, dos, tres, cuatro, cinco, seis, siete, ocho, nueve, diez.
cuatro|En esa carrera sólo compitieron cuatro caballos.
cinco|Había como mínimo cinco pasajeros a bordo del tren.
seis|Ese grupo se compone de seis miembros.
siete|Él sale siempre a las siete de casa.
ocho|Ayer estuve trabajando más de ocho horas.
nueve|Mi padre volvió a casa a las nueve.
diez|Tenía un compromiso previo a las diez.
once|Anoche él se acostó a las once.
doce|Él tomó el tren de las doce.
trece|Y ahora: trece horas sin internet.
catorce|Mi hermano dejó la escuela cuando tenía catorce años.
quince|Tiene que estar listo para el día quince.
dieciséis|En español seis no lleva acento, pero dieciséis sí.
diecisiete|Ella tendrá diecisiete años el año próximo.
dieciocho|Él no tiene más de dieciocho años.
diecinueve|¡El técnico detectó diecinueve virus en mi PC!
veinte|Mi dirección postal es novecientos veinte Broadway.
veintiuno|El esperanto es la lengua del siglo veintiuno.
treinta|Treinta días tienen septiembre, abril, junio y noviembre.
cuarenta|Llevamos más de cuarenta años viviendo en paz.
cincuenta|Son las siete y cincuenta de la mañana.
sesenta|Él ha de tener más de sesenta años.
setenta|Diez, veinte, treinta, cuarenta, cincuenta, sesenta, setenta, ochenta, noventa, cien.
ochenta|Nueve elevado al cuadrado es ochenta y uno.
noventa|El noventa y nueve siempre me hace reír.
cien|A cien años se le llama siglo.
mil|Nací en mil novecientos ochenta y ocho en York.
primero|Para muchas mujeres, el amor es lo primero.
segundo|"Seis centavos por segundo" le recordó Bob.
tercero|Estoy a cargo del curso de tercero.
alumno|Me encontré con un antiguo alumno en Londres.
alumna|A la alumna no le interesa nada.
aula|En el aula hay veinticinco estudiantes.
bocadillo|Tengo carne, queso y tomates en mi bocadillo.
botella|Quiero una botella de jarabe para la tos.
caja|Me di cuenta de que esa caja estaba vacía.
camión|Un enorme camión llegó doblando la esquina.
campo|El campo estaba cubierto por nieve abundante.
canción|Como es tu cumpleaños, vamos a cantarte una canción.
cartera|Creo que se me perdió la cartera.
compañero|Mi compañero de habitación es demasiado hablador.
curso|Ella se inscribió en un curso de español.
cuadro|El cuadro de la pared lo pintó Picasso.
dependiente|Japón es dependiente de otros países para el petróleo.
deporte|El deporte es bueno para la salud.
edificio|El banco tiene una hipoteca sobre su edificio.
ejemplo|Este es un ejemplo del progreso que estamos haciendo.
ejercicio|Haciendo ejercicio moderado se mantiene la buena salud.
entrada|Te compraré una entrada para el concierto.
fiesta|Me alegra que hayas podido venir a la fiesta.
fútbol|El fútbol es mi deporte preferido.
galleta|Hay una galleta debajo de la mesa.
grupo|A los japoneses les gusta viajar en grupo.
guitarra|Él sabe tocar el piano, la flauta, la guitarra, etc.
historia|La historia se ponía más y más interesante.
invierno|El invierno se marcha y llega la primavera.
lección|Su fracaso me enseñó una buena lección.
lengua|Tengo la palabra en la punta de la lengua.
letra|Me tomó tres horas escribir esta letra.
lista|Su nombre no está en la lista.
luz|Me gusta la luz de las velas.
maestro|Saludo a mi maestro en la calle.
marido|Ella presume de que su marido es rico.
miel|Una luna de miel en Canadá cuesta mucho dinero.
minuto|Siéntate en la butaca y tranquilízate un minuto.
mundo|París es la ciudad más bonita del mundo.
naturaleza|Los seres humanos son impotentes ante la naturaleza.
nieto|Kublai Khan es el nieto de Genghis Khan.
norte|Nuestra oficina está en la parte norte del edificio.
nota|Tomé nota de lo que él estaba diciendo.
número|¿Puedes marcarme el número? El teléfono está muy alto.
nube|La nube tenía la forma de un oso.
oeste|Él vive en el distrito oeste de la ciudad.
ola|Una gran ola hizo volcar al ferry.
otoño|A mí me gusta Nara, sobre todo en otoño.
oveja|Él es la oveja negra de la familia.
país|Italia es un país muy bonito.
palabra|La palabra es plata y el silencio oro.
pariente|Es mejor un vecino cerca que un pariente lejos.
paz|Él dedicó su vida a la paz.
piedra|El niño le lanzó una piedra al perro.
policía|El policía agarró al hombre que iba corriendo.
pregunta|Necesito hacerte una pregunta tonta.
premio|Ella cumplió el objetivo de ganar el premio.
primavera|La estación que me gusta es la primavera.
programa|Ese programa de televisión está dirigido a niños.
razón|Ésta es la razón de que él lo hiciera.
regalo|Ella me regaló un libro por Navidad.
regla|Él tiene por regla nunca hablar mal de otros.
revista|Ella leía una revista sentada en una silla.
ruido|Están haciendo demasiado ruido, no puedo concentrarme.
sabor|Los peligros dan sabor a una aventura.
sendero|Se puede ir a la iglesia por este sendero.
sitio|Es mejor no andar alrededor de este sitio.
sobrino|Él no es mi hijo sino mi sobrino.
sorpresa|Eso no es ninguna gran sorpresa, ¿o sí?
sur|Él vive en el distrito sur de la ciudad.
tarea|Escribir una carta no es una tarea sencilla.
televisión|¨¿Viste la televisión la semana pasada?¨ ¨No, no la vi.¨.
tierra|La Tierra gira alrededor del Sol.
toro|Bramaba el toro en la plaza, chorreando sangre.
verano|El sol de verano pegaba en nuestra frente.
vida|La vida es dura, pero yo soy más duro.
vino|Él vino a casa con el pretexto de verme.
visita|Nuestra visita ha sido muy agradable.
voz|También me gusta la voz de ese cantante.
zona|Conoce la zona como la palma de su mano.
andar|Ella estaba tan cansada que no podía andar.
apagar|Más te vale apagar la luz antes de dormir.
arreglar|Llevaré a arreglar estos zapatos antes de mañana.
barrer|Unos por otros y la casa por barrer.
cambiar|Diga lo que diga él, no voy a cambiar de parecer.
cenar|Mi jefe me invitó a cenar.
comenzar|Él consiguió el dinero suficiente para comenzar el negocio.
compartir|No quiero compartir la habitación del hotel con un desconocido.
contar|A mi padre le gusta contar cosas graciosas.
cortar|Necesito unas tijeras para cortar este papel.
cuidar|Esto me gusta menos que cuidar niños.
desayunar|Para desayunar me gusta el café con tostadas.
encender|La lucecita del ratón no se quiere encender.
enseñar|Te voy a enseñar a jugar al ajedrez.
explicar|Favor de explicar por qué no puede usted venir.
fumar|Sean tan amables de abstenerse de fumar aquí.
ganar|Él no piensa más que en ganar dinero.
gastar|Él tiene más dinero del que puede gastar.
guardar|Él dijo que teníamos que guardar el secreto.
llenar|No puedo llenar mi jarro con agua. Está agrietado.
llover|Fue ponerme a trabajar y empezó a llover.
parar|Él levantó la mano intentando parar un taxi.
perder|Ganar o perder no es la cuestión.
prestar|Deberías prestar más atención a lo que dice.
quitar|La mancha de café era difícil de quitar.
regresar|Si estás ocupado ahora, puedo regresar después.
romper|Romper una promesa es de irresponsables.
sentir|¡Para ya! ¡La estás haciendo sentir incómoda!
tocar|Ella no sabe tocar el piano.
alegre|Me alegré mucho de que ella me visitara repentinamente.
amable|Ella no sólo es guapa, sino también amable.
antiguo|Mi abuelo tiene un televisor antiguo que me quiere regalar.
atento|La película empezará dentro de instantes. ¡Quedate atento!
cercano|Por ahora él se hospeda en un hotel cercano.
cómodo|Cuando estoy con mi padre no me siento cómodo.
correcto|Lo que él dice no es correcto.
débil|El débil paciente sufre de cáncer de estómago.
divertido|Esquiar sobre nieve fresca es algo muy divertido.
dulce|No puedo beber un café tan dulce.
duro|Él trabajó muy duro para ahorrar más dinero.
encantado|—Este castillo está encantado —dijo estremeciéndose.
enorme|Hay una mosca enorme parada en el techo.
equivocado|Parece ser que subieron a un tren equivocado.
estrecho|De repente la estrechó entre sus brazos.
estupendo|Es estupendo hacer la obra de teatro con ella.
fino|El hielo es demasiado fino para soportar tu peso.
frágil|El vidrio de esta ventana es muy frágil.
fuerte|El aire acondicionado en la biblioteca está demasiado fuerte.
guapo|Ojalá fuera tan guapo como él.
igual|Tom no es igual de perseverante que Bill.
inteligente|Más que inteligente, él es listo.
listo|El trabajo debe estar listo mañana.
lleno|El estadio de béisbol estaba lleno de espectadores entusiasmados.
mejor|Creo que lo mejor es no ser maleducado.
menor|Su voluntad se traspasó a su hermano menor.
moderno|Para mí el arte moderno no tiene apenas significado.
necesario|Pero no es necesario quedarse hasta el final.
oscuro|El cielo se puso cada vez más oscuro.
perfecto|No te enamoras de alguien porque es perfecto.
pobre|No creo que ser pobre sea algo para avergonzarse.
peligroso|Creo que escalar esa montaña solo es peligroso.
peor|Esta es la peor película que he visto.
pesado|El oro es mucho más pesado que el agua.
plano|Mira el plano: está al lado de la biblioteca.
precioso|Me dio un reloj precioso, pero lo perdí.
rico|Él casó a su hija con un hombre rico.
rubio|Él tiene los ojos azules y el pelo rubio.
sano|Mi abuelo está muy sano.
seco|La balsa se secó en tiempo de calor.
serio|Tomo en serio mi salud.
simpático|Nunca he encontrado a un hombre tan simpático.
suave|Aunque la red parezca suave y delicada, es resistente.
tarde|Los domingos por la tarde suelo salir de compras.
temprano|Pienso esforzarme para levantarme temprano todas las mañanas.
tranquilo|Estaba tranquilo hasta que vi la jeringuilla.
último|Él es el último al que quisiera ver.
único|No soy el único que tiene esta opinión.
útil|La lectura es útil para incrementar el vocabulario.
verdadero|Todo lo que es inventado es verdadero.
abajo|Ellos viven en la planta de abajo.
afuera|Me encontré con un viejo amigo afuera de la estación.
ahora mismo|Ella está almorzando ahora mismo.
anoche|¿Por qué no fuiste a la fiesta anoche?
antes de|Antes de que te des cuenta, saldrás en los periódicos.
arriba|Él estaba desnudo de cintura hacia arriba.
aún|No, aún no lo he escrito.
bastante|Tu conducta deja bastante que desear.
casi|Él tiene mucho dinero, pero casi ningún amigo.
demasiado|La cuerda se rompió al tensarse demasiado.
despacio|Hable más despacio, ¡por favor!
después de|La calle estaba desierta después de las diez.
enfrente|Enfrente hay un edificio de seis plantas.
entonces|Si ves un error, entonces corrígelo, por favor.
esta noche|Seguramente él me llamará por teléfono esta noche.
esta tarde|He quedado en ver a Mary esta tarde.
esta mañana|Esta mañana vino un tal Sr. Brown.
hoy en día|Hoy en día nadie cree en fantasmas.
juntos|Esta es mi amiga Rachel, fuimos al instituto juntos.
lejos de|Tu comportamiento está lejos de mis expectativas.
mañana por la mañana|Llama a la compañía mañana por la mañana.
otra vez|Antes de entregar las respuestas, releedlas otra vez.
poco a poco|La noticia fue divulgándose poco a poco.
pronto|Las clases empiezan pronto de nuevo.
quien|No es pobre quien tiene muy poco, sino quien ansía demasiado.
tiempo|¡Nunca tienes tiempo para las cosas importantes!
semana|Te sorprendería lo que puedes aprender en una semana.
mes|He vivido más de un mes en Nagoya.
año|Enero es el primer mes del año.
hora|Tengo tanto trabajo que me quedo una hora más.
día|Algún día correré como el viento.
noche|Esta noche nos vamos a la iglesia.
vaca|¡Eres más pesado que una vaca en brazos!
pez|El gato está mirando el pez.
mariposa|Esta oruga se convertirá en una hermosa mariposa.
estrella|Los planetas giran alrededor de una estrella.
luna|Se veía la luna sobre el tejado.
bosque|Los árboles no le dejan ver el bosque.
hierba|Te gusta estar tumbado sobre la hierba.
carpeta|La prueba de todos aquellos crímenes está en esta carpeta.
bolsa|Hay un poco de dinero en la bolsa.
paraguas|Toma este paraguas plegable contigo. Podría serte útil.
gafas|Él quiere gafas rojas.
traje|Yo llevo traje, pero no llevo corbata.
corbata|No creo que esta camisa combine con una corbata roja.
guante|Le presté a Tom mi guante de béisbol.
bufanda|Si no derramas nada puedes ponerte mi bufanda.
pijama|Tom no usa pijama. Él duerme desnudo.
cinturón|Me gusta el de cinturón blanco.
anillo|Su novio le dio un anillo muy grande.
juguete|El juguete está hecho de madera.
pelota|La pelota dio en los ojos de ella.
hola|Hola, me llamo Ken Saitou.
adiós|Ella se fue sin ni siquiera decirnos adiós.
buenos días|Buenos días, quisiera reservar una habitación.
buenas tardes|Buenas tardes. Discúlpame, estoy buscando a Loretta.
buenas noches|Buenas noches, que duermas bien.
gracias|"Gracias por ayudarme." "No hay de qué."
de nada|Discutir sobre ese tema no sirve de nada.
por favor|"Pásame la sal, por favor." "Aquí tienes."
perdón|Perdón por llegar tarde: me quedé dormido.
sí|No sé si tengo tiempo.
no|Esto no acabará nunca.
vale|Vigila la cámara, ¿vale? Que voy a hacer una llamada.
muy bien|Él sabe jugar muy bien al tenis.
mucho gusto|Con mucho gusto iría a Japón.
hasta luego|¡Hasta luego, y gracias por todo el pescado!
hasta mañana|No postergue hasta mañana lo que puede hacer hoy.
bienvenido|Todo el que quiera venir a vernos es bienvenido.
señor|Deberías mantenerte en contacto con el señor Smith.
señora|No, no entiendo a la señora Kunze.
señorita|La señorita se veía triste, y cansada.
amigo|Fui al aeropuerto a despedir a un amigo.
amiga|Ella, más que una amiga, es una conocida.
chico|Esta es la ventana que rompió ese chico.
chica|Eso es porque eres una chica.
hombre|Al salir de la estación vi a un hombre.
mujer|Rosa Montero es una mujer extraordinaria.
persona|¡Deja de mirarme como una persona "normal"!
gente|La mayoría de la gente escribe sobre su vida cotidiana.
familia|Él no quería separarse de su familia.
padre|He visitado la tumba de mi padre.
madre|El otro día su madre falleció en el hospital.
papá|Cuando yo era niño creía en Papá Noel.
mamá|"¡Pero mamá!" dijo la esposa derramando lágrimas de tristeza.
hijo|Pongámosle ese trabajo a mi hijo.
hija|Su hija se ha hecho una bella mujer.
hermano|Bill llevó a su hermano menor al zoo.
hermana|El visitante dejó un mensaje con su hermana.
abuelo|A nuestro hijo lo llamamos Tom por su abuelo.
abuela|Estoy visitando a mi abuela en el hospital.
tío|Mi tío me compró un reloj, que es muy exacto.
tía|Él se quedó en la casa de su tía.
primo|John no es mi hermano, sino mi primo.
prima|La madera es la materia prima del papel.
esposo|El esposo y la esposa están visitando Pekín.
esposa|Su esposa no se veía por ninguna parte.
niño|Esta es la casa donde yo vivía de niño.
niña|La niña usaba listones rojos en su pelo.
bebé|El bebé se quedó dormido en la cuna.
nombre|Contestad cuando se os llame por vuestro nombre.
apellido|En China, ponemos primero el apellido y después el nombre.
edad|Ella tiene una sorprendente vitalidad para su edad.
cumpleaños|Vayamos a hacer las compras para el cumpleaños de ella.
novio|No, no es mi nuevo novio.
novia|Él es el padre de la novia.
vecino|Deberías llevarte bien con el vecino.
agua|Esas plantas se marchitaron porque no tenían agua.
café|El presidente y su secretaria hablaron tomando café.
té|No te preguntaré más por hoy.
leche|La leche se procesa para hacer mantequilla o queso.
pan|¿Vas a poner tanta cantidad en el pan?
arroz|En Japón la demanda de arroz es grande.
huevo|Él tiene un huevo y lo está comiendo.
queso|El queso se corta con facilidad con un cuchillo.
carne|Congela ese pescado y esa carne, por favor.
pollo|El segundo plato lleva garbanzos, pollo, carne, chorizo y patatas.
pescado|Me gusta más la carne que el pescado.
fruta|¿Cuál fruta es la que más te gusta?
manzana|Hay una manzana sobre el pupitre.
plátano|Él se resbaló en una cáscara de plátano.
fresa|Pruebe un poco de esta mermelada de fresa.
uva|La uva es el fruto de la vid.
verdura|El tomate es una verdura, no una fruta.
tomate|Tómate esta medicina si no te sientes bien.
cebolla|No me gusta el sabor de la cebolla.
patata|Los holandeses trajeron la patata desde Yakarta.
ensalada|¿Se puede cambiar esto por una ensalada?
sopa|Cuando tomes sopa, no hagas ningún ruido.
comida|Tras la comida, pedí que me dieran la cuenta.
desayuno|Mi abuelito toma el desayuno normalmente a las seis.
almuerzo|Cuando él me telefoneó, yo estaba en mitad del almuerzo.
cena|La cena que tomaron los dos estaba muy rica.
restaurante|Caminé por la ciudad buscando un buen restaurante.
cafetería|Si gira a la izquierda encontrará una cafetería.
bar|El tabernero expulsó a los borrachos del bar.
mesa|Él nos construyó una mesa y dos bancos.
silla|Quien fue a Sevilla perdió su silla.
plato|El plato combinado número dos contiene carne.
vaso|Hay un poco de agua en el vaso.
taza|Me gustaría tomar una taza de café.
tenedor|Necesito una cuchara, un tenedor y un cuchillo. Gracias.
cuchara|Camarero, por favor. Necesito una cuchara para la sopa.
cuchillo|Se cortó el dedo con el cuchillo.
servilleta|Pat voló su servilleta de la mesa estornudando.
cuenta|Yo no tengo una cuenta en estos foros.
carta|No olvides pegar el sello a la carta.
camarero|Camarero, traígame un poco de agua por favor.
cocina|Papá está en la cocina porque está cocinando.
sal|Esta sopa tiene demasiada sal.
azúcar|Tomo dos cucharaditas de azúcar con mi café.
aceite|El aceite no se mezcla con el agua.
panadería|Ella está comprando una tarta en la panadería.
mercado|El mercado está al lado de la farmacia.
menú|Quiero comprar el menú del día.
postre|Suelo tomar postre después de cenar.
helado|A los niños en general les gusta el helado.
pastel|"¿Le gusta el pastel?" "Sí, me gusta."
hambre|Él dijo que tenía hambre.
sed|Bebo agua porque tengo sed.
casa|John se quedó en casa como le dijeron.
piso|La biblioteca está en el segundo piso.
habitación|Soy Paul, tu compañero de habitación.
dormitorio|Se oyó un sonido en el dormitorio.
salón|Ellos estaban sentados en el sofá de nuestro salón.
baño|Que sea una habitación individual con baño, por favor.
puerta|Tiene la costumbre de dejar la puerta abierta.
ventana|Mi padre me pidió que abriera la ventana.
pared|Mirad con atención el mapa de la pared.
suelo|Ella perdió el conocimiento y cayó al suelo.
techo|El viento voló el techo de nuestra casa.
cama|Creo que me voy a ir a la cama.
sofá|Él está tumbado en el sofá.
armario|Un monstruo de tres manos salió del armario.
estantería|Él devolvió el libro a la estantería.
lámpara|Rápido, apaga la lámpara, quiero esconderme en la oscuridad.
espejo|Él cogió un espejo y se miró la lengua.
reloj|Él perdió el reloj que había comprado el día anterior.
llave|Fue un descuido dejarte la llave del coche puesta.
nevera|Ese le vende una nevera a un esquimal.
lavadora|La lavadora es un invento maravilloso.
planta|El restaurante está en la planta baja.
jardín|Él encontró una pelota en el jardín.
balcón|Completamente seguro, el fantasma apareció en el balcón.
escalera|Ten cuidado con donde pisas cuando bajes la escalera.
llamada|Quiero hacer una llamada, pero no ando con cambio.
teléfono|"El teléfono está sonando." "Yo lo cogeré."
libro|Es un libro acerca de las estrellas.
cuaderno|Confundí el cuaderno con el libro de texto.
bolígrafo|Ella cogió el bolígrafo y escribió la dirección.
lápiz|Este es el mismo lápiz que perdí el otro día.
papel|El papel se fabrica de la madera.
foto|Esta es una foto de mi pintura.
música|A él le gusta mucho la música.
película|Rodaron la película en un verdadero desierto.
juego|Les expliqué las reglas del juego.
ropa|Me gusta aquella ropa más que esta.
camisa|Él tenía una mancha de salsa en la camisa.
camiseta|Él lava su camiseta.
pantalón|El helado que chorreaba le ensució el pantalón.
falda|La que compró esta falda ayer fue Mary.
vestido|He tejido este vestido con hilo de seda.
zapato|Este churrasco es duro como suela de zapato.
calcetín|No quiero descalzarme, tengo un agujero en el calcetín.
abrigo|Él lleva puesto un abrigo azul.
chaqueta|Quítate la chaqueta porque hace mucho calor.
sombrero|Ella tardó mucho tiempo en escoger un sombrero.
bolso|Este es el bolso de Jane.
dinero|No tengo suficiente dinero para mi viaje.
precio|Esos dos libros tienen el mismo precio.
tienda|Mi padre tiene una pequeña tienda en Fukuoka.
supermercado|En mi barrio hay un gran supermercado.
compra|Por favor, compra algunas manzanas.
tarjeta|Él le envió una tarjeta a Mary.
efectivo|Cuando viajo nunca uso efectivo, sino cheques de viaje.
ciudad|Florencia es la ciudad más bonita de Italia.
pueblo|Sorprendentemente, no había ninguna persona en el pueblo.
calle|Una mujer me preguntó por una calle.
plaza|Claro. Es al lado del Centro Comercial Plaza.
parque|Esperamos mucho tiempo en el parque.
museo|Merece la pena ir al nuevo museo.
teatro|Mostré mi billete al portero y entré al teatro.
cine|Este es el cine donde vemos películas extranjeras.
hotel|Él se quedó en ese hotel mucho tiempo.
estación|Al llegar a la estación, telefoneé a mi amigo.
aeropuerto|Ese aeropuerto está en la Bahía de Osaka.
autobús|En este autobús se puede ir al aeropuerto.
tren|Éste es el tren con destino a Nueva York.
coche|Mejor te llevo hasta tu casa en coche.
metro|Un metro no equivale a una yarda en absoluto.
bicicleta|Ella aprendió a montar en bicicleta el año pasado.
avión|El avión despegó y enseguida se perdió de vista.
barco|Él divisó un barco en la distancia.
taxi|Como iba con prisa, tuve que tomar un taxi.
camino|Por este camino siempre pasan muchos coches.
dirección|Él tomó el expreso con dirección a Tokio.
centro|La conversación de ellos se centró en el viaje.
izquierda|El ordenador está a la izquierda de ella.
derecha|Giré el volante del coche hacia la derecha.
recto|Sigue todo recto hasta el final de la calle.
mapa|Encontré la situación de la ciudad en el mapa.
viaje|He utilizado mapas durante mi viaje.
billete|Para viajar en autobús se necesita billete.
maleta|Mike se las apañó para transportar la maleta solo.
playa|Y ésta es la playa.
montaña|Hemos alcanzado la cima de la montaña.
río|El río fluye lentamente hacia el mar.
mar|Esta es la entrada al mar.
puente|Para sostener este puente se necesitan columnas pesadas.
iglesia|Ellos van a la iglesia todos los domingos.
hospital|Ella continuamente entra y sale del hospital.
farmacia|Ella vende medicamentos en la farmacia.
banco|Por favor deposite su dinero en el banco.
escuela|La escuela estaba de vacaciones por Navidad.
universidad|Mi hermana mayor va a la universidad.
trabajo|Él trabajó con más entusiasmo que nunca.
oficina|Él vive a tres puertas de la oficina de correos.
clase|Me herí durante la clase de educación física.
examen|Él estudió muy duro, pero suspendió el examen.
deberes|Mi padre suele ayudarme con los deberes.
profesor|Me arrepiento de haberle dicho eso al profesor.
estudiante|A él lo confunden con un estudiante a menudo.
médico|El médico me dijo que dejara el tabaco.
enfermera|Necesito una enfermera ahora mismo.
cielo|Montones de estrellas brillan en el cielo.
sol|Las nubes se abrieron y se asomó el sol.
lluvia|Los ríos se inundaron con la lluvia torrencial.
nieve|El monte Fuji se cubre de nieve en invierno.
viento|El sombrero voló con el viento.
lunes|Creo que volveré el lunes de la semana próxima.
martes|Las clases empiezan el martes que viene.
miércoles|No tenemos clase los miércoles por la tarde.
jueves|Los jueves por la noche es gratis la cerveza.
viernes|Seguramente fue el viernes de la semana pasada.
sábado|El sábado viene antes que el domingo.
domingo|Debes estar de vuelta el domingo a más tardar.
enero|El primer mes del año es enero.
febrero|El carnaval de Rio tiene lugar en febrero.
marzo|Él terminó la escuela en marzo.
abril|El año pasado fue abril el mes más caluroso.
mayo|Seguramente él volverá a Japón a mediados de mayo.
junio|No he oído de él desde junio pasado.
julio|Julio César, el gran héroe romano, fue asesinado.
agosto|Iré a Japón con mi novia en agosto.
septiembre|En Escocia puede hacer bastante calor en septiembre.
octubre|El curso de alemán empieza el cinco de octubre.
noviembre|Mi cumpleaños es el diez de noviembre.
diciembre|Janucá es una fiesta judía celebrada en diciembre.
encima|Mira el libro de encima de la mesa.
acabar|Tengo que acabar los deberes antes de cenar.
acompañar|Te voy a acompañar a la estación.
aconsejar|No seas tan testaruda y déjate aconsejar.
acordar|No me puedo acordar de su nombre.
acostarse|Ella apagó la luz antes de acostarse.
acostumbrarse|Lleva mucho tiempo acostumbrarse a la vida en pareja.
adelgazar|Es una lástima que yo no tenga que adelgazar.
admirar|Un niño pequeño necesita a alguien a quien poder admirar.
adoptar|Vamos a adoptar su método en nuestra escuela.
afectar|Esto no puede dejar de afectar a la calidad.
afeitarse|Tom no necesita afeitarse porque no tiene barba.
agarrar|Debes agarrar el toro por los cuernos.
agradecer|Nunca te lo podré agradecer lo suficiente.
aguantar|No puedo aguantar el ruido de la calle.
ahorrar|Ella está tratando de ahorrar todo lo posible.
alegrarse|Roy parece alegrarse cuando le llama su novia.
alejarse|Deberían alejarse de aquel tipo.
aliviar|Este medicamento ayuda a aliviar el dolor muscular.
almorzar|Me lavo las manos antes de almorzar.
alojarse|Pueden alojarse hasta diez personas.
alquilar|Él decidió alquilar su propiedad a esa empresa.
amanecer|Podríamos ver el amanecer desde la ventana.
amenazar|Para de amenazar a objetos inanimados, no pueden oírte.
añadir|No hay nada más que añadir al respecto.
anunciar|Ellos decidieron no anunciar públicamente que querían casarse.
aparecer|Los actores están acostumbrados a aparecer en público.
apartar|Tom no pudo apartar la mirada de Mary.
apoyar|Deja de apoyar los codos sobre la mesa.
apreciar|Para apreciar su belleza, sólo tienes que mirarla.
aprender de memoria|El presidente se tiene que aprender de memoria el discurso.
apresurarse|Haga el favor de apresurarse; ya llegamos tarde.
apretar|Tom no tuvo el valor de apretar el gatillo.
aprobar|Ella está segura de aprobar el examen.
aprovechar|Deberías aprovechar la oportunidad de ir al extranjero.
arrepentirse|No sirve de nada arrepentirse ahora.
arriesgar|Tienes que arriesgar mucho para ganar mucho.
asistir|Lamentándolo mucho no podré asistir a su fiesta.
asustar|Cuando vea los resultados le va a asustar.
atender|Peter no tiene que atender a la reunión.
atravesar|¿Estás loco? ¡No puedo atravesar el río nadando!
atreverse|¡Atreverse a responder así a sus padres, qué vergüenza!
aumentar|Están diciendo que los precios van a aumentar nuevamente.
avanzar|El que no tiene objetivo siempre puede avanzar.
averiguar|Me gustaría averiguar cómo desactivar comentarios en mi blog.
avisar|Mi hijo me sorprendió ordenando su habitación sin avisar.
bastar|Deberían bastar tres sillas más.
besar|¿Podrías por favor besar un poco más despacio?
brillar|Las nubes se disiparon y dejaron brillar el sol.
brindar|En referencia a tu solicitud, yo quiero brindar mi apoyo.
caber|¿Pero en qué mente puede caber una mostruosidad así?
caer|Va a caer un chaparrón.
calcular|Yo no puedo calcular tan rápido como él.
calentar|Calentar el agua no cambia su composición química.
callar|Más vale callar que mal hablar.
cansarse|Ya sabes que hasta ella empieza a cansarse de tus rarezas.
carecer|Carecer de libros propios es el colmo de la miseria.
cargar|¡Tienes los hombros destrozados! No debes cargar peso.
casarse|Me sorprendí cuando dijeron que iban a casarse.
castigar|Si no te comportas te voy a tener que castigar.
causar|La velocidad suele causar accidentes de coche.
celebrar|Ellos tienen previsto celebrar una fiesta esta noche.
cepillarse|Come antes de cepillarse los dientes.
charlar|Él no tiene amigos con los que charlar.
chocar|Tengo miedo de chocar con un camión como ese.
clasificar|Clasificar los libros ayuda a encontrarlos fácilmente.
cobrar|Mi plan telefónico no acepta llamadas a cobrar.
coincidir|Es fácil para nosotros coincidir en su opinión.
colaborar|Tom fue acusado de colaborar con el enemigo.
colgar|Justo al colgar el teléfono, volvió a sonar.
colocar|Vamos a colocar los bajos a la izquierda.
comentar|No dudes en comentar, tu opinión es muy importante.
comenzar a|En cualquier instante puede comenzar a llover.
cometer|Tienes que evitar cometer esa clase de errores.
comparar|Se puede comparar un libro con un amigo.
competir|Solíamos competir frenéticamente cuando estábamos en la universidad.
complicar|Deja ya de complicar el asunto, por favor.
componer|Nunca ha tenido el talento de componer melodías.
comportarse|No lo puedo perdonar por comportarse de esa manera.
comprender|No puedo comprender por qué él dijo eso.
comprobar|No se pudo comprobar la inocencia del acusado.
comunicar|Ted finalmente logró comunicar sus pensamientos en japonés.
concluir|Necesitamos concluir esto e irnos a casa.
condenar|Es importante condenar al racismo, pero no basta.
confesar|La obligaron a confesar por la fuerza.
confiar|No me atrevo a confiar en su historia.
confirmar|No puedo ni confirmar ni negar los rumores.
confundir|No debes confundir un veneno con un regalo.
congelar|Creo que me voy a congelar esta noche.
conseguir|Diez equipos compitieron por conseguir el premio.
consentir|No te voy a consentir un desplante más.
conservar|Si quieres conservar carne por harto tiempo, congélala.
considerar|Empezaremos al considerar el concepto de "cuota".
consistir|El hombre consiste en alma y cuerpo.
construir|Él explicó el proceso de construir un bote.
consultar|Usted debería consultar a un médico.
consumir|Él fue apartado del equipo por consumir drogas.
contagiar|No me vas a contagiar una enfermedad que no existe.
contar con|En una urgencia puedes contar con tus ahorros.
contener|Apenas pudo contener la risa cuando vio el vestido.
continuar|Estoy tan cansado que no puedo continuar.
contribuir|Y todo el mundo tiene la capacidad de contribuir.
controlar|Le fue muy difícil controlar sus emociones.
convencer|Es difícil convencer a Jack.
convertirse|Su sueño era convertirse en una estrella de rock.
convivir|No soy la persona más fácil para convivir.
copiar|Debes estar avergonzado de copiar en los exámenes.
corregir|A veces corregir es más difícil que escribir.
crear|Es por eso puedo crear música.
crecer|Al crecer se convirtió en una bella mujer.
creer|No debes creer lo que él te dice.
cruzar|Ella no pudo cruzar la carretera por miedo.
cubrir|Dice una nueva mentira para cubrir las anteriores.
cuidarse|La miseria le enseñó a cuidarse solo.
cumplir|Debemos cumplir el contrato hasta final de año.
curar|Mucha gente cree que la acupuntura puede curar las enfermedades.
dañar|El frío no puede dañar a estos animales.
dar a conocer|Tom se prometió a sí mismo dar a conocer la verdad sobre lo que estaba ocurriendo en prisión.
dar con|Era nuestro destino nunca más dar con ella.
dar igual|Da igual si te gusta o no.
dar las gracias|¡Podrías dar las gracias al menos!
dar miedo|SIempre es más sencillo dar miedo que dar esperanza.
dar permiso|Le dieron permiso para usar la biblioteca.
dar un paseo|Todas las mañanas se va a dar un paseo.
darse cuenta|Pocos pueden darse cuenta de sus defectos.
deber|Él sacrificó su salud para cumplir con su deber.
decidir|Depende de ti decidir si vamos allí o no.
decidirse|Él consideró cuidadosamente sus opciones antes de decidirse.
dedicar|Planeo dedicar unas horas cada día a estudiar inglés.
dejar de|Debes dejar de actuar de forma tan tonta.
demostrar|Lo que se quería demostrar.
denunciar|No te voy a denunciar.
depender|Ella tuvo que depender en su fuerza interior.
derretir|No puedo derretir este hielo. No hay fuego.
desaparecer|Antes de dormirse, el niño vio las sombras desaparecer.
desarrollar|El gobierno trata de desarrollar nuevas industrias.
describir|Las palabras no pueden describir la belleza.
descubrir|Fueron incapaces de descubrir el menor secreto.
desear|La verdadera felicidad consiste en desear pocas cosas.
deshacer|Lo que está hecho no se puede deshacer.
despedirse|Ella salió sin siquiera despedirse de sus amigos.
despertarse|Es difícil despertarse sin una taza de café fuerte.
destruir|Yo los vi destruir el edificio viejo.
detener|Nadie puede detener mi vuelta a la locura.
devolver|Tengo que devolver el libro antes del sábado.
dirigir|Dirigir es lo que todos los actores dicen que quieren hacer.
disfrutar|Le encantaba reír y disfrutar de la vida.
disminuir|Ninguna palabra puede disminuir su profunda tristeza.
disponer|Éste es el dinero del que puedes disponer.
distinguir|Él no sabe distinguir el bien del mal.
distribuir|Cómo distribuir la riqueza es un gran problema.
divertirse|Él cortó el árbol para divertirse.
dividir|Esa crisis amenazaba con dividir a la nación.
doblar|Tom le preguntó a Mary hacia donde doblar.
echar|No olvides echar esta carta, por favor.
echar de menos|Tom va a echar de menos hacer eso.
elegir|Debemos elegir una persona apropiada para cada puesto.
eliminar|Tengo que eliminar muchos archivos de mi computadora.
enamorarse|Enamorarse es una cosa, casarse es otra.
encantar|A mis gatos les va a encantar esto.
encargar|No me quiero volver a encargar de esto.
encerrar|El fiscal no consiguió encerrar al asesino.
encontrarse|Acordaron encontrarse de nuevo la mañana siguiente.
enfadarse|Tom no pudo evitar enfadarse con Mary.
enfrentarse|Él estaba preparado para enfrentarse a su destino.
engañar|No te dejes engañar por sus lágrimas engañosas.
enterarse|Se quedaron atónitos al enterarse de su dimisión.
entregar|Tienes que entregar los reportes el lunes.
entrenar|Tú necesitas entrenar la paciencia.
enviar|Quiero enviar una carta por avión a Polonia.
equivocarse|No quiere hablar por miedo a equivocarse.
escaparse|Le dieron la oportunidad de escaparse.
escoger|¿Puedo escoger el escritorio cerca de la ventana?
esconder|Tom no tiene nada que esconder.
esperar a|Solo te queda esperar a que ella regrese.
evitar|Algunas veces no puedo evitar mostrar mis sentimientos.
exigir|Debe exigir sus derechos ante un posible despido.
existir|Ninguna nación puede existir completamente aislada de otras.
experimentar|No tenga miedo de experimentar cosas nuevas.
exponer|A veces debemos exponer nuestros cuerpos al sol.
expresar|A veces le dificulta expresar claramente sus opiniones.
extender|Ella quiere extender la zona de no fumadores.
fabricar|La revolución industrial permitió fabricar piezas como rosquillas.
faltar|El perezoso suele faltar a sus obligaciones.
fascinar|Ojos a ojos, nos dejamos fascinar.
fijarse|Él estaba demasiado ocupado como para fijarse en ello.
fingir|No voy a fingir que le quiero.
firmar|Fue obligado a firmar el contrato.
florecer|Muchas flores empiezan a florecer en primavera.
formar|Estoy orgulloso de formar parte de este proyecto.
frecuentar|No está bien frecuentar circos que se aprovechan de animales indefensos.
freír|No me gusta freír huevos. Ellos salpican mucho.
funcionar|Sin él nuestra compañía dejaría de funcionar.
fundar|No puedes fundar una compañía sin gente.
girar|Él hacía girar muy rápidamente ambas baquetas en sus manos.
gritar|En el espacio nadie puede oírte gritar.
guardar cama|¿Tengo que guardar cama?
guiar|Un ciego no puede guiar a otro ciego.
hacer caso|Él vino sin hacer caso de mis instrucciones.
hacer daño|No le va a hacer daño.
hacer ejercicio|El instructor me aconsejó hacer ejercicio todos los días.
hacer falta|No va a hacer falta hacerlo. Es innecesario.
hacer las compras|Mi madre ha ido hacer las compras.
hacer un favor|Tom me preguntó si le podía hacer un favor.
hacerse cargo|Ella tuvo que hacerse cargo del trabajo.
herir|Él procuró no herir los sentimientos de nadie.
heredar|Voy a heredar el negocio de mi padre.
huir|Él no tenía más opción que huir.
imaginar|No puedo imaginar la vida sin ti.
impedir|Tom trató de impedir que Mary abriera la puerta.
importar|Ella decoró su casa sin importar el costo.
imprimir|Ella intentó imprimir fuerza a su propia voz.
incluir|El solicitante puede incluir otros documentos.
indicar|En español hay muchas expresiones diferentes para indicar cambios y transformaciones.
insistir|No me cansaré de insistir sobre este punto.
instalar|Para aprender mecanografía podemos descargar e instalar Klavaro.
intentar|Deberías intentar no rascarte las picaduras de mosquito.
interesar|Yo creo que este documental te va a interesar.
interrumpir|No quiero interrumpir a Tom mientras está hablando.
inventar|Hay gente apasionada por inventar cosas útiles.
investigar|La policía está tratando de investigar el crimen.
irse|Casi es hora de irse a la cama.
juntar|Esta tarde me voy a juntar con Mary.
jurar|Debes jurar con tu mano en la Biblia.
ladrar|Ella oyó a un perro ladrar a lo lejos.
lamentar|No hagas nada que vayas a lamentar.
lanzar|Ellos van a lanzar un satélite artificial mañana.
lastimar|Ella no puede lastimar ni a una mosca.
librar|No me puedo librar del trabajo por ahora.
lograr|No pude lograr que me dejara en paz.
luchar|Es algo por lo que vale la pena luchar.
lucir|A los hombres les gusta lucir varoniles.
madrugar|Por desgracia, tengo que madrugar todos los días.
mandar|Tengo que mandar a reparar mi computadora.
mantener|Él trabajaba duro para mantener a su familia.
maquillarse|Se pone mucho pintalabios al maquillarse.
marcar|Olvidé levantar el auricular antes de marcar el número.
matar|Matar a dos pájaros con un solo tiro.
mejorar|Si haces el esfuerzo, puedes mejorar tu inglés.
mentir|Él tiene tendencia a mentir.
merecer|¿Qué mal hice para merecer esta tristeza?
meterse|Las baterías viejas deben meterse en cajas metálicas.
mezclar|No se puede mezclar aceite con agua.
molestar|Haré lo mejor para no molestar tu estudio.
montar|Yo también sé montar a caballo.
morir|Después de morir sus padres, lo educaron sus abuelos.
mover|Nadie es capaz de mover la gran caja.
moverse|No podía moverse y tuvo que pedir ayuda.
mudarse|Su decisión de mudarse a Chicago nos ha sorprendido.
nacer|Si volviera a nacer otra vez, sería músico.
negar|No se puede negar que es muy eficaz.
negociar|Su trabajo es negociar con compradores extranjeros.
notar|Podés entrar; nadie va a notar tu presencia.
obedecer|Es muy importante obedecer las reglas de tránsito.
obligar|Si me tratas de obligar no te escucharé.
observar|Compró un telescopio para observar el cielo nocturno.
obtener|Es más fácil pedir perdón que obtener permiso.
ocurrir|No podemos saber lo que va a ocurrir.
ofrecer|Te puedo ofrecer algunas predicciones estadísticas de los ingresos esperados.
opinar|De este asunto, no tengo nada que opinar.
oponerse|Las ventajas serán tan abrumadoras que será difícil oponerse a la tentación.
organizar|Ella trató de convencerlo de organizar un boicot.
parecer|Su pelo gris la hace parecer más vieja.
participar|Él fue inteligente al no participar en eso.
pasar|Ven a pasar un rato el próximo domingo.
pasarlo bien|Ahora vete a pasarlo bien.
patinar|Yo no esquío pero me gusta mucho patinar.
pedir disculpas|Ya es muy tarde para pedir disculpas.
pegar|Una grapadora es muy útil para pegar hojas.
peinarse|Sabe cómo tiene que peinarse el cabello.
pelear|Uno no puede pelear con el destino.
perdonar|Tom se rehusó a perdonar a Mary.
permanecer|Es mucho más fácil enamorarte que permanecer enamorado.
permitir|No voy a permitir tus errores nunca más.
pertenecer|Nadie podrá ser obligado a pertenecer a una asociación.
pesar|Ellos partieron a pesar de la terrible lluvia.
pescar|Yo propuse que nos fuésemos a pescar.
picar|Me voy a picar contigo si sigues haciendo eso.
pintar|Su afición es pintar cuadros de flores.
planear|El consejo revolucionario se reunió para planear la estrategia.
plantar|La primavera es la estación para plantar árboles.
ponerse|Para proteger la cabeza hay que ponerse casco.
ponerse de acuerdo|No son capaces de ponerse de acuerdo en nada.
practicar|Ella dedica mucho tiempo a practicar el piano.
predecir|La mejor forma de predecir el futuro es inventándolo.
preocuparse|Preocuparse es como pagar una deuda que no tienes.
presentar|Ahora te voy a presentar a mis padres.
presentarse|Tom no fue el único en presentarse tarde.
prestar atención|Se debe prestar atención al cruzar la calle.
pretender|No podemos pretender que esto no ocurrió.
prever|Nadie puede prever la furia de la naturaleza.
producir|La energía nuclear se utiliza para producir electricidad.
prohibir|Vos no me podés prohibir de salir.
prometer|Piénsalo bien antes de prometer algo.
promover|Esta iniciativa quiere promover la escritura en occitano.
pronunciar|No estoy seguro de cómo pronunciar esta palabra.
proponer|Algunas personas quieren proponer enmiendas a la constitución.
proteger|Creo que es mi deber proteger a estos niños.
protestar|No abrió la boca para protestar.
provocar|Los rayos ultravioletas pueden provocar cáncer de piel.
publicar|Acabo de publicar una nueva entrada en mi blog.
quedarse|Quedarse en casa no tiene nada de divertido.
quebrar|No puedes hacer un omelet sin quebrar huevos.
quemar|No se puede quemar nada sin oxígeno.
querer decir|"Menéame" resulta querer decir "menéame".
realizar|Mucha gente me animó a realizar mis ambiciones.
rechazar|Me hicieron una oferta que no pude rechazar.
recibir|Ese niño se alegró de recibir el regalo.
reciclar|Hoy vamos a enseñar cómo reciclar papel en casa.
recomendar|¿Me puedes recomendar un lugar donde quedarme en Londres?
reconocer|Lo puedo reconocer incluso de entre una multitud.
recostarse|A Sara le picó una avispa en la espalda al recostarse en el asiento del coche.
recuperar|Tienes que recuperar el tiempo que has perdido.
referir|¿Cómo se debe referir a una persona no binarie?
regalar|Te voy a regalar una bicicleta para tu cumpleaños.
regatear|Los precios son los que están escritos, no intentes regatear conmigo.
registrar|Hay que registrar la hipoteca en el registro.
rehusar|Desafortunadamente, debo rehusar tu invitación.
relajarse|Tom tiene que aprender a relajarse.
rellenar|Tom vino aquí a ayudarnos a rellenar estos formularios.
renovar|Debemos renovar la organización entera desde sus bases.
reparar|No merece la pena reparar ese coche.
repartir|Yo me encargo de repartir la mercancía.
repasar|No puedo repasar con este ruido.
representar|La espiga de trigo suele representar el bienestar.
reservar|Quisiera reservar para mañana a las seis.
resolver|Traté de resolver el problema pero no pude.
respirar|Yo era incapaz de respirar por el humo.
responder|Tommy no supo responder al último problema.
resultar|Ten. Lleva esto contigo. Te puede resultar útil.
resumir|La entradilla suele resumir adecuadamente el contenido de un artículo.
retirar|Si necesitas dinero lo puedes retirar del banco.
retrasar|El tiempo va a retrasar el comienzo de la carrera.
reunirse|Él se escabulló para reunirse con una chica.
revelar|Estaba a punto de revelar mi secreto.
revisar|Yo sólo quería revisar mis correos electrónicos.
robar|El chico es capaz de robar.
rogar|De nada te va a servir rogar clemencia.
salir con|Mi papá no me permite salir con Bill.
saludar|Pasó por delante de mí sin saludar.
salvar|Ni la muerte te puede salvar de mí.
satisfacer|Docenas de personas me alentaron a satisfacer mis ambiciones.
secar|Tom usó toallas viejas para secar el perro.
seleccionar|Tomasa exigía más variedad en el corpus a seleccionar.
señalar|Es de mala educación señalar a la gente.
separar|Hay que separar la política de la religión.
servir|Mi ordenador tiene que servir para algo.
significar|Una guerra nuclear puede significar el fin de la humanidad.
solicitar|De todas partes acudieron pretendientes a solicitar su mano.
soltar|Unos vasos de vino pueden soltar la lengua.
sonar|La historia puede sonar extraña, pero es cierta.
soñar|Tú me haces soñar.
soportar|No puedo soportar el comportamiento de ella.
sorprender|No es fácil sorprender a mis padres.
sospechar|Tom comenzó a sospechar que Mary lo estaba engañando.
sufrir|Este documento no debe sufrir modificaciones posteriores.
sugerir|Nadie fue capaz de sugerir una solución.
sumar|Juan es tan estúpido que ni sumar sabe.
suponer|Amueblar un apartamento nuevo debe de suponer muchos gastos.
surgir|El amor comienza a surgir entre los dos.
suspender|Tuvimos que suspender el juego por la lluvia.
tapar|Tapar la masa para que suba más rápido.
tardar|Va a tardar en recuperarse de sus heridas.
temblar|Pensar en el terremoto le hizo temblar.
temer|Mi hermano mayor dice no temer la oscuridad.
tender|Su plan es tender un puente sobre ese río.
tirar|Por favor, no olvide tirar de la cadena.
torcer|Hay un pub al torcer la esquina.
traducir|Ella preferiría traducir oraciones en Tatoeba que platicar conmigo.
tragar|No puedo tragar estas pastillas sin un vaso de agua.
tratar|No tiene caso tratar de resolver este problema.
tratar de|Podrías tratar de ser un poco más civilizado.
triunfar|A pesar de sus esfuerzos, no consiguió triunfar.
tumbarse|A Tom le encanta tumbarse en el césped los días soleados.
unir|Me voy a unir a la orquesta de la escuela.
utilizar|Puedes utilizar mi máquina de escribir en cualquier momento.
vaciar|La meditación es el arte de vaciar la mente de todos los pensamientos.
valer|Deben de valer al menos trescientos dólares.
variar|Hoy llegó Tom temprano para variar.
vendar|Me estaba preguntando si vendrías hoy.
vencer|Puedes vencer a la realidad con suficiente imaginación.
vestir|Tu forma inadecuada de vestir llama la atención.
vigilar|No necesito vigilar a Tom todo el tiempo.
volar|Si no hubiera aire, los aviones no podrían volar.
volverse|Su meta es volverse en cantante profesional.
votar|Él no tiene la edad mínima para votar.
academia|Él va a la academia tres veces por semana.
aceite de oliva|El aceite de oliva puede ser perfectamente reemplazado por el aceite de palta.
acera|Me cambié de acera porque se acercaban cinco macarras.
acuerdo|No puedo estar de acuerdo con tu idea.
advertencia|Él no hizo caso a mi advertencia.
aerolínea|Diríjanse al mostrador de la aerolínea para volver a reservar.
afición|Mi afición: inventar formas irregulares de verbos.
agricultura|La biotecnología producirá una revolución en la agricultura.
agua mineral|Dos botellas de agua mineral, por favor.
aguja|Siempre traigo una aguja en caso de emergencia.
ahorro|Tengo mucho dinero en mi cuenta de ahorro.
alcohol|Su médico le dijo que no bebiera alcohol.
alegría|Lágrimas de alegría corrían por sus mejillas.
alergia|Tengo alergia a los medicamentos.
alfombra|Cuando entré a la casa, me tropecé con la alfombra.
alimento|Alimento a mi perro dos veces al día.
almacén|Estoy trabajando en un almacén como repositor.
alquiler|No pienso poner la casa en alquiler.
ambiente|No tienen ningún impacto sobre el ambiente.
amistad|Él traba amistad con todas las personas que conoce.
amor|Mi amor por él se ha enfriado ya.
anciano|Ese anciano me preguntó la hora.
anuncio|Él consiguió trabajo contestando a un anuncio del periódico.
apetito|Gracias a ti he perdido mi apetito.
apoyo|Su apoyo financiero es indispensable para nuestro proyecto.
área|El área residencial es agradable para vivir en ella.
arena|La arena en la playa era blanca.
argumento|Su argumento se basaba en los hechos.
arreglo|Mis zapatos negros necesitan un arreglo de los tacones.
arte|Las bibliotecas especializadas coleccionan escritos relacionados con el arte.
artículo|No hay demanda de este artículo en Japón.
ascensor|No use el ascensor en caso de incendio.
asiento|Su asiento a bordo era del lado del pasillo.
asistente|Contacte a mi asistente si tiene cualquier pregunta.
aspecto|Por el aspecto del cielo, parece que va a llover.
aventura|¡Ese chico está teniendo una aventura con tu hermana!
aviso|Lo acordado está sujeto a cambio sin previo aviso.
ayuda|Te estoy muy agradecido por la ayuda.
baile|Si vuelves antes de las diez, puedes ir al baile.
bandera|La bandera roja indicaba la presencia de un peligro.
bañador|Este bañador me deja marcas de bronceado.
barrio|Mucha gente rica vive en este barrio.
basura|Entonces, el camión de la basura no vendrá mañana.
batería|Debería haber dejado cargando la batería de la cámara.
bebida|La bebida en exceso puede ser perjudicial para la salud.
beca|Si quieres estudiar tendrás que pedir una beca.
biblioteca|La biblioteca está al medio de la ciudad.
billete de ida|Un billete de ida para Birmingham, por favor.
billete de ida y vuelta|Un billete de ida y vuelta para León, por favor.
biografía|Él escribió una biografía de un poeta famoso.
blusa|Me gusta más la blusa negra que la azul.
boda|Se celebró la boda en el hotel Ritz.
bolsillo|Ella guardó la llave en el bolsillo.
bombero|El bombero no podía apagar las llamas.
bota|Aquella bota negra llega hasta la rodilla.
botiquín|Siempre es bueno tener un botiquín en el coche.
brisa|Como una hoja revoloteando en la brisa otoñal.
brújula|La aguja de la brújula se inclinaba hacia el norte.
buzón|Recuerdo haber echado tu carta al buzón ayer.
cabello|Mi cabello es igual de largo que el de Jane.
cabina|Él pasó una hora en la cabina telefónica.
cable|Quisiera enviar un cable a Japón.
caja fuerte|Él guardó las joyas en la caja fuerte.
calefacción|Ella tenía frío, así que puso la calefacción.
zumo|Me gusta más la leche que el zumo.
abolir|Me gustaría abolir el género gramatical del español.
abollar|No te sientes en el capó del coche, que lo vas a abollar.
abofetear|Después de abofetear a Tom, Mary se fue corriendo de la habitación.
abrumar|Tom fue repentinamente abrumado por el miedo.
abstenerse|No hay que abstenerse de expresar las propias opiniones.
acampar|Es imposible acampar aquí donde no hay agua.
aclamar|Todas le empezamos a aclamar.
acoger|Queremos acoger pero no hay medios, es vergonzoso.
acometer|Todavía quedan muchos modelos básicos por acometer.
acoplar|A los tractores se le pueden acoplar diversos aperos.
acorralar|Logré acorralar a la liebre y la atrapé con mis propias manos.
acreditar|Es un representante acreditado del gobierno canadiense.
acudir|Ella no tiene a nadie a quien acudir.
acumular|Evita acumular muchas cosas en tu habitación.
adjudicar|Adjudica una habitación para labores de investigación.
administrar|El problema es cómo debemos administrar este dinero.
adornar|Me gusta adornar mi pieza con flores.
afianzar|Este curso ayuda a afianzar lo aprendido.
afinar|Él llevó su clarinete a afinar.
afligir|La laboriosa abeja no tiene tiempo para afligirse.
aflorar|Algunos olores pueden hacer aflorar recuerdos de juventud con facilidad.
agilizar|Alba quisiera agilizar las gestiones pero la burocracia se lo impide.
agobiar|Le agobiaba la vida en el campo.
agotar|No conviene agotar los temas demasiado pronto.
agravar|Se puede agravar tu resfriado.
agrupar|Él agrupó sus libros en cinco categorías.
aguardar|Voy a aguardar hasta las dos y media.
ahogar|Él comenzó a ahogar sus pensamientos y a sí mismo en aguardiente.
ahondar|No quisiera ahondar en el tema.
aislar|No te olvides de aislar los cables después de unirlos.
alabar|Hay que alabar la diligencia de los maestros.
alargar|Para no alargar la historia, todo fue bien.
alentar|Parece que Tom trata de alentar las negociaciones.
aliar|Alemania hizo una alianza con Italia.
aligerar|Tenemos que aligerar la carga.
alinear|Fíjense que todos los artículos sean alineados.
alistar|Debería alistar un cuarto para el visitante.
almacenar|Puedes almacenar información si usas un computador.
aludir|El artículo alude a un evento ya olvidado.
alzar|Alzar la voz frente a la injusticia.
amarrar|Tom no sabe amarrar una corbata.
amortizar|La curiosidad y el aburrimiento sirven para amortizar el cerebro.
ampliar|Existe un plan para ampliar la compañía.
amputar|A Tom le tuvieron que amputar el brazo.
angustiar|No vas a ganar nada angustiándote.
anhelar|El calor me hace anhelar un helado.
anidar|Las gaviotas anidan en colonias.
aniquilar|¿Por qué los políticos tratan de aniquilar las opiniones de la mayoría?
anotar|Deberías anotar lo que sea que suene importante.
anticipar|No pude anticipar que eso sucedería.
anudar|¿Sabes cómo anudar una corbata?
apaciguar|Incluso Fernando habría intentado apaciguar los ánimos.
apadrinar|Un vecino decidió apadrinar a la niña.
apalear|Apalear a un pobre animal indefenso no es precisamente mi idea de diversión.
aparcar|Le pregunté a él dónde podía aparcar el coche.
aparentar|Odio aparentar que me la estoy pasando bien.
apelar|Debemos apelar a la opinión pública respecto al asunto.
apenar|Apenas hay gente que tenga dos coches.
aplastar|Es difícil aplastar una mosca con tus propias manos.
aplaudir|No pude resistir el impulso de aplaudir.
aplazar|Llovía tanto que tuvimos que aplazar la salida.
aplicar|Debemos aplicar medidas severas para la crisis económica.
apoderarse|Tom quiere apoderarse del mundo.
aportar|Una baya como el arándano puede aportar muchos nutrientes.
apostar|Tienes que dejar de apostar de una vez por todas.
aprehender|Es un concepto esquivo y difícil de aprehender.
apresar|Él tomó una decisión apresurada sobre ese asunto.
aprisionar|No hay prisión para aprisionar nuestros pensamientos.
apropiarse|Que leas los libros que consideres apropiados.
apuntar|¡Para de apuntar a la gente con el dedo!
apurar|Me tengo que apurar para ir a clases.
arañar|El gato empezó a arañar la alfombra.
arar|Del buey viejo aprende a arar el novillo.
arbitrar|Nadie será privado arbitrariamente de su propiedad.
archivar|Tom se olvidó de archivar sus impuestos.
arder|Con estos ojos, veré arder a las montañas.
armar|Me encanta pasar el tiempo intentando armar rompecabezas.
armonizar|Para armonizar con otros, primero hay que armonizar con uno mismo.
arrancar|El perro se está tratando de arrancar.
arrasar|El rey no podía arrasar un olivar o cortar el agua en esta ciudad.
arrastrar|No os dejéis arrastrar por la avidez.
arrebatar|La verdad le arrebató el aliento.
arrendar|Estoy buscando un departamento para arrendar.
arrimar|¿No creéis que podríamos arrimar el hombro y quejarnos algo menos?
arrojar|Se prohíbe arrojar objetos por la ventanilla.
arrollar|Hay que arrollar esa cuerda.
arropar|Arrópate bien, que va a hacer fresquito.
arruinar|Lo que ellos hacen es arruinar la economía.
articular|Nacho se está quejando de dolor articular.
asaltar|El portero fue acusado de asaltar a un consumidor borracho.
asar|Papá usa el fuego para asar un pollo.
ascender|Quiero volver a ascender al monte Fuji.
asegurar|Tómalo con calma. Te puedo asegurar que todo saldrá bien.
asemejar|Su versión se asemejaba a la realidad.
asentar|Asentí pero no me moví.
asesorar|Lo único que hace es asesorar.
asfixiar|Él estaba rodeado de humo y se asfixió.
asignar|Antes de la carrera, los coches hacen una sesión de calificación para asignar los puestos en la salida.
asimilar|Aún no lo puedo asimilar del todo.
asociar|No te deberías asociar con hombres así.
asolar|El tornado asoló todo el pueblo.
asomar|Está vigilando la ventana, cree que me voy a asomar.
asombrar|Su técnica fue única y totalmente asombrosa.
aspirar|Con este entrenador no podemos aspirar al campeonato.
atacar|Los lobos no suelen atacar a la gente.
atar|Debería atar el perro para que no muerda.
atascar|Tom estaba atascado en el tráfico.
atenuar|Nada podía hacer para atenuar la profunda congoja de la pobre Maribel.
aterrizar|Un helicóptero es capaz de despegar y aterrizar verticalmente.
atestiguar|Yo puedo atestiguar eso.
atisbar|¿Qué puedes atisbar allí al frente?
atontar|Ver demasiada televisión atonta a los niños.
atormentar|Deja de atormentar a tu hermanito con historias truculentas.
atrapar|Quería atrapar al pájaro, pero resultó muy difícil.
atrasar|Tengo que atrasar mi reloj, está muy adelantado.
atribuir|Mario no tenía razón al atribuir el asesinato a Tomasa.
atropellar|Un coche eléctrico te puede atropellar si cruzas desprevenido.
aturdir|Las películas con mucha acción me suelen aturdir bastante.
auditar|Se debería auditar a todos los políticos para averiguar si se han enriquecido ilícitamente.
autenticar|Esta es una pintura auténtica de Picasso.
automatizar|Los aspersores de este césped no están automatizados.
autorizar|Deseo un guía autorizado que hable inglés.
avalar|Una verdadera democracia avala la libertad de expresión.
avivar|El tiro de la chimenea ayuda a avivar el fuego.
ayunar|Ayunar o no comer, ese ha sido su gran error.
azotar|La crisis energética está empezando a azotar Filipinas.
balbucear|No puedes decir ni una palabra, ni siquiera balbucear.
bambolear|El bamboleante columpio no paraba de moverse.
barajar|Es tu turno de barajar.
basar|Su teoría se basa en los hechos.
batallar|Los soldados están listos para la batalla.
bautizar|Los cristianos ortodoxos prefieren bautizar por inmersión.
bendecir|Que seas bendecido con buena salud.
beneficiar|Todos nos podemos beneficiar de su experiencia.
bifurcar|El camino se bifurca en este punto.
blindar|Con la llegada de la democracia a España, tuvieron que blindar muchos miles de escaparates, vehículos y puertas.
bloquear|"Barra Google" sirve para bloquear pop-ups publicitarios.
bordar|No sé coser ni bordar.
bostezar|Todos estaban tan cansados que no hacían más que bostezar.
boxear|Tom quiere aprender a boxear, pero su madre cree que es demasiado peligroso.
bromear|Bromear es sin duda la mejor forma de aprender.
brotar|Sembró tomate y calabaza y empezaron a brotar.
bucear|Su deseo de bucear le costó la vida.
bufar|La yegua se enfadó y comenzó a bufar.
burlar|No me voy a burlar de Tom.
calibrar|¿De qué calibre tiene que ser la tubería?
calificar|La vida de un expatriado a menudo no se puede calificar de confortable.
calumniar|¿Ese tío volvió a calumniar a Tom?
camuflar|Tom trató de camuflar su escritura.
cancelar|Tuvimos que cancelar el juego por la lluvia.
capacitar|Ella no esta capacitada para esa tarea.
captar|Lo siento, no pude captar lo que dijiste.
capturar|Pusimos una trampa para capturar a un zorro.
catalogar|Existen millones de especies aún sin catalogar.
cautivar|Quedé cautivado por la belleza de ella.
cavar|Si te encuentras en un agujero, para de cavar.
cazar|El rey fue a cazar esta mañana.
ceder|No queda más que ceder en una situación como esta.
ceñir|Nos vamos a tener que ceñir al plan.
certificar|Voy a certificar estas cartas.
cesar|El gran héroe romano Julio César fue asesinado.
chillar|Me solían chillar por acaparar el teléfono.
citar|¿Eres capaz de citar una línea de Hamlet?
civilizar|Los europeos trataron de civilizar a la tribu.
clarificar|Los argumentos contradictorios en ocasiones ayudan a clarificar muchas cosas.
clavar|Necesito un martillo para clavar las tablas.
clausurar|Hay una posibilidad de que no tengamos que clausurar la fábrica.
clonar|Clonar personas implica un grave dilema ético.
coagular|La leche ya estaba empezando a coagularse.
cobijar|Póngase debajo de las cobijas. Hace frío aquí.
codiciar|No se debe codiciar los bienes ajenos.
codificar|Codones diferentes pueden codificar el mismo aminoácido.
coger|Bill se levantó temprano para coger el primer tren.
cohesionar|La indiferencia arruina la cohesión de nuestra sociedad.
colapsar|Este cabaña está en peligro de colapsar.
colar|¿No vas a colar ese zumo de limón?
coleccionar|Para coleccionar tantas monedas, ¿cuánto tiempo ha tardado?
colisionar|Efectuaron diversas maniobras aéreas para evitar colisionar con el ovni.
colmar|Es la gota que colma el vaso.
colonizar|España intentó colonizar Argelia en el siglo XVI.
colorear|¿Quieres colorear con rotuladores o con lápices de colores?
combatir|Los doctores recomiendan medicamentos para combatir enfermedades.
combinar|Samanta tiene muy buen gusto para combinar colores.
comerciar|Muchos países están dispuestos a comerciar con Argelia.
compadecer|No pude más que compadecer a la chica que había perdido a sus padres en el accidente.
compaginar|Es difícil compaginar los estudios con el trabajo.
compensar|Debemos trabajar duro para compensar el tiempo perdido.
complacer|Es difícil complacer a todo el mundo.
comprimir|Después de comprimir el archivo, envíemelo por e-mail.
comprometer|¿Te vas a comprometer a hacer semejante majadería?
conceder|No os voy a conceder ese deseo concreto.
concentrar|Están metiendo demasiado ruido, no me puedo concentrar.
concertar|Me gustaría concertar una cita con el doctor.
conciliar|Le desesperaba no poder conciliar el sueño.
concretar|No es posible concretar cuándo comenzó a existir el ser humano.
condensar|Voy a condensar mi discurso.
condicionar|El logaritmo comienza a condicionar lo que uno encuentra y lee en internet.
confeccionar|Confeccionar estos pastelitos lleva su tiempo.
configurar|Tienes que configurar la resolución de la imagen.
confinar|La enfermedad lo confinó a la cama.
confiscar|Usted no tiene derecho legal a confiscar mi propiedad.
conformar|No nos podemos conformar con cualquier cosa.
confortar|Mary trató de confortar a Tom.
congregar|La multitud se congregó alrededor del orador.
conjugar|No puedes conjugar esta palabra porque no es un verbo.
conmover|No hay nada capaz de conmover a ese hombre.
conquistar|Debes conquistar tu miedo a la oscuridad.
consagrar|Consagró toda su vida a la ciencia.
consignar|Creó que me olvidé el neceser en consigna.
consolidar|El sueño ayuda a consolidar los conocimientos adquiridos durante el día.
conspirar|El mundo decidió conspirar contra mi.
constar|El marisco suele constar principalmente de moluscos y crustáceos.
constatar|Es increíble constatar que Tomasa nunca abandona.
constituir|Los tres socios van a constituir una nueva sociedad.
contactar|Se puede contactar con Tom por teléfono.
contaminar|Una gota de mentira puede contaminar un mar de confianza.
contemplar|Me place contemplar a las ánades nadando en el estanque.
contentar|Es difícil contentar a todo el mundo.
contradecir|El silencio es un argumento difícil de contradecir.
contraer|El Papa no tiene derecho a contraer matrimonio.
contrariar|Él es contrario a esa opinión.
contrastar|No se pudieron contrastar todas las coartadas.
contratar|Planeo contratar a alguien que pueda hablar inglés.
convenir|No te inquietes, estoy seguro de que eso te va a convenir.
conversar|El incidente hizo que dejáramos de conversar.
convidar|¿Os van a convidar?
convocar|Teme convocar elecciones porque está seguro de perderlas.
cooperar|Deja de cooperar con ella.
coordinar|¡No te preocupes, si eso sucede, sólo tendríamos que coordinar!
coronar|Conseguí coronar la cima de la montaña.
corromper|Sócrates fue acusado de corromper a la juventud.
cortejar|¡Desenfunda, bellaco! ¿Cómo te atreves a cortejar a mi amada?
costear|Jack no se puede costear una bicicleta nueva.
criar|Tom recordó a los conejos que solía criar.
criticar|Criticar es fácil, lo difícil es hacer.
crujir|Yo hago crujir a través de la nieve.
cultivar|Me ha llevado mucho tiempo cultivar este espeso bigote.
cumplimentar|¿Podría cumplimentar este formulario, por favor?
debatir|Yo solía debatir el problema con ella.
decaer|Mi vista está comenzando a decaer.
declarar|Me llegó una citación para declarar en el juzgado.
decorar|Me gusta decorar mi apartamento a mi gusto.
deducir|Ojalá pudiera deducir cómo funciona.
deformar|Las falsedades más peligrosas son las verdades ligeramente deformadas.
defraudar|Síganme, que no los voy a defraudar.
degradar|Degradar el espíritu crítico de la ciudadanía es una prioridad para ellos.
delatar|Lo mataron los traidores porque no quiso delatar a los rebeldes.
delegar|No tengo ningún problema para delegar mi autoridad.
demoler|Decidieron demoler el viejo edificio.
demorar|La revisión de la ley no puede demorar más.
denegar|¿Por qué me han denegado el empleo?
denominar|Se decidió denominar a la nueva era imperial como "Reiwa".
derivar|El abuso sistemático de la carne suele derivar en enfermedades.
derribar|Lo que la mano construye, la mano puede derribar.
derrocar|Habrá que derrocar a los tecnofaraones.
derrotar|Tom creyó que Mary podría derrotar a John.
derrumbar|No sos lo suficientemente fuerte para derrumbar la puerta de tu habitación.
desafiar|Es mejor no desafiar a Tom. Es atemorizante cuando se enoja.
desalojar|Él me ordenó desalojar la habitación inmediatamente.
desanimar|No me voy a desanimar por esos magros resultados.
desbordar|Esperemos que el Ebro no se vuelva a desbordar.
descargar|Puedes descargar grabaciones de nativos en nuestra página web.
descartar|No podemos descartar la posibilidad de un accidente.
descolgar|Fijate si el teléfono no está descolgado.
descomponer|Este coche se va a descomponer.
desconcertar|"Eso fue desconcertante." "¿Sí? ¿Cree usted?" "Fue impresionante."
desconfiar|Suelo desconfiar bastante de la gente vengativa.
descuidar|No puedes darte el lujo de descuidar tu salud.
desdibujar|La lluvia puede desdibujar el dibujo.
desembarcar|No puedo dejarte desembarcar sin darte un beso grande.
desencadenar|Una fracción de la energía total es necesaria para desencadenar la reacción.
desengañar|Su suicidio se debió a un desengaño amoroso.
desenredar|Hoy vamos a desenredar el misterio del subjuntivo en inglés.
desertar|Siempre se arrepintió de haber desertado del ejército.
desfallecer|Siento desfallecer en el silencio.
desfilar|La gente estaba apiñada para ver el desfile.
desgastar|Este neumático está desgastado considerablemente.
deshacerse|Es muy difícil deshacerse de malos hábitos.
desheredar|El padre de Tom lo desheredó.
desilusionar|Él parece estar desilusionado de su hijo.
desistir|No voy a desistir digas lo que digas.
deslizar|Las lágrimas se deslizaban por sus mejillas.
deslumbrar|No debes deslumbrar a otros conductores.
desmentir|Trataron de desmentir la existencia de los documentos.
desmenuzar|El terrón se comenzó a desmenuzar sin presión alguna.
desnudar|¡Estoy harta de que me mires así cuando me empiezo a desnudar!
desobedecer|Tom no tenía el coraje de desobedecer a Mary.
desolar|Ella estaba desolada cuando murió su marido.
despedazar|Ella despedazó la carta.
despegar|El avión estaba a punto de despegar.
desperdiciar|Ella apagó la luz para no desperdiciar electricidad.
despistar|Ella no es tan despistada como para decir eso.
desplazar|Turquía está cooperando con Azarbaiyán para desplazar a los armenios que viven en Artsaj.
desplegar|Antes de aterrizar el avión debe desplegar el tren de aterrizaje.
despoblar|El pueblo está despoblado.
despreciar|Los ricos tienden a despreciar a los pobres.
desprender|Esta rosa silvestre desprende un aroma dulce.
desterrar|La memoria es el paraíso del que no se puede desterrar.
destinar|Aprobaron destinar fondos.
destrozar|Cualquier burro puede destrozar un establo, pero se necesita un carpintero para construirlo.
desvelar|No tengo intención de desvelar ninguno de los secretos.
desviar|El intendente fue acusado de desviar fondos.
detallar|La semana que viene lo explicaré en detalle.
detectar|Los policías utilizan perros para detectar la droga.
deteriorar|La relación de ellos se está deteriorando.
determinar|Primero vamos a determinar la causa del desastre.
detestar|Todos los habitantes de la ciudad lo detestan.
devaluar|Las medidas pueden devaluar la moneda.
devastar|El país fue devastado por la guerra.
devenir|El devenir del caos es inevitable.
devorar|Pienso que es moralmente incorrecto devorar gente.
difamar|Dice que la quieren difamar.
diferenciar|Debes saber diferenciar entre el bien y el mal.
difundir|Haces bien en difundir tus descubrimientos.
digerir|No puedo digerir bien la leche de vaca.
dignificar|En el funeral, la viuda lucía muy dignificada con su traje, sombrero, y guantes negros.
dilatar|Si usted calienta una barra de metal, esta se va a dilatar.
diluir|La leche había sido diluida con agua.
discernir|Intentamos discernir las letras escritas en la pared.
disciplinar|Las ciencias abarcan muchas disciplinas.
discrepar|No pretendía discrepar de eso.
discurrir|Soy incapaz de discurrir con tanto ruido.
discutir|Es inútil discutir con un tipo tan idiota.
diseminar|Hay muchas basílicas interesantísimas diseminadas por toda la provincia.
disentir|Tomas movió su cabeza para disentir.
disfrazar|La política es el arte de disfrazar de interés general el interés particular.
disgustar|No quiero disgustar a nadie.
disimular|Tom no es muy bueno para disimular sus sentimientos.
disolver|El ácido puede disolver la mayoría del material biológico.
disparar|¡Ten cuidado, este tipo tiene licencia de disparar!
dispersar|La policía utilizó balas de goma para dispersar a los manifestantes.
disputar|Una partida al tres en raya se suele disputar con equis y círculos.
distanciar|Él divisó un barco en la distancia.
distorsionar|Primero confirma los hechos. Después puedes distorsionarlos.
distraer|Nada la puede distraer de su investigación.
divagar|Por favor, deja de divagar y ve al grano.
divergir|Nuestras visiones políticas son divergentes.
diversificar|Es más seguro diversificar las fuentes de energía.
divertir|Raúl no se sabe divertir sin los amigos.
divisar|Podía divisar una torre en la lejanía.
divulgar|No tienes obligación de divulgar esa información.
dominar|Se necesita mucha práctica para dominar una lengua extranjera.
donar|Usted puede donar cualquier cantidad por Internet.
dormitar|Se oyó un sonido en el dormitorio.
dosificar|Usa el dosificador para calcular la cantidad a tomar.
dramatizar|La pieza fue bien dramatizada, pero la historia dejó que desear.
duplicar|La molécula de ADN se puede duplicar.
durar|No sé cuánto va a durar esta situación.
edificar|Tres niños abrieron las puertas del edificio.
editar|Wikipedia es una enciclopedia libre que cualquiera puede editar.
educar|Educar a un niño es un trabajo arduo.
efectuar|Espera a que lleguen todos para efectuar el lanzamiento.
ejecutar|El rey hizo ejecutar a su amante.
ejemplificar|El profesor va a ejemplificar la regla.
ejercer|El gobierno debe ejercer la ley inmediatamente.
elaborar|El chef japonés era especialista en elaborar sushi.
elevar|Empezó a elevar la voz a medida que hablaba.
elogiar|Me gusta elogiar a Mary.
embarcar|El barco bajó su pasarela después de embarcar.
embellecer|Las margaritas amarillas embellecen los campos.
embestir|El toro emitió un aviso claro antes de embestir.
emboscar|Tom explicó como sería la emboscada.
embotellar|Vale la pena embotellar el semen.
embrollar|¡Qué manía de embrollar todo!
emigrar|Pocos elefantes serían candidatos para emigrar a Europa.
emitir|No estáis capacitados para emitir un juicio.
emocionar|Ellos son más emocionales que nosotros.
empapar|Estoy empapado hasta la ropa interior.
emparejar|Todos se emparejaron y empezaron a bailar.
empatar|Nada es más importante que la empatía.
empeñar|Tuvo que empeñar su reloj.
empeorar|Para empeorar las cosas, se avecinaba una tremenda tormenta.
empobrecer|Enriquecerse es el antónimo de empobrecerse.
emprender|Me dan ganas de emprender el trabajo.
empujar|Los estudiantes nos pidieron ayuda para empujar el automóvil.
encadenar|Me quiero encadenar a un árbol.
encajar|Finalmente las piezas del rompecabezas empezaron a encajar.
encaminar|Tom encaminó a Mary a la puerta.
encandilar|Se vale de su físico para encandilar a las chicas.
encarcelar|Los regímenes dictatoriales suelen encarcelar a sus oponentes políticos.
encarecer|El papel higiénico se ha encarecido mucho.
encauzar|Con hábiles estrategias logró encauzar la situación según su conveniencia.
encestar|¿Cuántas canastas encestaron en el primer tiempo?
enchufar|Para empezar, hay que enchufar todas las incubadoras de esta sección.
encoger|Esa tela va a encoger si se lava.
encolar|Hay que encolar las sillas de la cocina.
encomendar|Le encomendaron la misión a un inexperto.
encorvar|Tom estaba encorvado frente a su teclado.
encriptar|No encripte el archivo, por favor.
enfatizar|No puedo enfatizar esto lo suficiente.
enfocar|Ese es el trabajo que necesitamos enfocar en hacer primero.
enfrentar|Si querés libertad, tendrás que enfrentar a tus padres.
enfriar|Es mejor enfriar el vino blanco antes de servirlo.
enganchar|Mi primo está enganchado al caballo.
engendrar|Vivió Set, después de engendrar a Enós, ochocientos siete años y engendró hijos e hijas.
engordar|Engordar demasiado no es bueno para la salud.
engrandecer|Con buenas palabras se puede negociar, pero para engrandecerse se requieren buenas obras.
engrasar|Aún me queda un boto por engrasar.
enhebrar|Mis manos temblaban demasiado para enhebrar la aguja.
enjuagar|No puedo enjuagar los platos. No hay agua.
enlazar|Es importante enlazar la teoría con la práctica en la educación.
enloquecer|Porque hablo toki pona, me voy a enloquecer.
enmarcar|¿Me puedes enmarcar esta foto?
enmendar|Hágame el favor de enmendar esta copia.
enorgullecer|Se enorgullece de tener un auto caro.
enredar|No intentes enredar a Jacoba con tus trapicheos.
enriquecer|Siempre guardo el caldo del cocido para enriquecer otros platos.
enrollar|¿Cómo te enrollaste en hacer este show?
ensalzar|Se ensalzó a la patria.
ensanchar|La vida no se puede alargar ni ensanchar, solo se puede hacer más profunda.
ensayar|Vamos a ensayar la cuarta escena.
ensuciar|Esas actitudes solo sirvieron para ensuciar su imagen.
entablar|No pudieron evitar entablar conversación.
entorpecer|La mejor forma de combatir los malos argumentos es no entorpecer su presentación.
entrañar|Él era un entrañable amigo mío.
entretener|¿Puedes entretener a Tom hasta que yo llegue allí?
entrever|Nadie alcanzaba a entrever las implicaciones de aquella sorprendente noticia.
entristecer|Logramos entristecer al padre de David.
entrometer|No me voy a entrometer.
entusiasmar|Él trabajó con más entusiasmo que nunca.
enumerar|A estas alturas no voy a ponerme a enumerar todos tus errores.
enunciar|Este enunciado no es una frase.
envasar|El cartón se emplea principalmente para transportar paquetes y envasar comida.
envejecer|Todos quieren vivir mucho, pero nadie quiere envejecer.
envenenar|No querrás envenenar a tus hijos enseñándoles ese idiomastro.
envidiar|Mary no tiene nada que envidiar a Tom.
envolver|Tengo que envolver la cena de mi hermana en film transparente.
equilibrar|Un espíritu equilibrado en un cuerpo equilibrado.
equiparar|Equiparar fascismo y comunismo es un ardid muy socorrido.
erigir|¿Y acaso lo van a erigir en tres días?
erosionar|Internet es un medio muy eficaz, aunque no muy eficiente, para erosionar conceptos sensatos.
erradicar|Continuaremos nuestros esfuerzos de erradicar la discriminación racial.
errar|Errar es humano. Culpar a alguien es sabio.
esbozar|Aquellos insultos atroces y descarnados ni siquiera le despeinaron; es más, le hicieron esbozar una leve sonrisa.
escabullir|Tom no se pudo escabullir del dormitorio sin ser visto.
escampar|Va a escampar pronto.
escandalizar|Nuestra charla respecto a la sexualidad de las moscas podría escandalizar a algunas personas.
escarbar|El perro se puso a escarbar en el parque.
esclarecer|Hay que esclarecer los hechos con la máxima celeridad.
escudriñar|Tom se está escudriñando la nariz.
esculpir|Esta figurita está esculpida en material coralino.
escupir|Él tiene el hábito de escupir al piso.
escurrir|Hay que escurrir la colada antes de tenderla.
esforzar|Me voy a esforzar por no molestarte en tus estudios.
esfumar|Mis dudas al respecto se esfumaron completamente.
esgrimir|Esgrimir argumentos espurios como ese solo empeora las cosas.
esmerar|¿Qué preferís, el rubí o la esmeralda?
espaciar|¿Cómo encuentras comida en el espacio?
espantar|He tenido un sueño espantoso esta noche.
esparcir|Para que una idea germine y sea fructífera, es necesario esparcir sus semillas en la estación apropiada.
especificar|Por favor, dale instrucciones detalladas y específicas.
especular|Pero es que Eugenia no deja de especular.
espeluznar|En ese tiempo solía tener alucinaciones espeluznantes.
espesar|Las cuentas claras y el chocolate espeso.
espiar|No tenía la intención de espiar vuestra conversación.
espolear|Había que graduar la espoleta.
espolvorear|Espolvoreamos la sal para alejar la mala suerte.
esposar|Para empeorar las cosas, su esposa se enfermó.
esquivar|El plesiosaurio logró esquivar las fauces del mosasaurio.
estabilizar|Las autoridades tratan de estabilizar la moneda pero no llegan a ninguna parte.
establecer|Nuestra meta final es establecer la paz mundial.
estallar|Ella no pudo evitar estallar en una carcajada.
estampar|¿Cuál era el nombre estampado en la caja?
estancar|¿Podría alargar la estancia un día más?
estandarizar|Los puntajes son estandarizados.
esterilizar|Yanni acaba de esterilizar su cubo de ordeñar.
estibar|Puede que ese silbido sea de Estíbaliz.
estigmatizar|¿Por qué está tan estigmatizada la masturbación?
estimar|¿Puede estimar cuánto se va a retrasar el tren?
estimular|La competencia puede estimular mayores rendimientos.
estirar|Durante el intermedio me levanté para estirar las piernas.
estornudar|Interrumpió nuestra conversación al estornudar.
estrangular|Mi trabajo es estrangular ratas.
estropear|¿Se te ha vuelto a estropear la vitrocerámica?
estructurar|La estructura del cerebro es compleja.
estrellar|Es un libro acerca de las estrellas.
estremecer|—Este castillo está encantado —dijo estremeciéndose.
estresar|Existe un grado de estrés en todos los trabajos.
etiquetar|Esta etiqueta es fácil de pegar.
evaluar|El trabajo de Scott es evaluar los activos de las compañías.
evacuar|Sonó la alarma y todos debieron evacuar.
evadir|Se trata de una estratagema para evadir impuestos.
evaporar|El agua se evapora después de hervir.
evidenciar|La evidencia nos convenció de su inocencia.
evocar|Esta canción me evoca mi infancia.
evolucionar|Ocupemos Wall Street está haciendo evolucionar el discurso de Barack Obama.
exacerbar|La masificación en las playas mediterráneas se suele exacerbar en agosto.
exagerar|No lo tome literalmente. Él tiende a exagerar.
exaltar|La fiesta va a continuar para exaltar a su héroe.
examinar|El médico no puede examinar al paciente borracho.
excavar|¿Qué tan fácil sería excavar un túnel a través de ella?
exceder|No es buena idea exceder ciertos límites razonables.
excluir|Desde una edad temprana, los niños aprenden a excluir a aquellos que no son como ellos mismos.
excusar|Cuando alguien intenta explicar lo inexplicable, se está preparando para excusar lo inexcusable.
exhalar|Las flores exhalan un olor fuerte.
exhibir|Él espera poder exhibir sus pinturas en Japón.
exhortar|Él nos exhortó a observar las reglas.
exiliar|Mary, tras exiliar a Tom, fue promocionada al comienzo de cada oración.
eximir|El eximio escritor recibió el nobel de literatura.
exonerar|¿Y creéis de veras que os van a exonerar con un argumento tan endeble?
expandir|Él trata de expandir su área de influencia.
expatriar|El pasaporte diplomático no sirve para la expatriación.
expedir|Debemos expedir el informe antes de final de mes.
expirar|La garantía de mi televisor expiró.
explicitar|Yo solo quiero una respuesta explícita, nada más.
explorar|A él le gusta explorar cavernas subterráneas.
explotar|Las noticias lo hicieron explotar de rabia.
exportar|No es posible exportar en la versión básica.
exprimir|Ella trató de exprimir el jugo de la naranja.
expulsar|Comer pipas de calabaza sirve para expulsar las lombrices.
extasiar|Él estaba extasiado de averiguar que su hijo había triunfado.
extenuar|Él está extenuado de su trabajo.
exterminar|Es muy difícil exterminar a las cucarachas de nuestra casa.
extinguir|Ellos trabajaron en conjunto para extinguir el fuego.
extorsionar|Las extorsiones son habituales entre los delincuentes.
extraer|Debemos extraer tu orina por un catéter.
extrapolar|No puedes extrapolar los resultados.
extraviar|Quien se los ha hecho extraviar, fuiste tú.
extremar|El examen fue extremadamente difícil esta vez.
exudar|Algunas personas tienen un temperamento sereno o exudan gentileza.
falsificar|Me parece que alguien falsificó mi firma.
familiarizar|El objetivo de la publicidad es familiarizar al consumidor con el nombre del producto.
fantasear|Deja de fantasear.
fatigar|El atleta parecía inmune a la fatiga.
fecundar|Muchos comen huevos fecundados sin saberlo.
fermentar|El pueblo recogió la masa sin fermentar y, envolviendo las artesas en mantos, la cargaron a hombros.
fertilizar|Es más económico que los fertilizantes químicos.
festejar|Todos fuimos a festejar el carnaval.
fiar|Uno no se puede fiar de sus promesas.
filtrar|Si tus ventanas no son herméticas, se va a filtrar humedad.
finalizar|Ellos salieron después de finalizar de almorzar.
financiar|Imagina financiar toda tu vida por el micromecenazgo.
fiscalizar|El poder nunca está ni adecuada ni suficientemente fiscalizado.
flaquear|Su coraje comenzó a flaquear cuando él vio la escena.
flotar|Un astronauta puede flotar en el espacio.
fluctuar|El precio del oro fluctúa diariamente.
fluir|La lava no para de fluir.
fomentar|Hicieron todo lo que pudieron para fomentar las buenas relaciones.
forjar|Las piezas que necesitan solo las puede forjar un herrero.
formalizar|En España solo pueden formalizar una boda los jueces, los capitanes de barco, los curas y los alcaldes.
formatear|Todavía no he podido formatear mi disco duro.
formular|Ahora quiero formular una tesis contraria.
fortalecer|Me dijeron que comer gelatina ayuda a fortalecer las uñas.
forzar|El ladrón tenía herramientas especiales para forzar cerraduras.
fotocopiar|La escuela cobra diez centavos la fotocopia.
fotografiar|A mi hermano le encanta fotografiar montañas.
amabilidad|Goro tuvo la amabilidad de llevarme al hospital.
columpio|Es divertido balancearse en el columpio del jardín.
definitivo|Esto no es definitivo, tan solo es una prueba.
infantil|Esa editorial está especializada en literatura infantil.
mural|No debería haberos llevado tanto tiempo pintar el mural.
práctico|Robinson es un hombre práctico, racional y valiente.
vacío|La naturaleza rechaza el vacío.
capaz|Él no es capaz de hacer eso.
carrera|Se confía en que él ganará la carrera.
completamente|Él estaba completamente agotado cuando volvió a casa.
diferente|Tu forma de hacerlo es diferente a la mía.
instituto|Antes era estudiante de instituto, ahora soy universitario.
opción|No tuve otra opción más que tomar el avión.
impresionante|El edificio de la ONU es muy impresionante.
unido|Él ha ido al Reino Unido dos veces.
par|Lo único que encontré fueron un par de tijeras.
abuso|Tom tiene problemas con el abuso de drogas.
atención|Se debe prestar atención a los semáforos de tráfico.
enfado|Él se enfadó y la golpeó.
ingresar|Su sueño es ingresar a una buena universidad.
mínimo|Algunas plantas crecen bien con un mínimo de cuidado.
sucursal|Yo trabajo en la sucursal de la costa.
cabra|Ellos mataron esta cabra como sacrificio a Dios.
cerámica|Esta cerámica es hecha por un artista local.
lavanda|La lavanda se extendía hasta donde alcanzaba la vista.
tradicional|El Sumo es un deporte tradicional japonés.
acceso|¡Consigue teléfono y acceso a internet en un solo paquete!
antelación|Reservé el hotel con un mes de antelación.
cola|El chico cogió al gato por la cola.
sonrisa|Ella me recibió con una gran sonrisa.
ventanilla|Gire la manija para bajar la ventanilla.
broma|La impertinencia dirigida a otra persona es una buena broma.
consulta|Si tienes alguna pregunta, consulta este libro de guía.
debajo|Me refugié debajo del árbol para evitar mojarme.
espera|Había cinco pacientes en la sala de espera.
garganta|Tengo inflamación de la garganta.
jarabe|El jarabe para la tos sabe a regaliz.
recetar|El doctor recetó medicina para el paciente.
actual|Tenemos que adaptarnos a la dura realidad actual.
deportivo|Yo compré un auto deportivo rojo.
manera|De esta manera fue como ocurrió el accidente.
material|Los zapatos estaban hechos de un material suave que parecía cuero.
encanto|Su encanto consiste no solamente en su belleza.
reformado|Nuestro sistema educativo requiere ser seriamente reformado.
dispuesto|No estoy dispuesto a correr ese riesgo.
encantador|Su cuerpo encantador le hizo muy popular con los hombres.
mueble|Esta vieja mesa francesa es un mueble invaluable.
reforma|Apoyan la reforma de la ley sobre los impuestos.
reformar|El estado va a reformar sus políticas de drogas.
apetecer|¿Te apetece un poco de café?
máster|Hace tres años terminó un máster.
posible|Es posible que eso sea cierto.
encuentro|Encuentro las lenguas extranjeras muy interesantes.
importancia|Esto es considerado un asunto de gran importancia.
inesperado|Para Tom, ser despedido fue un shock inesperado.
magisterio|Creo que Tomasa va a estudiar empresariales y Jaime magisterio.
agricultor|El agricultor tiene las uñas sucias de tierra.
canal|Pude cruzar a nado el Canal de la Mancha.
depósito|Ella depositó el dinero en el banco.
procurar|Deberíamos procurar que no nos viera nadie.
riego|Riego las flores en el jardín cada día.
valorar|Tenemos muchas cosas para celebrar y valorar.
agotador|Este día ha sido excepcionalmente agotador.
apunte|Me apunté su número de teléfono para no olvidarlo.
familiar|Esto ha incrementado el ingreso familiar.
fotografía|Esta es la fotografía que tomé en su casa.
huerta|La anciana se mantenía ocupada en su huerta.
inmediatamente|Ella dijo que llamáramos a un médico inmediatamente.
intercambiar|Tom desearía poder intercambiar lugares con Mary.
interesante|—Esto parece muy interesante —dice Hiroshi.
japonés|Un japonés nunca haría tal cosa.
personalmente|Si le pasa algo te haré personalmente responsable.
repetir|Si suspendes este examen, tendrás que repetir curso.
reunir|Me encanta reunir piedras en la playa.
probarse|Al probarse el traje, a Dima le pareció demasiado grande.
calendario|Me dio lata anotarlo en mi calendario.
calidad|Estoy muy impresionado con su control de calidad.
calor|Como hacía mucho calor, fuimos a bañarnos.
callejón|No entres ahí, es un callejón sin salida.
cámara|Miyuki tiene una cámara, pero no le gusta.
camarera|Si necesita algo, pídaselo a la camarera.
camello|Este camello es tan dócil que cualquiera puede montarlo.
campana|Entró y, en ese instante, la campana sonó.
cancelación|Él exigió la cancelación de la deuda.
cangrejo|Cuidado con las pinzas de ese cangrejo.
cansancio|Fue a trabajar a pesar de su cansancio.
cantidad|No deberías fumar tabaco en tanta cantidad.
cantina|Como en la cantina de la empresa.
capital|Kioto fue antiguamente la capital de Japón.
carácter|Filiberto no ha mostrado un carácter muy valiente.
caramelo|Las tiendas de abarrotes venden barras de caramelo.
carbón|El papel es blanco, el carbón es negro.
carnicería|La panadería está al lado de la carnicería.
carretera|La carretera sube en gran pendiente desde ahí.
carrito|Tom cargó el carrito para el equipaje.
cartero|Extraño que no haya venido el cartero todavía.
casa de campo|La casa de campo de Pierre es de piedra.
cascada|Una cascada de sudor comenzó a escurrir de mi cara.
casco|Es peligroso andar en moto sin casco.
castillo|El castillo está al otro lado del río.
catedral|Esta magnífica catedral es de la Edad Media.
causa|A causa de un accidente nos retrasamos dos horas.
ceja|Mi jefe me tiene entre ceja y ceja.
cementerio|Solía ​​caminar por el cementerio en mi juventud.
cerebro|Te lo explicaría, pero tu cerebro se reventaría.
cereza|Puede decorar este cóctel con una cereza o piña.
cerveza|Las botellas de cerveza están hechas de vidrio.
césped|El jardinero no deja que pisemos el césped.
cesta|Ella llevaba una cesta llena de flores.
cicatriz|La cicatriz de su mejilla ya apenas se ve.
ciencia|La paciencia es la madre de la ciencia.
científico|Él es científico a la vez que músico.
cima|En la cima de esa montaña había una torre.
cintura|Esos pantalones quedan un tanto apretados en la cintura.
circo|Los elefantes son la atracción principal del circo.
cirujano|Además de ser cirujano, era un célebre escritor.
cita|Él llegó a tiempo a la cita.
ciudadano|Él es un ciudadano británico pero vive en la India.
cliente|Él se fue a quedar a la casa de su cliente.
clima|El clima de Londres es distinto al de Tokio.
cocodrilo|No dejes que sus lágrimas de cocodrilo te engañen.
codo|Ella se hirió en el codo al caer.
col|El niño encontró dos mariquitas en la col.
colección|Este museo tiene una magnífica colección de arte moderno.
colegio|Ya había sonado la campana cuando llegué al colegio.
colina|Se esconde un bello valle tras esa colina.
collar|Mi mujer tiene un collar de oro bruto.
columna|Una columna de humo blanco se elevaba hacia el cielo.
comedia|Shakespeare escribía tanto tragedia como comedia.
comedor|Nuestra casa tiene siete habitaciones, incluyendo el comedor.
comentario|Su comentario fue totalmente fuera de lugar.
comerciante|El comerciante le envió un soborno al político.
comercio|Me gustaría entender como el comercio funciona.
comisaría|La policía se llevó al criminal a la comisaría.
comisión|La comisión investigadora está estudiando la causa del accidente.
compañía|La compañía ABC está otra vez en números rojos.
comparación|En comparación con este, ese es mucho mejor.
competencia|La suerte me ha favorecido en esta competencia.
comportamiento|El comportamiento de ella es digno de admiración.
competición|Por ganar la competición recibió un premio.
compromiso|No puedo aceptar la invitación porque tengo otro compromiso.
comunidad|Esta es la primera vaquita que funciona acá en la comunidad.
concierto|El concierto no fue nada del otro mundo.
conclusión|Llegué a la conclusión de que había sido engañado.
condición|La condición del paciente cambió para bien.
conductor|El conductor afortunadamente ha escapado de la muerte.
conferencia|No es necesario que asistamos a la conferencia.
confianza|Un persona gana en confianza cuando es halagada.
conflicto|El conflicto se originó por un simple malentendido.
congreso|El Congreso finalmente aprobó las propuestas de Wilson.
conjunto|Prueba que P es un conjunto parcialmente ordenado.
conocimiento|Él perdió el conocimiento a mitad de su discurso.
consecuencia|Esa calle fue parcialmente destruida como consecuencia del terremoto.
consejo|Si yo fuera tú, seguiría su consejo.
contacto|Quiero ponerme en contacto con él.
contaminación|Tenemos que tomar medidas para prevenir la contaminación atmosférica.
continente|África es un continente; Groenlandia no lo es.
contrario|Y sin embargo, también lo contrario es siempre verdadero.
contrato|Él contrató a una secretaria nueva.
control|La situación está más allá de mi control.
copa|Él bebió una copa de vino tinto.
copia|Compara la copia con el original.
cordero|Él es un lobo con piel de cordero.
cordillera|El Everest está en la cordillera del Himalaya.
coro|Mary canta en el coro de la iglesia.
correo|He perdido tu dirección de correo electrónico.
corriente|Como cocinero él se sale de lo corriente.
cortina|Ven, nos esconderemos detrás de la cortina.
cosecha|Las lluvias echaron a perder la cosecha.
costa|Pasamos el día libre en la costa.
costumbre|Esta costumbre se ha continuado desde la antigüedad.
crema|Necesito una crema para erupciones de la piel.
crimen|La guerra es un crimen contra la humanidad.
crisis|Habrá una crisis económica a finales de este año.
cristal|El cuenco de cristal se rompió en trozos diminutos.
cruz|Hay una cruz enorme sobre el Valle de los Caídos.
cuadra|La descripción en el periódico cuadra con él.
cualidad|El cometer errores es una cualidad humana.
cuarto|Ella fue a su cuarto a cambiarse de ropa.
cuenta bancaria|Usted debe abrir una cuenta bancaria para recibir el pago.
cuerda|El hombre ahogándose agarró fuerte la cuerda.
cuestión|La cuestión es dónde comprar ese libro.
cuidado|Por favor, ten más cuidado en el futuro.
culpa|Tu fracaso es culpa de Jim.
cultura|La cultura se transmite de generación en generación.
cuna|Esa ciudad es cuna de numerosas personas famosas.
cuota|Tuvo su cuota de suerte.
charla|Me gustaría tener una buena charla con ella.
cheque|En cuanto recibí el cheque, me fui al banco.
chuleta|Tengo una chuleta para poder comunicarme basicamente con turistas.
dama|Se decía que esa dama era una actriz.
daño|Él se cayó y se hizo daño en la pierna.
danza|Hay un libro de danza sobre el escritorio.
datos|Los datos no han sido compilados aún.
decano|Sin vacilar, el decano elige la sabiduría infinita.
decisión|Él tomó una decisión apresurada sobre ese asunto.
declaración|Traté de seguir el hilo a su declaración.
decoración|Todavía no sabemos cómo será la decoración de nuestro quincho.
derecho|Se le había dormido el pie derecho.
desarrollo|La luz artificial se desarrolló por medio de la electricidad.
desastre|Ellos se mantuvieron tranquilos ante el desastre.
descripción|Los testigos proporcionaron una descripción detallada del agresor.
descubrimiento|El descubrimiento de América de Colón fue accidental.
descuento|La cajera le hará el descuento.
deseo|Deseo poder ir a Japón.
desgracia|Por desgracia, no los puedo ayudar.
desierto|El desierto de China alberga a más personas que Japón.
despacho|Estábamos sorprendidos de verlo esta mañana en el despacho.
despedida|La fiesta de despedida será la próxima semana.
destino|Tome el tren con destino a Moncloa.
detalle|La semana que viene lo explicaré en detalle.
detergente|Precisamos de una botella más de detergente.
diario|El ejercicio diario es bueno para el cuerpo.
diccionario|Este es el diccionario que uso todos los días.
diferencia|No puedo explicar la diferencia entre esos dos.
dificultad|Llevé a cabo el plan sin ninguna dificultad.
dinero en efectivo|Me gustaría pagar con dinero en efectivo.
director|Tienes que actuar según te indique el director.
disco|Tuvimos problemas para entrar a la disco.
discusión|Sus comentarios mal intencionados enardecieron la discusión.
diseño|Este calefactor tiene un diseño muy bien pensado.
disgusto|Estaba muy a disgusto con aquella gente.
distancia|La distancia entre las estrellas se mide en años luz.
división|Un comandante tuvo que tomar el mando de la división.
documento|El documento cayó en manos del enemigo.
dominó|El dominó es mi juego de mesa favorito.
droga|Este perro está entrenado para olfatear la droga.
ducha|Mi hermana mayor se ducha todas las mañanas.
dueño|Él es el dueño legal de la empresa.
duda|No cabe duda de que ella era rica.
durazno|A Melissa le gusta la torta de durazno.
eco|Tus ojos reflejan el eco de mi voz.
economía|La huelga ha afectado a la economía nacional.
editorial|Esa editorial publicó todos sus artículos y libros.
educación|Creo que los exámenes están arruinando la educación.
efecto|Creo que esta medicina te hará efecto.
eficacia|No dude de la eficacia de este medicamento.
elefante|Por favor ahora no piense en un elefante rosa.
elemento|Tom está en su elemento cuando juega béisbol.
embajada|Esta es la Embajada de los Estados Unidos.
embarazo|El embarazo solo sucederá si el óvulo es fecundado.
emergencia|El gobierno norteamericano declaró el estado de emergencia.
emoción|La noticia de su llegada aumentó nuestra emoción.
empresa|Mi padre va a la empresa en bicicleta.
encomienda|La encomienda llegará el viernes o el sábado.
enemigo|Unieron sus fuerzas y lucharon contra el enemigo.
energía|La energía atómica puede utilizarse para fines pacíficos.
enfermedad|La vida es una enfermedad mortal sexualmente transmisible.
engaño|El niño que yo tenía por sincero me engañó.
ensayo|Para este ensayo se necesita un vacío perfecto.
entrega|Entrega tu tarea el lunes.
entrevista|Lo que dijo en su entrevista tiene sentido.
envase|El que yo quiero es el envase de dos kilos.
envío|Mi hermano me envió una carta la semana pasada.
equipaje|¿Puedes ayudarme a transportar este equipaje tan pesado?
equipo|A este equipo lo dirige un buen entrenador.
error|Alguien se ha puesto mis zapatos por error.
escándalo|Ese escándalo político fue destapado por dos periodistas.
escena|La policía acordonó la escena del crimen.
escenario|Nosotros nos detuvimos a observar el bello escenario.
escritor|Él es médico y también escritor de novelas.
escritorio|Este escritorio es un poco bajo para mí.
escultura|Esta escultura fue hecha en el siglo pasado.
espacio|No hay bastante espacio aquí para cuarenta personas.
especie|Un delfín es una especie de mamífero.
espectáculo|Es un espectáculo que no olvidará.
esperanza|Él perdió la esperanza y se suicidó tomando veneno.
espía|Él era sospechoso de ser un espía.
espina|Solo logré sacarme la espina con una pinza.
espíritu|Ella parece poseída por un espíritu maligno.
esquina|La casa de la esquina es la nuestra.
estación de autobuses|Se bajó en la siguiente estación de autobuses.
estado|Este es el libro que he estado buscando.
estanque|Ese estanque es muy poco profundo para nadar.
estatua|Ésta es una estatua a tamaño real.
estilo|Ahora disfruto de mi nuevo estilo de vida.
etapa|Estamos entrando a una etapa en la guerra.
euro|Un euro es uno punto cinco dólares.
evidencia|La evidencia nos convenció de su inocencia.
excepción|Haré una excepción sólo esta vez.
éxito|Sin tu ayuda yo no habría tenido éxito.
explicación|Puede ser que la explicación sea mucho más complicada.
exportación|Su compañía obtiene utilidades de la exportación de vehículos.
exposición|Hay una exposición de los dibujos de Picasso.
expresión|La expresión de su cara es fácil de entender.
extranjero|Él ha renunciado a viajar al extranjero.
fábrica|Esa fábrica comienza su producción el año próximo.
fachada|La fachada de la casa está pintada de blanco.
fallo|Él le disparó al pájaro, sin embargo falló.
fama|Él ansía con fuerza la fama.
faro|Nosotros vimos el brillo de un faro distante.
fase|Nuestro equipo abrirá la segunda fase del campeonato.
favor|Por favor, no llores.
fecha|Hemos decidido la fecha de la próxima reunión.
felicidad|La abundancia no siempre trae la felicidad.
feria|Jolanta B. compró queso francés en la feria.
festival|El festival llegó a su fin.
figura|Vi fugazmente su figura torciendo la esquina.
fila|Le seguimos en fila india hasta llegar a la cabaña.
filosofía|La ética es una rama de la filosofía.
final|Sí, pero no es necesario quedarse hasta el final.
firma|Me parece que alguien falsificó mi firma.
física|Las matemáticas son como la lógica de la física.
flecha|Un arco sin flecha no sirve de nada.
flota|La madera flota, pero el hierro se hunde.
fondo|Él conoce Nueva York a fondo.
forma|Me mantengo en forma trotando todas las mañanas.
fortuna|Fred dejó a su mujer una gran fortuna.
frontera|La nube radioactiva se paró en la frontera.
fuego|Él endureció el barro poniéndolo al fuego.
fuente|La energía solar es una nueva fuente de energía.
fuerza|Él ganó gracias a su fuerza de voluntad.
función|La función de búsqueda tiene muy pocas opciones.
furia|La furia de Tom se encendió repentinamente.
futuro|Nadie puede decir lo que pasará en el futuro.
galería|Hay una galería comercial en el subterráneo.
ganador|El ganador del concurso fue un paulista.
ganancia|Una pequeña ganancia es mejor que una gran pérdida.
gasolina|El coste de la gasolina sigue subiendo.
gasto|Sandra gastó el doble de dinero que yo.
gemelo|Siempre confundo a John con su hermano gemelo.
género|Cuando el libro fue escrito, generó mucha polémica.
geografía|Me gustan la geografía y la historia.
gerente|Mi tío es gerente de una empresa.
gesto|Este gesto vale más que mil palabras.
gigante|Exploraré los siete mares en una cubeta gigante.
gimnasio|Lo siento pero tengo que ir al gimnasio.
gira|Gira a la derecha en la siguiente esquina.
gobierno|El juicio salió en contra del gobierno.
golfo|El río Misisipi desemboca en el golfo de México.
golpe|Él entró en la habitación de golpe.
goma|¿Puedo usar tu goma de borrar? Creo que he perdido la mía.
gorra|Tom perdió su gorra y sentía que tenía que comprarse una nueva.
gota|Es la gota que colma el vaso.
grado|El grado de dureza del diamante es diez.
gráfico|El gráfico de una función afín es una recta.
grano|El centeno fue llamado el grano de la pobreza.
gripe|Mi madre pilló la gripe la semana pasada.
grito|John gritó "he perdido la cartera".
guerra|Tras la guerra, Gran Bretaña tenía numerosas colonias.
guía|Desgraciadamente el guía se equivocó de calle.
guisante|Hay un guisante en mi fosa nasal derecha.
gusto|Me gustó tu idea y la adopté.
habitante|¿Quién eres tú habitante de este diminuto cadáver estelar?
habla|Ella no habla solamente inglés, también habla francés.
harina|Él compró un montón de harina y de aceite.
helicóptero|El gobierno transportó suministros a la isla por helicóptero.
herencia|¡Yo no voy a renunciar a mi herencia!
herida|Ella prestó cuidados a su herida.
herramienta|Las bicicletas son una herramienta para la sostenibilidad urbana.
hierro|El que a hierro mata a hierro muere.
higiene|Es importante tener buena higiene oral.
hilo|La vida del paciente pende de un hilo.
hogar|Él no tiene un hogar donde vivir.
hombro|Él me dio una palmada en el hombro.
hongo|Este hongo es importante en la industria farmacéutica.
honor|Ella es un honor para nuestra escuela.
horario|Cualquier horario después de las seis está bien.
horizonte|El sol se alzó sobre el horizonte.
hormiga|Mi hijo se comió una hormiga y lo llevé al veterinario.
horno|Ella cocinó pan y bizcochuelos en el horno.
hoyo|Él llenó el hoyo en la pared.
hueco|Cuando tengas un hueco ven a verme.
huelga|Los trabajadores de esa empresa han determinado huelga.
huella|El asesino no dejó ningún tipo de huella.
hueso|Él tuvo un accidente y se fracturó un hueso.
humo|Empezó a salir humo de la chimenea.
idioma|El inglés se ha convertido en un idioma internacional.
igualdad|Las mujeres exigen igualdad de oportunidades con los hombres.
ilusión|Me hace mucha ilusión que vengas a verme.
imagen|La compañía está tratando de mejorar su imagen.
imaginación|La imaginación afecta a todos los aspectos de nuestra vida.
impuesto|El trabajo es un oneroso impuesto a mi salud.
incendio|Esa casa se quemó por completo en un incendio.
inconveniente|No tiene inconveniente en que salgamos.
industria|Me gustaría conocer el funcionamiento de una industria.
infancia|Los buenos hábitos deben adquirirse en la infancia.
información|La información que me diste no me es de ayuda.
informe|Yo dudo de la veracidad de ese informe.
ingeniero|El ingeniero nos dijo cómo usar la máquina.
inicio|La procesión tendrá inicio en la plaza central.
inmigrante|El inmigrante al fin encontró su hogar.
invitación|Decliné su invitación a cenar.
isla|La isla estaba envuelta en una espesa niebla.
jabón|Ellos se lavan las manos con jabón.
jamón|Un sándwich sin jamón no es un sándwich.
jarra|Hay muy poco café en la jarra.
jaula|El niño liberó al ave de la jaula.
jefe|Hice ese trabajo bajo las órdenes de mi jefe.
jinete|La yegua alazana relinchaba encabritada mientras intentaba deshacerse del jinete.
jornada|El verano pasado trabajaba media jornada en una granja.
joya|Compara esta joya auténtica con aquella imitación.
juez|El juez le sentenció a cinco años de cárcel.
jugador|Mi sueño es ser jugador de béisbol.
junta|Por eso no se presentó a la junta.
justicia|La justicia es cómo el amor se ve en público.
juventud|Mi padre debió ser buen mozo en su juventud.
laboratorio|Está llevando a cabo experimentos en su laboratorio.
ladrón|El ladrón encerró al niño en el armario.
lago|El lago Biwa apareció ante nuestra vista.
lágrima|Una lágrima rodaba en su mejilla.
lana|Escocia es famosa por sus tejidos de lana.
lástima|Es una lástima que el profesor deje nuestra escuela.
lectura|No hables en la sala de lectura.
legumbre|Esa legumbre necesita fuego fuerte.
lejía|Usé demasiada lejía e hice un agujero en mi camisa.
lenguaje|El lenguaje cambia igual que las personas.
leña|Es fácil hacer leña del roble caído.
león|El león es el rey de la selva.
liberación|Mandela fue líder del Frente de Liberación.
libertad|La esencia de las matemáticas es la libertad.
librería|Ella está comprando libros en la librería.
licencia|Es necesario tener una licencia para manejar un coche.
líder|El líder pidió a sus tropas que retrocediesen.
liga|La gravedad liga los planetas al Sol.
límite|La paciencia de ellos estaba al límite.
limón|Ella exprimió un limón para el té.
línea|Trazó una línea recta con su lápiz.
lino|El mono, aunque de lino se vista mono se queda.
línea aérea|A la oficina de la línea aérea.
literatura|Él se siente cómodo en la literatura inglesa moderna.
litro|Un litro de agua no dará para mucho.
llanura|El río serpentea a través de la llanura.
llegada|Keiko me informó la llegada de su vuelo.
lobo|Un lobo no muerde a otro lobo.
loción|Necesito loción para las quemaduras del sol.
lodo|El niño regresó con la cara cubierta de lodo.
lógica|No hay mucha lógica en lo que dices.
lona|Él pasó su cepillo por toda la lona.
lote|Ese lote de productos se echó a perder.
lucha|Muchos soldados sufrieron terribles heridas en la lucha.
madera|El papel se hace de la madera.
madrugada|Nos levantamos a las cuatro de la madrugada.
maíz|Tenemos avena y maíz para el desayuno.
malla|La media de malla que me compraste no me queda bien, me está demasiado holgada.
mancha|La mancha desapareció después de que lavásemos la camisa.
manga|Él no hace otra cosa sino leer manga.
manta|Pida otra manta si hace frío esta noche.
mantel|Ella extendió un mantel muy bonito sobre la mesa.
mantequilla|No comí más que pan y mantequilla.
máquina|El mecanismo de esta máquina es complicado.
maratón|Él la cronometró a ella en la maratón.
marca|"¿Qué marca es tu coche?" "Es un Ford."
marco|La multitud chilló cuando él marcó un gol.
margen|Dejamos un margen de error en nuestras estimaciones.
mármol|Sus manos se sentían tan frías como el mármol.
martillo|Ella le pegó con un martillo.
máscara|El policía lleva puesta una máscara de gas.
mascota|Ese chico excavó una tumba para su mascota muerta.
matemáticas|La esencia de la libertad son las matemáticas.
materia|La materia cambia de forma según la temperatura.
matrícula|No me pude fijar en la matrícula.
mayoría|Los estudiantes son formales en su mayoría.
mecánico|El mecánico dijo que la reparación no tomaría mucho.
medida|Hay una medida para cada cosa.
mediodía|El tren debería llegar a la estación antes del mediodía.
mejilla|Ella besó a su padre en la mejilla.
melón|La mitad del melón había sido comida.
memoria|Si mi memoria es correcta, ellos son primos.
mensaje|Hágame el favor de tomar un mensaje.
mente|No soy un artista. Nunca tuve mente para ello.
mentira|La mentira se extendió por todo el país.
mercancía|Vi a alguien robar la mercancía.
merienda|Vamos a hacer una pausa para la merienda.
método|Esto no es un método, es una provocación.
mezcla|El aire es una mezcla de gases.
miedo|Mi padre no conduce por miedo a los accidentes.
miembro|Me hice miembro del club hace diez años.
militar|Birmania es gobernado por una dictadura militar.
millón|Él gana medio millón de yenes al mes.
mineral|Estas piedras azules son mineral de cobre.
mirada|Él alzó la mirada hacia el cielo nocturno.
misa|Mi abuelo va a misa todos los domingos.
misión|La misión de los soldados era destruir el puente.
misterio|Es aún un misterio el quién escribió la carta.
mitad|Él tuvo un accidente en mitad del trabajo.
mochila|Mi mochila es muy vieja. Debo comprar una nueva.
moda|El año próximo estarán los sombreros de moda.
modelo|Este es un antiguo modelo de reloj americano.
modo|Él es en cierto modo un genio.
molde|Un encofrado es un molde para el cemento.
molino|Había un molino de agua debajo de la presa.
moneda|Ella se agachó y recogió la moneda.
mono|¡Eh, mira! ¡Un mono de tres cabezas!
monstruo|Se creía que un monstruo vivía en la cueva.
monte|El año pasado escalamos el monte Fuji.
monto|Me sonrió y se montó en el tren.
monumento|Van a echar ese monumento por tierra.
mosca|Una mosca puede andar por el techo.
mostrador|El dinero del mostrador no es mío.
motivo|¡No renuncies nunca a tu intimidad por ningún motivo!
motor|El motor del coche se averió en marcha.
móvil|"¿Has visto mi móvil?" "Está sobre la mesa."
muchacho|El maestro dejó al muchacho irse a su casa.
muchedumbre|La perdí de vista en la muchedumbre.
muelle|Los barcos atracaban en el muelle al atardecer.
muestra|Eso sólo muestra que no eres un robot.
muñeca|Mamá compró una bonita muñeca para ella.
muñeco|Este es el muñeco que fabricó ella misma.
muro|Ese muro está pintado de verde.
músculo|El gato no movió ni un músculo.
muslo|Llevaba una falda corta que mostraba todo el muslo.
nación|Era una guerra que, en realidad, ninguna nación quería.
nadador|Su padre era un buen nadador cuando era joven.
nata|Un café con azúcar y nata, por favor.
natación|John está apuntado al club de natación.
navegación|La navegación en el río queda prohibida.
navidad|Yo también le hice un pequeño regalo de Navidad el otro día.
necesidad|Parece que no hay ninguna necesidad de ir.
negocio|Al jubilarse su padre, él heredó el negocio.
nervio|Me había quitado el nervio de mi diente.
nido|Encontramos un nido de colibrí en el porche.
niebla|El aeropuerto está cerrado a causa de la niebla.
niñez|Este parque me recuerda de mi niñez.
nivel|Las estadísticas indican que nuestro nivel de vida ha ascendido.
norma|Tiene como norma dar un paseo cada mañana.
noticia|El vecindario entero se sorprendió por la noticia.
novela|Su novela es incomprensible para mí.
nudo|Lo atas con un nudo y ya está.
nutrición|El agua juega un papel muy importante en la nutrición.
oasis|Este jardín es un oasis de relajación.
objeto|Mi papá objetó a que yo viajara solo.
obra|Su última obra tuvo un gran éxito.
obrero|El obrero está cargando arena con una pala.
ocasión|Juguemos de nuevo al ajedrez en otra ocasión.
ocio|Tom tiene mucho tiempo de ocio.
oficio|Todavía no tiene experiencia en el oficio.
oferta|Voy a hacerle una oferta que no podrá rechazar.
oficial|El oficial a cargo me dejó entrar.
oficina de correos|El banco queda junto a la oficina de correos.
oído|Hable en voz alta, por favor. No le he oído.
olfato|Un perro tiene un agudo sentido del olfato.
olivo|El árbol de los cabilios es el olivo.
olor|El olor de macarrones con queso me da náuseas.
olvido|Lo siento, se me olvidó hacer los deberes.
olla|La olla a presión es comodísima de verdad.
operación|Mi padre se ha sentido bien desde la operación.
opinión|Creo que ellos son de nuestra misma opinión.
oportunidad|Todo el mundo se merece una segunda oportunidad.
oración|No soy una oración. Deberían borrarme de Tatoeba.
orden|Leímos ese libro por orden.
ordenador|El módem iba integrado en el ordenador.
organización|ONU quiere decir Organización de las Naciones Unidas.
orgullo|La actitud de ella es un signo de orgullo.
origen|Él volvió a su país de origen.
orilla|Fui a la orilla cerca de aquí.
oro|Hay rumores de que encontraron oro en ese valle.
orquesta|Este es el quinto concierto de esta orquesta.
oscuridad|Él estaba buscando algo en la oscuridad.
oso|Benjamín disparó a un oso con un rifle.
ovillo|Tiré del hilo, saqué el ovillo.
pabellón|Tom está en el pabellón de la muerte.
paciencia|Tenga paciencia por uno o dos días más.
pacto|Los químicos han hecho un pacto.
paella|Mi plato español preferido es la paella.
pago|Normalmente pago con tarjeta de crédito en lugar de efectivo.
paisaje|Con estos árboles no se ve el paisaje.
página|Hágame tres copias de cada página, por favor.
pala|Él cavó un agujero con la pala.
palacio|Esas ruinas fueron un palacio espléndido una vez.
paleta|¡No te apoyes en la paleta del ventilador!
palillo|Es mala educación picarle a alguien con un palillo chino.
palma|Yo estuve en un hotel en Palma de Mallorca.
palmera|Tom está plantando una palmera en su patio.
palo|Había una bandera en lo más alto del palo.
paloma|Esta paloma voló de San Francisco a Nueva York.
panal|Tengo que cambiar el pañal del bebé.
pantalla|Las palabras aparecerían en la pantalla de su computador.
pantano|El pantano está muy profundo en esa zona.
pantera|El pelo de una pantera está lleno de manchas.
pañuelo|Nunca hasta ahora he regalado un pañuelo de Hermes a nadie.
papelería|En esta ciudad sólo hay una papelería.
paquete|Quiero que envíes este paquete ya.
paraíso|Esa isla es un paraíso para los niños.
parada|Ellos bajaron en la siguiente parada de autobús.
pareja|Mi madre trató de reconciliar a la pareja.
párrafo|Johnny, por favor lee el penúltimo párrafo.
parte|"Eso es muy amable de tu parte", respondió Willie.
participante|Ningún otro participante ha conseguido un logro tan remarcable.
partido|Aplazamos el partido de béisbol por dos días.
pasado|Fuimos a Londres el año pasado.
pasajero|Un pasajero clandestino fue descubierto en el avión.
pasaporte|Para entrar en otro país es necesario el pasaporte.
paseo|Paseo todos los días, excepto cuando llueve.
pasillo|Deja tu sombrero y abrigo en el pasillo.
paso|Esa idea ni se me pasó por la cabeza.
pata|Él siempre mete la pata después de beber.
patria|Daba su vida por la patria.
pavo|Un pavo es un poco más grande que un pollo.
peatón|Un policía estaba observando a un peatón sospechoso.
pecado|Ella no está consciente de su pecado.
pecho|Sé nadar de pecho, pero no de espalda.
pedido|Hice un pedido de libros a Amazon.com.
peinado|Mary y su hermana tienen un peinado similar.
peine|El que no tiene cabello, no necesita peine.
peligro|Y así fue como se salvó del peligro.
peluquería|Me cortaron el pelo en la peluquería.
pena|Merece la pena leer aquel libro.
pendiente|Mi tía me regaló el pendiente que llevo puesto.
península|El clima húmedo es característico de la península.
pensamiento|René Descartes es el padre del pensamiento analítico.
pensión|Solo me queda jubilarme y cobrar mi pensión.
pera|Ésta es la mejor pera que he comido.
percepción|La percepción de la realidad es subjetiva.
pérdida|Es una pérdida de tiempo y de dinero.
perejil|Esta sopa contiene zanahorias, cebollas, perejil, apio y patatas.
pereza|El triunfo no es fruto de la pereza.
perfume|El aroma del perfume verdaderamente me embriagó.
periódico|Supe que lo habían asesinado por el periódico.
periodista|El periodista rentó un departamento que es muy caro.
perla|¡Nunca he visto una perla de semejante magnitud!
permiso|No dejan entrar a nadie sin permiso especial.
personalidad|Hay muchas cosas que no sabes sobre mi personalidad.
pesadilla|No era más que una pesadilla.
pescador|El pescador captura el pescado. El pescadero lo vende.
peso|Él ha estado aumentando de peso últimamente.
petróleo|Japón importa una gran cantidad de petróleo.
picante|A él le gustaba la comida picante.
piel|Los jabones aromáticos solían provocarle picor en la piel.
pieza|No es una pieza grande, pero es bella.
pila|En primer lugar escriba su nombre de pila.
pimienta|Pásame la sal y la pimienta, por favor.
pino|La panadería está en la calle Pino.
pintura|Mi hermano menor está dotado para la pintura.
pinza|Se les va la pinza.
piscina|Ese hotel tiene piscina, pista de tenis, etc.
pista|Él encontró una pista para resolver el misterioso caso.
placer|El próximo viaje será de placer, no de trabajo.
plan|Él explicó el objetivo principal de ese plan.
planeta|Cuando yo tenía tu edad, Plutón era un planeta.
plantilla|Quisiera agradecer a la plantilla de ambas organizaciones por el trabajo realizado.
plástico|Ninguna de las flores es de plástico.
plata|El cobre y la plata son dos metales.
plazo|A largo plazo, tendrás que practicar más.
pluma|Esta es la pluma que se me perdió ayer.
población|La población de Suecia está en incremento.
pobreza|Le da pena la pobreza de su padre.
poema|Todos en la clase aprendieron el poema de memoria.
poesía|Su poesía no se traduce al japonés.
política|La ley y la política son dos cosas diferentes.
polvo|Probablemente eres alérgica al polen o al polvo.
pómulo|Deseo un masaje en los pómulos.
punto|Cuando sonó el teléfono estaba a punto de salir.
portada|Shawn Mendes apareció en portada de la revista.
portal|Este es un portal hacia un mundo paralelo.
portátil|Es práctico tener una computadora portátil.
portero|Iker Casillas es el mejor portero del mundo.
porvenir|No seas tan pesimista sobre el porvenir.
posición|Hay trescientos solicitantes para una sola posición.
potro|El potro ha nacido con una salud excelente.
prado|Las vacas están comiendo hierba en el prado.
prenda|Esta prenda debe ser lavada a mano.
preocupación|La seguridad laboral se convirtió en una preocupación importante.
preparación|Nosotros fracasamos por la falta de preparación.
presa|Ella se abrazó a él presa del terror.
presencia|Yo no era consciente de su presencia.
presente|Alabamos el pasado, pero vivimos el presente.
presidente|El presidente abandonó esa idea por no ser realista.
princesa|La princesa era de una belleza indescriptible.
principio|El proyecto era un fracaso desde el principio.
prisa|Date prisa. Si no vas a llegar tarde.
prisión|Dos hombres fueron liberados de la prisión.
privacidad|No debes invadir la privacidad de otros.
probabilidad|La probabilidad de que eso suceda es mínima.
problema|Hay un problema que no ves.
procedimiento|Ahorrarán tiempo si ustedes adoptan este nuevo procedimiento.
proceso|Estamos en el proceso de remodelar nuestra cocina.
producción|La producción se ha incrementado de forma notable.
producto|Nos gustaría distribuir su producto en Japón.
profesión|Él aprendió su profesión de banquero en Londres.
progreso|Hicimos un gran progreso el día de hoy.
promedio|En promedio yo duermo seis horas al día.
promesa|No rompas la promesa que hiciste con él.
pronóstico|Inesperadamente, el pronóstico del tiempo se cumplió ayer.
prueba|Un rumor no siempre prueba un hecho.
publicidad|¡Scott, prepara el presupuesto de la publicidad ahora mismo!
puerto|Muéstrame en qué parte del mapa está Puerto Rico.
puesto|Ella entró en la habitación con un sombrero puesto.
pulmón|Mi padre ha muerto de cáncer de pulmón.
pulso|Me pregunto qué pasará si pulso este botón.
punta|Lo tengo en la punta de la lengua.
pupila|Tom tenía unas grandes pupilas azules.
quiosco|Voy al quiosco, a por el periódico.
ración|Una ración grande de patatas fritas, por favor.
radiador|El radiador de mi habitación no calienta mucho.
radio|Llevaré esta radio a reparar mañana.
raíz|El dinero es la raíz de todos los males.
rama|El álgebra es una rama de las matemáticas.
ramo|Le regalo este ramo a mi amiga.
rana|Diseccionamos una rana para examinar sus órganos internos.
rancho|Mi padre tiene un rancho y cría ganado y caballos.
rapidez|Mi hermano mayor terminó su tarea con gran rapidez.
ratón|El gato estaba jugando con un ratón vivo.
rayo|Ayer la casa fue golpeada por un rayo.
raza|Por mi raza hablará el espíritu.
reacción|Para toda acción hay una reacción opuesta e igual.
realidad|En realidad él no era un completo desconocido.
rebelde|Me gustó mucho "Rebelde sin causa".
recado|Ella ha salido a un recado.
recibo|Di por sentado que me darían un recibo.
recuerdo|Es usted muy amable de haberme traído un recuerdo.
red|Los cazadores capturaron el animal salvaje con una firme red de cuerda.
reducción|Ellos reclaman una reducción de su horario laboral.
referencia|El calendario gregoriano tiene como referencia el nacimiento de Cristo.
región|La región es relativamente rica en recursos minerales.
regreso|Aquí está mi boleto de regreso.
reina|La Reina visitará China el año que viene.
relación|Ella tiene alguna relación con ese grupo.
relámpago|Él terminó tan rápido como el relámpago.
relato|El relato de ella no puede ser verdad.
relojero|El operario trabajaba con una minuciosidad propia de relojero.
remedio|Por cierto, mi inglés no tiene remedio en absoluto.
remo|Rómulo y Remo fueron amamantados por una loba.
rendimiento|Yo estaba encantado con el rendimiento del grupo.
reparación|La casa de Cookie está en reparación.
repaso|Hicimos un escueto repaso de los problemas existentes.
repetición|La repetición es la madre de la memoria.
reportero|Es un reportero de la revista Time.
representante|Él trabaja como representante sindical en ese comité.
reserva|Nosotros nos encargamos de reconfirmar su reserva.
resfriado|Mi madre ha pillado un terrible resfriado.
residencia|Pronto te acostumbrarás a vivir en una residencia.
resistencia|El colágeno le da resistencia a la piel.
respeto|No se tolerarán comentarios que falten al respeto.
respiración|No puede matarse conteniendo su respiración.
respuesta|Noté que la respuesta de ella estaba equivocada.
resultado|Como resultado, él se convirtió en un gran comerciante.
resumen|Ella leyó el resumen de "Guerra y paz".
retiro|Él no tenía nada que decir, así que se retiró.
reunión|Robert nunca se ha retrasado a una reunión.
revelación|La revelación sorprendió a sus seres queridos.
revolución|Él jugó un papel activo en la revolución.
rey|El león es el rey de los animales.
riesgo|Él corrió un gran riesgo en la jungla.
rinoceronte|Es la osamenta de un rinoceronte lanudo.
riqueza|Los niños son la riqueza de los pobres.
risa|Sus bromas nos hacían partirnos de risa.
ritmo|Me gusta el ritmo lento de esa canción.
rito|Este rito es parte de su religión.
rival|Ann no tiene rival en el tenis.
robo|Le enviaron a la cárcel por el robo.
roca|Él se golpeó la cabeza con una roca.
rodilla|Él se raspó la rodilla en una caída.
rollo|Sin embargo es un rollo ordenar la habitación.
rompecabezas|No puedo terminar esta parte del rompecabezas.
rostro|Yo recuerdo tu rostro pero no recuerdo tu nombre.
rueda|No se sabe quién inventó la rueda.
ruina|Tras el huracán, su casa era una ruina.
rumbo|El avión está a punto de despegar rumbo a París.
rumor|Ese es un rumor totalmente infundado.
ruta|Todavía están removiendo la nieve de la ruta.
sábana|La sábana está sobre la cama.
saco|John sacó una llave de su bolsillo.
salario|Él siempre está quejándose de su bajo salario.
costar|El coste de la vida ha aumentado drásticamente.
recoger|Su madre vino para recogerlo en coche.
chocolate|¡Ni siquiera pienses en comerte mi chocolate!
dibujo|Él es el hombre que hizo este dibujo.
estudio|Él estudió muy duro, pero suspendió el examen.
inglés|Mi mamá no habla muy bien inglés.
lado|Estás a mi lado, ahora todo está bien.
lugar|¿Por qué no vas en mi lugar?
momento|No cuelgue y espere un momento, por favor.
pasta|Él exprimió la pasta de dientes del tubo.
patio|Encontramos un pobre gatito en el patio.
salchicha|Sí, una salchicha frita con choucroute, por favor.
salida|No entres ahí, es un callejón sin salida.
salto|Al escuchar la noticia, saltó de su silla.
saludo|La Sra. Parker le saludó con una sonrisa.
salvavidas|El salvavidas siempre está listo para ayudar a los otros.
sangre|Hizo que la sangre me hirviera al oír eso.
sartén|¡No toques la sartén!, está muy caliente.
sastre|Ese sastre usa siempre muy buenos géneros.
secador|Ella me explicó cómo usar el secador de pelo.
secretario|Su secretario negó haber dejado escapar la información.
sector|Las manzanas son producidas en este sector.
seda|He tejido este vestido con hilo de seda.
selva|El león es el rey de la selva.
semilla|La semilla de la revolución es la represión.
sensación|-¿Qué clase de sensación? -le preguntó la dependienta.
sentido|Una vida sin amor no tiene ningún sentido.
sentimiento|Un sentimiento desagradable nunca puede ser bueno.
señal|Espere la señal verde antes de empezar a atravesar.
sepultura|Busca el saber de la cuna a la sepultura.
serie|Una serie de explosiones dejó el laboratorio en ruinas.
serpiente|Ella dio media vuelta cuando vio la serpiente.
servicio|¿Están incluidos la propina y el servicio?
servidor|¿Cuál es tu servidor de email favorito?
sesión|A Tatoeba le falta el botón de cerrar sesión.
seta|La seta crece cerca del árbol mojado.
siglo|A cien años se le llama siglo.
significado|No comprendo el significado exacto de esa frase.
signo|La actitud de ella es un signo de orgullo.
sillón|"¿Dónde está la abuela?" "Durmiendo en el sillón."
símbolo|Ese símbolo indica que la respuesta es exacta.
simpatía|Siento una profunda simpatía por ti.
síntoma|Llegar a tiempo es síntoma de una vida aburrida.
sirena|Según la leyenda fue una sirena.
sistema|Esa empresa ha adquirido un nuevo sistema informático.
situación|No sé cómo está la situación de eso.
sociedad|El odio es un cáncer en la sociedad.
socorro|¡Socorro! ¡Mi teléfono es más listo que yo!
soldado|La deserción de un soldado puede costarle la vida.
solución|Si no hay solución, entonces no hay problema.
sombra|Se sentaron a la sombra de un árbol.
sospecha|La policía sospecha que él robó el banco.
sótano|El arpa vieja estaba guardada en el sótano.
suavidad|En esa peluquería peinan con el cepillo con mucha suavidad.
sueldo|El sueldo de este mes fue alto.
suerte|Tuve la suerte de encontrar un buen trabajo.
sujeto|Esta oración tiene un predicado pero ningún sujeto.
suma|Tu plan requiere una gran suma de dinero.
superficie|La superficie del objeto es bastante áspera.
suplemento|Hay un suplemento de veinticinco euros para el AVE.
susto|¡Qué susto me llevé cuando abrí la puerta!
tabaco|El médico me dijo que dejara el tabaco.
tabla|Él memorizó la tabla periódica sólo por diversión.
tablero|Jugamos ajedrez con un tablero de damas.
talento|Él tiene un tremendo talento como artista.
talla|¿Tiene esto en una talla más grande?
taller|¡Necesito estos zapatos en la talla diez, por favor!
tapa|No tenemos tapa para una caja tan grande.
tarifa|Antes de bajar del taxi, se paga la tarifa.
tecla|No puedo poner la tecla "K" en mi teclado.
teclado|¿Oh? Puedes escribir sin mirar el teclado. ¡Qué guay!
tecnología|¿Cuál es la ventaja de esta tecnología?
tejado|Aquella casa del tejado rojo es la de Tom.
tejido|El tejido muscular consta de innumerables células.
tela|Estos pantalones están hechos de tela duradera.
tema|Discutir sobre ese tema no sirve de nada.
temor|En su cara aparecieron el temor y la preocupación.
temperatura|La materia cambia de forma según la temperatura.
templo|Solía haber un árbol alto junto al templo.
temporada|La temporada de calor es muy corta aquí.
teoría|Creo que tengo una teoría sobre eso.
terapia|No necesito ir a terapia.
terraza|¿Podemos tener una mesa en la terraza?
terremoto|No hay nada tan terrible como un terremoto.
terreno|Ese terreno se heredó del padre al hijo.
tesoro|Este balón es el tesoro de ese niño.
testigo|El tribunal probó que el testigo cometió perjurio.
tijera|Él agarra la tijera de una manera extraña.
tinta|No creo que salgan estas manchas de tinta.
tipo|¿Quién compra este tipo de arte?
tira|Mi madre se tira todo el día limpiando.
título|Él tiene el título de médico.
tobillo|Yo me resbalé y me torcí el tobillo.
tocino|No arrojes tocino a las ostras.
tomillo|El olor del tomillo invadía la habitación.
tono|–Necesito algo de dinero –dijo Dima con tono avergonzado.
tormenta|Él no pudo salir debido a una terrible tormenta.
tornado|La casa de Tom fue destruida por un tornado.
torneo|Ese atleta ganó el torneo tres veces seguidas.
torre|En la cima de esa montaña había una torre.
torta|El hombre tiene menos torta que su hijo.
trabajador|Sin ser trabajador, no se puede tener éxito.
tradición|Es una tradición estadounidense pedir un deseo por tu cumpleaños.
traducción|Compare una vez más la traducción y el original.
tráfico|A esta hora hay un tráfico increíble.
tramo|El último tramo de nuestro viaje será el más difícil.
tranquilidad|Me gusta escribir en un sitio donde tenga tranquilidad.
tranvía|El tranvía se descarriló y mató cuatro personas.
trapo|Mayuko le pasó el trapo a la mesa.
trato|Él es un amigo y lo trato como tal.
trayecto|Lo escuché por la radio en el trayecto.
tribu|Estos hombres son las personas más sabias de la tribu.
trigo|Los fideos suelen estar hechos de trigo.
tristeza|"¡Pero mamá!" dijo la esposa derramando lágrimas de tristeza.
triunfo|Ella triunfó como cantante y se hizo famosa.
trozo|Ella quería un trozo de tarta pero ya no quedaba más.
tubería|La vieja tubería de acero estaba llena de óxido.
tubo|Exprimió la pasta de dientes del tubo dentífrico.
tuerca|Antes de atornillar la tuerca, mete una arandela.
tumba|He visitado la tumba de mi padre.
túnel|El tren fue a través del túnel.
turno|Era mi turno para limpiar la habitación.
vacaciones|Pasé días sin hacer nada en las vacaciones.
vacuna|La experiencia es la mejor vacuna contra el prejuicio.
valle|Se esconde un bello valle tras esa colina.
valor|Él no tiene valor para contar la verdad.
vapor|Los trenes de vapor fueron sustituidos por trenes eléctricos.
variedad|Esa tienda vende una gran variedad de productos.
vegetal|La célula vegetal contiene un mayor porcentaje de carbohidratos que la célula animal.
vehículo|El vehículo se descompuso camino al aeropuerto.
vela|Cuando sopló el viento, la vela se apagó.
velocidad|El hombre condujo su automóvil a una velocidad uniforme.
vena|La sangre fluyó de la vena cortada.
venta|Estos artículos no están en venta.
ventaja|Tras seis juegos, Sampras llevaba ventaja a su rival.
verdad|"A decir verdad, tengo vértigo." "¡Eres un cobarde!"
verja|Ya me encargo yo de cerrar la verja.
vestuario|En el vestuario, lo único que decíamos era: ¡genial!
veterinario|Tengo que llevar al gato al veterinario hoy.
vía|Él fue a Londres vía París.
viajero|Un viajero me paró para preguntarme el camino.
videojuego|Este nuevo videojuego me costó un riñón.
violín|A Einstein le gustaba tocar el violín.
virtud|La virtud sólo puede florecer entre iguales.
visado|No necesitamos un visado para ir a Francia.
vista|Él se enamoró de ella a primera vista.
vitamina|La palta es rica en vitamina E.
vivienda|Mucha gente perdió su vivienda a consecuencia del terremoto.
vuelo|Es un vuelo directo de Tokio a Londres.
vuelta|Debes estar de vuelta el domingo a más tardar.
zanahoria|La liebre se robó una zanahoria del jardín.
zapatilla|Es la zapatilla más cara que haya visto.
zorro|Un zorro atrapado es más peligroso que un chacal.
agradable|Es muy agradable cruzar el océano en buque.
amargo|El té sabe muy amargo y no está bueno.
amplio|El supermercado tiene un amplio surtido de frutas.
apasionado|¿Acaso siempre eres tan apasionado como un volcán?
atrevido|Nunca me he atrevido a hablar con ella.
avaro|El jefe de Frank es extremadamente avaro.
bello|La Tierra es un bello planeta.
blando|Se está volviendo blando ahora que es mayor.
brillante|El Sol es la estrella más brillante.
caluroso|El año pasado fue abril el mes más caluroso.
cariñoso|Siempre ha sido muy cariñoso con sus cuñados.
casual|Por favor, ven con un vestido casual.
celoso|No deberías estar celoso del éxito de otros.
cierto|Eso no es cierto, lo diga quien lo diga.
complicado|El mecanismo de esta máquina es complicado.
comprensivo|Es probable que Tom sea comprensivo.
conocido|Su nombre es conocido en todo el país.
consciente|Él no fue consciente de su propio error.
cuidadoso|Él es un tanto más cuidadoso que yo.
curioso|Hoy he leído un texto muy curioso.
delicioso|Dígale al chef que estaba delicioso, por favor.
desconfiado|Tal vez yo no debería ser tan desconfiado.
descuidado|Fue descuidado por su parte dejar la puerta abierta.
digno|El comportamiento de ella es digno de admiración.
educado|Él fue educado por su tío.
especial|No dejan entrar a nadie sin permiso especial.
estricto|El maestro es estricto con sus alumnos.
excelente|Su supervisor le dio una excelente recomendación.
extraño|Es extraño que él perdiera el partido.
famoso|Picasso es un artista famoso que todos conocen.
fantástico|Vimos a Mac realizar un fantástico disparo.
favorito|Lo animé con su plato favorito.
fiel|Siempre le fue fiel a su mujer.
flexible|Mi cuerpo no es tan flexible como antes.
formidable|Él es un hombre de una individualidad formidable.
frecuente|El iridio es un metal frecuente en algunos meteoritos.
generoso|Él se muestra siempre generoso con los pobres.
genial|Al final se me ocurrió una idea genial.
gratis|Los jueves por la noche es gratis la cerveza.
grave|La situación es cada vez más grave.
grueso|Ese libro es grueso, pero no muy caro.
habitual|Como es habitual, él no apareció a su hora.
hermoso|¿Dónde está el lugar más hermoso del mundo?
honesto|Me siento orgulloso de que él sea honesto.
húmedo|El tiempo es caluroso. Y bastante húmedo.
importante|No es importante que él venga o no.
imposible|Es imposible que él llegue a ser médico.
increíble|¡Qué increíble que tu madre hable seis idiomas!
independiente|No deberías mimarla tanto. Necesita aprender a ser independiente.
inútil|Él intentó dejar el tabaco, pero fue inútil.
justo|Justo al colgar el teléfono, volvió a sonar.
lamentable|Es lamentable que no fuera elegido capitán del equipo.
ligero|Vas a resfriarte con ese vestido tan ligero.
maravilloso|Mi madre me hizo un vestido maravilloso.
molesto|Mis padres siguen discutiendo por estupideces. ¡Es tan molesto!
negativo|La helada tuvo un efecto negativo sobre los cultivos.
nervioso|Me pongo nervioso cuando hablo ante una gran audiencia.
normal|¡Deja de mirarme como una persona "normal"!
paciente|El paciente está recuperándose de su enfermedad.
perezoso|Él no es un estudiante tan perezoso como piensas.
poderoso|Efectivamente el coche es pequeño, pero poderoso.
positivo|Mira el lado positivo de las cosas.
preferido|El fútbol es mi deporte preferido.
preocupado|Estoy preocupado por dónde estará él ahora.
preparado|Deberías estar preparado para lo peor.
profundo|Ese estanque es muy poco profundo para nadar.
propio|El éxito sólo depende de tu propio esfuerzo.
público|La primera edición se publicó hace diez años.
querido|¿Si él hubiera estado allí, habrías querido venir?
raro|A veces él puede ser un chico raro.
razonable|Él siempre ha sido más razonable que yo.
real|"¿Su historia es real?" "Me temo que no."
recio|Necesitaremos calzado recio y resistente para un terreno así.
romántico|Pensaba que mi primer beso sería más romántico.
sabio|Comparado con su hermano, no es tan sabio.
sabroso|Este chocolate es muy dulce y sabroso.
secreto|Es secreto, pero ella está enferma.
sencillo|Ser siempre honesto no es algo sencillo.
sincero|Ponemos énfasis en la importancia de ser sincero.
solitario|Es solitario en la silla desde que el caballo murió.
sutil|Hay una sutil diferencia entre las dos palabras.
tacaño|Es cierto que es rico, pero es un tacaño.
tenso|Siempre estoy tenso antes de subir a un avión.
terrible|Él sufre un terrible dolor de cabeza.
tímido|Bob era tímido cuando era estudiante de preparatoria.
tonto|Fue tonto de mi parte creer aquello.
valiente|Sabemos que él es un hombre valiente.
vigoroso|El vigoroso hombre está embargado en diversas actividades.
visible|Todavía no había ninguna señal visible de la primavera.
vivo|Por alguna razón, me siento más vivo por la noche.
además|Ese día hizo frío, además comenzó a llover.
adrede|¿Rompiste la ventana adrede o por accidente?
apenas|Apenas hay gente que tenga dos coches.
así que|Tengo muchos deberes, así que no puedo salir.
aunque|Aunque él se disculpó, aún estoy enojada.
casi siempre|Los vuelos directos son casi siempre más caros.
claro que sí|"¿Puedo usar tu diccionario?" "Por favor, claro que sí."
de repente|Su cara se puso pálida de repente.
de vez en cuando|Me siento triste de vez en cuando.
definitivamente|Si me engañas otra vez, definitivamente no te perdonaré.
dentro|Parece ser que habrá elecciones dentro de poco.
desde luego|Desde luego, entre estos dos extremos hay muchas variaciones.
después de todo|Intenté muchas cosas pero después de todo fallé.
en realidad|En realidad él no era un completo desconocido.
especialmente|Me gusta la música, especialmente la música clásica.
exactamente|Sin querer, le dijo exactamente lo que quería saber.
excepto|Él trabaja todos los días excepto los domingos.
fuera|¿Cuidarás a mi perro mientras estoy fuera de casa?
generalmente|Los japoneses son generalmente considerados ser muy esforzados.
gracias a|Él ganó gracias a su fuerza de voluntad.
incluso|Incluso los estudiantes más inteligentes pueden cometer errores estúpidos.
mientras|El comunismo nunca será alcanzado mientras yo viva.
mientras tanto|Mientras tanto pedí tres platos para nosotros.
muy poco|Queda muy poco papel, así que ordena un poco más.
nada más|No hay nada más importante que los amigos.
nunca más|No voy a permitir tus errores nunca más.
para siempre|Ella amará a su esposo para siempre.
por cierto|Por cierto, ¿tienes noticias de ellas desde entonces?
por ejemplo|Por ejemplo, Osaka es una ciudad hermana de San Francisco.
por eso|Se está haciendo la dormida, por eso no ronca.
por fin|Por fin se dio cuenta de su error.
por lo menos|Él podría por lo menos disculparse.
por supuesto|Di por supuesto que te unirías a nosotros.
prácticamente|Ella compró ese libro por prácticamente nada.
probablemente|Eso fue probablemente lo que influenció su decisión.
quizá|¿Qué puedes perder pidiéndole salir? ¿Un poco de orgullo quizá?
rara vez|Ella rara vez llega tarde a las citas.
seguramente|Seguramente él me llamará por teléfono esta noche.
sin duda|Eso es algo inusual, sin duda alguna.
sobre todo|A mí me gusta Nara, sobre todo en otoño.
solamente|Ella no habla solamente inglés, también habla francés.
tan|No puedo decírselo ahora. Ya no es tan simple.
tanto|Tengo tanto trabajo que me quedo una hora más.
todavía no|El bebé todavía no puede usar una cuchara.
todo el mundo|Todo el mundo se merece una segunda oportunidad.
tres veces|En Japón se come tres veces al día.
últimamente|Él ha estado aumentando de peso últimamente.
una vez|Deberíamos corroborar sus intenciones una vez más.
ya que|¡No sé cómo demostrarlo, ya que es tan evidente!
junto a|Él se sentó junto a ella.
debajo de|En matemáticas estoy por debajo de él.
encima de|Mira el libro de encima de la mesa.
al lado de|El mercado está al lado de la farmacia.
cerca de|¿Puedo escoger el escritorio cerca de la ventana?
detrás de|Él siempre va detrás de unas faldas.
delante de|Ellos van y vienen delante de la estación.
alrededor de|Es mejor no andar alrededor de este sitio.
más|Siempre me gustaron más los personajes misteriosos.
menos|Por fin está más o menos explicado.
durante|Muchos jóvenes murieron por la democracia durante esa guerra.
cosa|Es la cosa más estúpida que he dicho nunca.
fin|Por fin el autobús hizo una parada.
ordenado|Quiero mantener mi cuarto tan ordenado como posible.
fresco|No hay nada mejor que el aire fresco.
vendedor|El vendedor demostró cómo usar el picador.
maestra|La maestra y los alumnos están en el museo.
profesora|Nuestra profesora es muy dura de cabeza, ¿o no?
giro|¿Giro a la izquierda en el primer semáforo?
regar|Ayudé a mi padre a regar las flores.
vez|Es peligroso telefonear y conducir a la vez.
veces|Algunas veces no puedo evitar mostrar mis sentimientos.
dejar|Debes dejar de actuar de forma tan tonta.
rato|Ven a pasar un rato el próximo domingo.
cambio|Quiero hacer una llamada, pero no ando con cambio.
seguro|No estoy seguro si este objeto es de valor.
siguiente|Ellos bajaron en la siguiente parada de autobús.
próximo|El próximo domingo iremos a visitar a nuestra tía.
anterior|Había árboles tumbados por el tifón del día anterior.
buen|A este equipo lo dirige un buen entrenador.
español|Él está enseñando español a los niños.
aire|El aire de las grandes ciudades está contaminado.
libre|Pasamos el día libre en la costa.
idea|¿Cómo has llegado a esta idea loca?
calma|Mejor con calma que apurado y equivocándose.
experiencia|Estábamos todos entusiasmados por el resultado de la experiencia.
proyecto|Mi jefe rechazó el presupuesto para el nuevo proyecto.
presentación|Ella se preocupa mucho de su presentación personal.
propuesta|El asunto de su propuesta está en consideración.
sentar|¡Para ya! ¡La estás haciendo sentir incómoda!
levantar|No puedo levantar mi brazo derecho.
abrazar|Ella se abrazó a él presa del terror.
aceptar|Johnny le propuso matrimonio a Alice, y ella aceptó.
acostar|Los hombres estamos acostumbrados a esperar a las mujeres.
alegrar|Me alegro de que me haya topado contigo aquí.
animar|Mi hermana mayor anima a un luchador de sumo joven.
mostrar|Mostré mi billete al portero y entré al teatro.
mudar|Voy a mudar de casa el próximo mes.
dentista|En el médico y en el dentista.
doctora|Ella obtuvo el título de doctora.
muela|Me duela la muela del juicio.
medicamento|Toma el medicamento tres veces al día.
farmacéutico|El farmacéutico se hizo pasar por médico.
pizarra|El maestro escribió su nombre en la pizarra.
uniforme|¿Elimina un uniforme las diferencias de clase?
época|Los idiomas se transforman según la época.
guiso|Tom puso demasiada sal en el guiso.
ingrediente|La sal es un ingrediente indispensable para cocinar.
postal|Mi dirección postal es novecientos veinte Broadway.
capítulo|El maestro me encargó el capítulo más largo.
entrenador|Con un buen entrenador, el nadador lleva las de ganar.
gol|La multitud chilló cuando él marcó un gol.
ruidoso|Este sitio es de lo más ruidoso.
satisfecho|El maestro estaba lejos de estar satisfecho con el resultado.
jefa|La jefa de la compañía parece ser sinvergüenza.
empleado|Mi padre es empleado de una empresa.
empleada|Ella es una empleada en el supermercado.
anfitrión|El anfitrión mostró al huésped sus sellos exclusivos.
álbum|Damon me mostró su álbum de sellos.
ceremonia|Los novios se besaron cuando terminó la ceremonia.
esfuerzo|La empresa ahora está creciendo con esfuerzo.
frase|Me pregunto qué significa esta frase.
cariño|"Cielo" y "corazón" son palabras de cariño en español.
agradecimiento|Este es un presente como muestra de nuestro agradecimiento.
actividad|Su hermano dedicó su vida a esta actividad.
cultural|Un patrimonio cultural es transmitido a la posteridad.
local|El diario local está apoyando al candidato conservador.
turismo|¿Dónde puedo encontrar la oficina de turismo?
típico|Ella tomó un ejemplo típico de la música moderna.
inolvidable|Besarla fue un momento mágico e inolvidable.
artesanía|Le gustan la artesanía y las manualidades.
ayuntamiento|La oficina del alcalde está en el ayuntamiento.
alcalde|No conozco al alcalde, pero me gustaría conocerlo.
arquitecto|El hotel fue diseñado por un arquitecto japonés.
arquitecta|Una arquitecta diseña y crea casas y edificios.
casero|Cuando el casero no está, los inquilinos juegan.
mermelada|Hoy cociné por primera vez mermelada de banana.
tarro|¿Me puedes alcanzar el tarro de esa balda?
refresco|Quiero un refresco con una rodaja de limón.
senderismo|Los días de buen tiempo solía hacer senderismo.
mirador|El mirador tiene unas vistas espectaculares.
hucha|Mi hucha no suena porque solo contiene billetes.
lotería|En muchos lugares los ciegos venden billetes de lotería.
deuda|Preocuparse es como pagar una deuda que no tienes.
currículum|No me preocupo tanto por mi currículum.
candidato|Él fue nominado como candidato a la presidencia.
sala|No hables en la sala de lectura.
recurso|El agua es un recurso natural de vital importancia.
archivo|No puedes encontrar este archivo en ningún sitio.
acaso|¡¿Acaso te quieres burlar de mí?!
finalmente|Ted finalmente logró comunicar sus pensamientos en japonés.
normalmente|La forma de las cajas es normalmente cuadrada.
simplemente|Tú simplemente huyes de los problemas de la vida.
urgente|Él ha ido a Osaka por un asunto urgente.
sustituir|Este fluido pegajoso sirvió como sustituto de adhesivo.
recreo|El segundo recreo es más largo que el primero.
preocupar|Estamos preocupados por el abuelito y la abuelita.
embargo|Eso, sin embargo, es sólo para hombres guapos.
hecho|¿Por qué lamentas algo que no has hecho?
partir|Parte de Osaka hacia Tokio a las diez.
tal|Con tal de que corra, cualquier coche sirve.
varios|Ellas cuidaban de varios tipos de mascotas.
menudo|A él lo confunden con un estudiante a menudo.
pintor|Ese pintor fue a París a estudiar.
directora|La directora presentó a la nueva profesora.
búsqueda|La función de búsqueda tiene muy pocas opciones.
curiosidad|Miguel no tenía miedo de él, y tenía mucha curiosidad.
historiador|Tom es crítico de arte e historiador.
visitante|El visitante dejó un mensaje con su hermana.
voluntario|¿Alguna vez has hecho un trabajo de voluntario?
impresión|Tengo la impresión de que ella vendrá hoy.
recepcionista|Tom trabaja como recepcionista en un hotel.
internet|Me comunico con mis amigos por Internet.
artesano|Uno reconoce al artesano por su obra.
aparcamiento|Le robaron el coche en ese aparcamiento.
carpa|Él salió con carpa para no pagar la cuenta.
comarca|El cancionero de la comarca es rico y variado.
dinamizar|El nuevo centro quiere dinamizar el barrio.
gastronomía|Soy un enamorado de la gastronomía libanesa.
iluminación|El velador proporcionó una iluminación suave en el ambiente.
organizador|La fiesta terminó con un discurso del organizador.
transporte|El transporte en esta ciudad es muy conveniente.
atraer|Jane es una chica terriblemente atractiva.
dedicado|¿Sabes a qué deidad está dedicado este templo?
musical|Los venezolanos hablan con una cadencia muy musical.
enferma|No pude ir porque mi madre estaba enferma.
escucha|En la Rusia soviética, ¡la radio escucha al oyente!
escrito|No puede ser que lo haya escrito ella misma.
ejemplar|Los ejemplos de este diccionario son fáciles de entender.
personaje|Este personaje representa el deseo de aprender.
subrayar|El profesor subrayó la importancia de la educación.
dudar|No puedo evitar dudar de su honestidad.
profundamente|Los acontecimientos recientes le han afectado profundamente.
quejar|Lo que es yo, no tengo ninguna queja.
felicitación|Perdí la carta con la felicitación de cumpleaños.
trimestre|El crecimiento económico del país cayó el último trimestre.
responsable|El responsable de eso eres tú.
internacional|El inglés se ha convertido en un idioma internacional.
completo|Esa casa se quemó por completo en un incendio.
aliviado|Me sentía aliviado cuando mi avión aterrizó seguramente.
arrugado|El chándal está todo arrugado.
cruasán|Un café y un cruasán, por favor.
despertador|Ajusta la hora para que suene el despertador.
mojado|Su largo cabello estaba completamente mojado.
rápidamente|Corrió tan rápidamente que se encontró sin aliento.
alarma|Me quedé dormido porque mi alarma no sonó.
caldo|El caldo de pescado se gelatiniza cuando se enfría.
gas|Un vaso de agua con gas, por favor.
repente|El capitán abandonó el barco de repente.
tostar|Para desayunar me gusta el café con tostadas.
empinado|El camino a través del cañón parece empinado.
    """.trimIndent().lines().associate { line ->
        val i = line.indexOf('|')
        line.substring(0, i) to line.substring(i + 1)
    }

    fun forLemma(lemma: String): String? =
        BY_LEMMA[lemma] ?: SpanishB2ExtensionExampleSentences.forLemma(lemma)
            ?: SpanishB2StretchExampleSentences.forLemma(lemma)

    private val AUDIO_FILE_ALIASES: Map<String, String> = mapOf(
        "asset:///audio/es/example_odio.ogg" to "asset:///audio/es/example_aanimo.ogg",
        "asset:///audio/es/example_presa.ogg" to "asset:///audio/es/example_abrazar.ogg",
        "asset:///audio/es/example_caluroso.ogg" to "asset:///audio/es/example_abril.ogg",
        "asset:///audio/es/example_mi.ogg" to "asset:///audio/es/example_acaso.ogg",
        "asset:///audio/es/example_falta.ogg" to "asset:///audio/es/example_accidente.ogg",
        "asset:///audio/es/example_bandido.ogg" to "asset:///audio/es/example_accioon.ogg",
        "asset:///audio/es/example_friio.ogg" to "asset:///audio/es/example_ademaas.ogg",
        "asset:///audio/es/example_nuestro.ogg" to "asset:///audio/es/example_agradecimiento.ogg",
        "asset:///audio/es/example_mercado.ogg" to "asset:///audio/es/example_al_lado_de.ogg",
        "asset:///audio/es/example_terriblemente.ogg" to "asset:///audio/es/example_aldea.ogg",
        "asset:///audio/es/example_sitio.ogg" to "asset:///audio/es/example_alrededor_de.ogg",
        "asset:///audio/es/example_culpar.ogg" to "asset:///audio/es/example_analizar.ogg",
        "asset:///audio/es/example_juzgar.ogg" to "asset:///audio/es/example_apariencia.ogg",
        "asset:///audio/es/example_apenas.ogg" to "asset:///audio/es/example_apenar.ogg",
        "asset:///audio/es/example_decisioon.ogg" to "asset:///audio/es/example_apresar.ogg",
        "asset:///audio/es/example_municipio.ogg" to "asset:///audio/es/example_aproximadamente.ogg",
        "asset:///audio/es/example_nuez.ogg" to "asset:///audio/es/example_ardilla.ogg",
        "asset:///audio/es/example_heeroe.ogg" to "asset:///audio/es/example_asesinato.ogg",
        "asset:///audio/es/example_se.ogg" to "asset:///audio/es/example_aunque.ogg",
        "asset:///audio/es/example_marcar.ogg" to "asset:///audio/es/example_auricular.ogg",
        "asset:///audio/es/example_chimenea.ogg" to "asset:///audio/es/example_avivar.ogg",
        "asset:///audio/es/example_distanciar.ogg" to "asset:///audio/es/example_barco.ogg",
        "asset:///audio/es/example_solicitud.ogg" to "asset:///audio/es/example_brindar.ogg",
        "asset:///audio/es/example_equipo.ogg" to "asset:///audio/es/example_buen.ogg",
        "asset:///audio/es/example_funcioon.ogg" to "asset:///audio/es/example_buusqueda.ogg",
        "asset:///audio/es/example_investigacioon.ogg" to "asset:///audio/es/example_caancer.ogg",
        "asset:///audio/es/example_solitario.ogg" to "asset:///audio/es/example_caballo.ogg",
        "asset:///audio/es/example_granizo.ogg" to "asset:///audio/es/example_caiida.ogg",
        "asset:///audio/es/example_salida.ogg" to "asset:///audio/es/example_callejoon.ogg",
        "asset:///audio/es/example_llamada.ogg" to "asset:///audio/es/example_cambio.ogg",
        "asset:///audio/es/example_derrota.ogg" to "asset:///audio/es/example_campeonato.ogg",
        "asset:///audio/es/example_temor.ogg" to "asset:///audio/es/example_cara.ogg",
        "asset:///audio/es/example_colmo.ogg" to "asset:///audio/es/example_carecer.ogg",
        "asset:///audio/es/example_sudor.ogg" to "asset:///audio/es/example_cascada.ogg",
        "asset:///audio/es/example_escoger.ogg" to "asset:///audio/es/example_cerca_de.ogg",
        "asset:///audio/es/example_elaborar.ogg" to "asset:///audio/es/example_chef.ogg",
        "asset:///audio/es/example_fuertemente.ogg" to "asset:///audio/es/example_chiste.ogg",
        "asset:///audio/es/example_siglo.ogg" to "asset:///audio/es/example_cien.ogg",
        "asset:///audio/es/example_torre.ogg" to "asset:///audio/es/example_cima.ogg",
        "asset:///audio/es/example_haabito.ogg" to "asset:///audio/es/example_coca.ogg",
        "asset:///audio/es/example_justo.ogg" to "asset:///audio/es/example_colgar.ogg",
        "asset:///audio/es/example_valle.ogg" to "asset:///audio/es/example_colina.ogg",
        "asset:///audio/es/example_ovni.ogg" to "asset:///audio/es/example_colisionar.ogg",
        "asset:///audio/es/example_gota.ogg" to "asset:///audio/es/example_colmar.ogg",
        "asset:///audio/es/example_divisioon.ogg" to "asset:///audio/es/example_comandante.ogg",
        "asset:///audio/es/example_mando.ogg" to "asset:///audio/es/example_comandante.ogg",
        "asset:///audio/es/example_ya_que.ogg" to "asset:///audio/es/example_como.ogg",
        "asset:///audio/es/example_incendio.ogg" to "asset:///audio/es/example_completo.ogg",
        "asset:///audio/es/example_maaquina.ogg" to "asset:///audio/es/example_complicado.ogg",
        "asset:///audio/es/example_digno.ogg" to "asset:///audio/es/example_comportamiento.ogg",
        "asset:///audio/es/example_finalmente.ogg" to "asset:///audio/es/example_comunicar.ogg",
        "asset:///audio/es/example_vez.ogg" to "asset:///audio/es/example_conducir.ogg",
        "asset:///audio/es/example_desprecio.ogg" to "asset:///audio/es/example_conducta.ogg",
        "asset:///audio/es/example_flaquear.ogg" to "asset:///audio/es/example_coraje.ogg",
        "asset:///audio/es/example_tensioon.ogg" to "asset:///audio/es/example_corte.ogg",
        "asset:///audio/es/example_nunca.ogg" to "asset:///audio/es/example_cosa.ogg",
        "asset:///audio/es/example_libre.ogg" to "asset:///audio/es/example_costa.ogg",
        "asset:///audio/es/example_tecnologiia.ogg" to "asset:///audio/es/example_cuaal.ogg",
        "asset:///audio/es/example_pistola.ogg" to "asset:///audio/es/example_cubo.ogg",
        "asset:///audio/es/example_peluche.ogg" to "asset:///audio/es/example_de.ogg",
        "asset:///audio/es/example_tema.ogg" to "asset:///audio/es/example_de_nada.ogg",
        "asset:///audio/es/example_verdad.ogg" to "asset:///audio/es/example_decir.ogg",
        "asset:///audio/es/example_tesis.ogg" to "asset:///audio/es/example_defensa.ogg",
        "asset:///audio/es/example_dejar_de.ogg" to "asset:///audio/es/example_dejar.ogg",
        "asset:///audio/es/example_delante_de.ogg" to "asset:///audio/es/example_delante.ogg",
        "asset:///audio/es/example_revisioon.ogg" to "asset:///audio/es/example_demorar.ogg",
        "asset:///audio/es/example_medio.ogg" to "asset:///audio/es/example_desarrollo.ogg",
        "asset:///audio/es/example_tostar.ogg" to "asset:///audio/es/example_desayunar.ogg",
        "asset:///audio/es/example_rosa.ogg" to "asset:///audio/es/example_desprender.ogg",
        "asset:///audio/es/example_detalle.ogg" to "asset:///audio/es/example_detallar.ogg",
        "asset:///audio/es/example_unas.ogg" to "asset:///audio/es/example_detraas_de.ogg",
        "asset:///audio/es/example_preocuparse.ogg" to "asset:///audio/es/example_deuda.ogg",
        "asset:///audio/es/example_vuelta.ogg" to "asset:///audio/es/example_domingo.ogg",
        "asset:///audio/es/example_dormitorio.ogg" to "asset:///audio/es/example_dormitar.ogg",
        "asset:///audio/es/example_raro.ogg" to "asset:///audio/es/example_eel.ogg",
        "asset:///audio/es/example_varios.ogg" to "asset:///audio/es/example_ellas.ogg",
        "asset:///audio/es/example_realidad.ogg" to "asset:///audio/es/example_en_realidad.ogg",
        "asset:///audio/es/example_estremecer.ogg" to "asset:///audio/es/example_encantado.ogg",
        "asset:///audio/es/example_encima_de.ogg" to "asset:///audio/es/example_encima.ogg",
        "asset:///audio/es/example_esposar.ogg" to "asset:///audio/es/example_enfermo.ogg",
        "asset:///audio/es/example_trabajo.ogg" to "asset:///audio/es/example_entusiasmar.ogg",
        "asset:///audio/es/example_eternamente.ogg" to "asset:///audio/es/example_escapar.ogg",
        "asset:///audio/es/example_permiso.ogg" to "asset:///audio/es/example_especial.ogg",
        "asset:///audio/es/example_seguramente.ogg" to "asset:///audio/es/example_esta_noche.ogg",
        "asset:///audio/es/example_profundo.ogg" to "asset:///audio/es/example_estanque.ogg",
        "asset:///audio/es/example_libro.ogg" to "asset:///audio/es/example_estrellar.ogg",
        "asset:///audio/es/example_menudo.ogg" to "asset:///audio/es/example_estudiante.ogg",
        "asset:///audio/es/example_examen.ogg" to "asset:///audio/es/example_estudio.ogg",
        "asset:///audio/es/example_evidenciar.ogg" to "asset:///audio/es/example_evidencia.ogg",
        "asset:///audio/es/example_veces.ogg" to "asset:///audio/es/example_evitar.ogg",
        "asset:///audio/es/example_querer.ogg" to "asset:///audio/es/example_exactamente.ogg",
        "asset:///audio/es/example_firma.ogg" to "asset:///audio/es/example_falsificar.ogg",
        "asset:///audio/es/example_gracias_a.ogg" to "asset:///audio/es/example_fuerza.ogg",
        "asset:///audio/es/example_preferido.ogg" to "asset:///audio/es/example_fuutbol.ogg",
        "asset:///audio/es/example_perseguir.ogg" to "asset:///audio/es/example_gatito.ogg",
        "asset:///audio/es/example_marco.ogg" to "asset:///audio/es/example_gol.ogg",
        "asset:///audio/es/example_jueves.ogg" to "asset:///audio/es/example_gratis.ogg",
        "asset:///audio/es/example_piano.ogg" to "asset:///audio/es/example_guitarra.ogg",
        "asset:///audio/es/example_solamente.ogg" to "asset:///audio/es/example_habla.ogg",
        "asset:///audio/es/example_partir.ogg" to "asset:///audio/es/example_hacia.ogg",
        "asset:///audio/es/example_por_quee.ogg" to "asset:///audio/es/example_hecho.ogg",
        "asset:///audio/es/example_visitante.ogg" to "asset:///audio/es/example_hermana.ogg",
        "asset:///audio/es/example_principalmente.ogg" to "asset:///audio/es/example_hidroogeno.ogg",
        "asset:///audio/es/example_tanto.ogg" to "asset:///audio/es/example_hora.ogg",
        "asset:///audio/es/example_internacional.ogg" to "asset:///audio/es/example_idioma.ogg",
        "asset:///audio/es/example_mosquito.ogg" to "asset:///audio/es/example_iindice.ogg",
        "asset:///audio/es/example_muy.ogg" to "asset:///audio/es/example_inglees.ogg",
        "asset:///audio/es/example_sala.ogg" to "asset:///audio/es/example_lectura.ogg",
        "asset:///audio/es/example_selva.ogg" to "asset:///audio/es/example_leoon.ogg",
        "asset:///audio/es/example_probablemente.ogg" to "asset:///audio/es/example_lo.ogg",
        "asset:///audio/es/example_maas.ogg" to "asset:///audio/es/example_los.ogg",
        "asset:///audio/es/example_tristeza.ogg" to "asset:///audio/es/example_mamaa.ogg",
        "asset:///audio/es/example_temperatura.ogg" to "asset:///audio/es/example_materia.ogg",
        "asset:///audio/es/example_tabaco.ogg" to "asset:///audio/es/example_meedico.ogg",
        "asset:///audio/es/example_toque.ogg" to "asset:///audio/es/example_melodiia.ogg",
        "asset:///audio/es/example_o.ogg" to "asset:///audio/es/example_menos.ogg",
        "asset:///audio/es/example_virus.ogg" to "asset:///audio/es/example_moleecula.ogg",
        "asset:///audio/es/example_teatro.ogg" to "asset:///audio/es/example_mostrar.ogg",
        "asset:///audio/es/example_nacionalidad.ogg" to "asset:///audio/es/example_nacimiento.ogg",
        "asset:///audio/es/example_pinta.ogg" to "asset:///audio/es/example_nevar.ogg",
        "asset:///audio/es/example_sentido.ogg" to "asset:///audio/es/example_ninguun.ogg",
        "asset:///audio/es/example_persona.ogg" to "asset:///audio/es/example_normal.ogg",
        "asset:///audio/es/example_proyecto.ogg" to "asset:///audio/es/example_nuevo.ogg",
        "asset:///audio/es/example_permitir.ogg" to "asset:///audio/es/example_nunca_maas.ogg",
        "asset:///audio/es/example_volcar.ogg" to "asset:///audio/es/example_ola.ogg",
        "asset:///audio/es/example_posibilidad.ogg" to "asset:///audio/es/example_oorgano.ogg",
        "asset:///audio/es/example_todo_el_mundo.ogg" to "asset:///audio/es/example_oportunidad.ogg",
        "asset:///audio/es/example_signo.ogg" to "asset:///audio/es/example_orgullo.ogg",
        "asset:///audio/es/example_sobre_todo.ogg" to "asset:///audio/es/example_otonno.ogg",
        "asset:///audio/es/example_tumba.ogg" to "asset:///audio/es/example_padre.ogg",
        "asset:///audio/es/example_siguiente.ogg" to "asset:///audio/es/example_parada.ogg",
        "asset:///audio/es/example_rato.ogg" to "asset:///audio/es/example_pasar.ogg",
        "asset:///audio/es/example_uultimamente.ogg" to "asset:///audio/es/example_peso.ogg",
        "asset:///audio/es/example_veinte.ogg" to "asset:///audio/es/example_postal.ogg",
        "asset:///audio/es/example_semaaforo.ogg" to "asset:///audio/es/example_poste.ogg",
        "asset:///audio/es/example_visitar.ogg" to "asset:///audio/es/example_prooximo.ogg",
        "asset:///audio/es/example_vestido.ogg" to "asset:///audio/es/example_seda.ogg",
        "asset:///audio/es/example_sentir.ogg" to "asset:///audio/es/example_sentar.ogg",
        "asset:///audio/es/example_tu.ogg" to "asset:///audio/es/example_simplemente.ogg",
        "asset:///audio/es/example_teoriia.ogg" to "asset:///audio/es/example_sobre.ogg",
        "asset:///audio/es/example_ya.ogg" to "asset:///audio/es/example_tan.ogg",
        "asset:///audio/es/example_todaviia_no.ogg" to "asset:///audio/es/example_todaviia.ogg",
        "asset:///audio/es/manual_vocab_1011800.ogg" to "asset:///audio/es/legacy_95600_el_barrio.ogg",
        "asset:///audio/es/manual_vocab_1011802.ogg" to "asset:///audio/es/legacy_95620_la_esquina.ogg",
        "asset:///audio/es/manual_vocab_1011600.ogg" to "asset:///audio/es/legacy_95640_el_semaaforo.ogg",
        "asset:///audio/es/manual_vocab_1011804.ogg" to "asset:///audio/es/legacy_95640_el_semaaforo.ogg",
        "asset:///audio/es/manual_vocab_1011700.ogg" to "asset:///audio/es/legacy_95680_el_atardecer.ogg",
        "asset:///audio/es/manual_vocab_1011900.ogg" to "asset:///audio/es/legacy_95700_vivo.ogg",
        "asset:///audio/es/vocab_vivo.ogg" to "asset:///audio/es/legacy_95700_vivo.ogg",
        "asset:///audio/es/vocab_suelo.ogg" to "asset:///audio/es/manual_vocab_1007200.ogg",
        "asset:///audio/es/vocab_enviar.ogg" to "asset:///audio/es/manual_vocab_1009200.ogg",
        "asset:///audio/es/vocab_enfermo.ogg" to "asset:///audio/es/manual_vocab_908000.ogg",
        "asset:///audio/es/vocab_tobillo.ogg" to "asset:///audio/es/manual_vocab_908400.ogg",
        "asset:///audio/es/vocab_cerca.ogg" to "asset:///audio/es/manual_vocab_909200.ogg",
        "asset:///audio/es/vocab_nevera.ogg" to "asset:///audio/es/manual_vocab_928000.ogg",
        "asset:///audio/es/vocab_pedir.ogg" to "asset:///audio/es/manual_vocab_945600.ogg",
        "asset:///audio/es/vocab_probar.ogg" to "asset:///audio/es/manual_vocab_946000.ogg",
        "asset:///audio/es/vocab_recoger.ogg" to "asset:///audio/es/manual_vocab_949200.ogg",
    )

    fun audioSrcFor(lemma: String): String? =
        if (forLemma(lemma) != null) {
            AUDIO_FILE_ALIASES.getOrElse("asset:///audio/es/example_${vocabularyAudioSlug(lemma).removePrefix("vocab_")}.ogg") { "asset:///audio/es/example_${vocabularyAudioSlug(lemma).removePrefix("vocab_")}.ogg" }
        } else {
            null
        }

    val size: Int get() = BY_LEMMA.size + SpanishB2ExtensionExampleSentences.size + SpanishB2StretchExampleSentences.size
}
