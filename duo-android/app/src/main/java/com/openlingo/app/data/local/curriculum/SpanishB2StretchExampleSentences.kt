package com.openlingo.app.data.local.curriculum

/** Attributed Tatoeba examples for the Spanish B2 stretch (see docs/curriculum-scope/spanish-examples.tsv). */
internal object SpanishB2StretchExampleSentences {
    private val BY_LEMMA: Map<String, String> = """
investigación|La investigación en las causas del cáncer es muy costosa.
héroe|Un asesinato hace a un villano, millones a un héroe.
apariencia|No deberías juzgar a una persona sólo por su apariencia.
pinta|A juzgar por la pinta del cielo, va a nevar.
perseguir|Al gatito le encantaba perseguir las monedas que iban rodando.
nacionalidad|Es francés de nacimiento, aunque ahora tiene la nacionalidad estadounidense.
cubo|Tom encontró una pistola cerca del cubo de la basura.
nuez|Una ardilla está sentada arriba del árbol comiendo una nuez.
ánimo|El odio, las infamias, la calumnia no abatieron mi ánimo.
antaño|"Quien ama a los dioses muere joven," se decía antaño.
aprendizaje|¿Te han diagnosticado alguna vez de una discapacidad del aprendizaje?
barra|La barra espaciadora del teclado no me funciona muy bien.
dinosaurio|Aquel científico está buscando huesos de dinosaurio en el valle.
enseñanza|Ella era buena para las matemáticas en la enseñanza media.
interpretar|Solo un artista puede interpretar el significado de la vida.
jazz|A él le gusta el jazz y a mí también.
juro|Lo juro, John. A partir de hoy dejo de fumar.
repentinamente|El corazón de Tom repentinamente comenzó a latir más rápido.
aficionado|Un gánster no haría eso. Este atraco es de aficionado.
arrestar|Van a arrestar a Tom si hace eso otra vez.
asumir|No deberías asumir ciertas cosas tan a la ligera.
calvo|Cuando me quede calvo no me pondré ni peluca ni peluquín.
derrota|No nos preparamos para el campeonato, de ahí nuestra derrota.
inclinar|¿Qué te hace inclinar la cabeza así?
informar|Por el momento eso es todo lo que podemos informar.
maravilla|Las flores de azahar de mi naranjo huelen de maravilla.
proceder|Solo de esta manera podemos proceder en este tema.
sudor|Una cascada de sudor comenzó a escurrir de mi cara.
sufrimiento|Intentaba controlar las lágrimas, pero el sufrimiento no las contenía.
sugerencia|Creo que vale la pena tomar en cuenta su sugerencia.
tentación|Ella sucumbió a la tentación y acabó comprando esa joya.
consumo|Las limusinas Hummer son el máximo símbolo del consumo conspicuo.
melodía|Las percusiones le dan un buen toque a la melodía.
acondicionar|¿Puedes acondicionar la motocicleta?
afeitar|Debería haber probado esta máquina de afeitar antes de comprarla.
anteayer|¡Oye, espera! No terminaste de contar eso que pasó anteayer.
civilización|Así como la civilización avanza, la poesía casi inevitablemente declina.
esclavo|El esclavo era tratado con total crueldad por su amo.
hamburguesa|Me comí una hamburguesa y me fui a la cama.
islam|Muharram es el primer mes del año en el islam.
liberar|El rey dio la orden de liberar al preso.
piña|No me gusta la piña. Tiene un sabor muy ácido.
visión|Tu visión de la existencia es distinta a la mía.
élite|Mary nunca ha formado parte de la élite más selecta.
adelantar|En este tramo no se puede adelantar. Hay raya continua.
adquirir|Hay que trabajar duro y tener suerte para adquirir riqueza.
aroma|El aroma de esta flor evoca en mí mi niñez.
celo|Ella tiene un gato castrado y él una gata en celo.
cepillo|¿Alguien sabe dónde fue a parar mi cepillo de dientes?
comúnmente|Mi madre comúnmente se relaja y duerme después del almuerzo.
diversión|Tom es la clase de tipo que discute por diversión.
dragón|Alfonso leyó un libro donde aparecía un dragón llamado J.P.
factor|¿Podría alguien explicarme qué es un factor logarítmico, por favor?
figurar|Sólo le gusta figurar.
operar|¿Y dices que te vas a operar de la miopía?
panda|Hace años, ella solía juntarse con una panda de moteros.
posiblemente|Ella pensaba que posiblemente él se sentía solo y olvidado.
sección|Por favor dígame cómo llegar a la sección de negocios.
tiburón|Acceso a la playa es prohibido debido a un tiburón.
tránsito|Él perdió a su hijo en un accidente de tránsito.
asesinar|Él planeó asesinar a su jefe, pero no lo consiguió.
comité|El comité rechazó la propuesta puesto que no era práctica.
cuero|Llevamos nuestros abrigos de lana y nuestros guantes de cuero.
célula|Esta parte es el retículo endoplasmático de la célula.
círculo|La mayor parte de su círculo de amigos son chicos.
hallar|No nos vemos capaces de hallar la solución a la ecuación.
lujo|Ella me explicó lo ocurrido con todo lujo de detalles.
masticar|La carne está dura y es difícil de masticar.
mina|La mayor parte de esos hombres trabajaban en la mina.
ovni|Efectuaron diversas maniobras aéreas para evitar colisionar con el ovni.
reflejar|Intentó reflejar los cambios radicales que experimentó la sociedad japonesa en sus películas.
disparo|Tom recibió un disparo en la cabeza de un francotirador.
iniciar|No hay nada como un buen café para iniciar el día.
refrescar|La lluvia ha logrado refrescar un poco el ambiente.
solicitud|En referencia a tu solicitud, yo quiero brindar mi apoyo.
territorio|Un tercio del territorio de Suiza está cubierto de bosques.
voto|Tom no tenía ni voz ni voto en el asunto.
decepcionar|Espero que no nos vuelva a decepcionar llegando tarde.
eternidad|No me he juntado con Lisa desde hace una eternidad.
excursión|¿Tú fuiste a la excursión escolar, o no? ¿Cómo estuvo?
extrañar|No sería de extrañar que acabe habiendo una séptima ola.
fenómeno|En ese caso es necesario el análisis de este fenómeno.
identidad|Tengo que renovar el pasaporte y el carnet de identidad.
independencia|En Bélgica, los flamencos quieren declarar su independencia algún día.
inocencia|Al principio todo el mundo estaba convencido de su inocencia.
mamífero|En las vitrinas había todo tipo de osamentas de mamífero.
mango|Aquel soldado partía nueces con el mango de su bayoneta.
pianista|Tengo un amigo que su padre es un pianista conocido.
reaccionar|Ocurrió tan de repente que no tuvimos tiempo para reaccionar.
tornillo|Este tornillo debe ser atornillado bien ajustado al tirante.
tronco|El tronco de leña ardía lentamente en el fogón.
usualmente|¿Cuales son algunas comidas que tú comes usualmente con cuchara?
abrazo|Tom le dio a María un abrazo y un beso.
acelerar|Es necesario acelerar la producción aquí en la fábrica.
cazador|Es un cazador que sólo se caza a sí mismo.
delfín|A mi prima le regalamos un peluche de un delfín.
desafío|Los rebeldes pisotearon las banderas enemigas en señal de desafío.
enterrar|Debe ser muy triste tener que enterrar a un hijo.
honestidad|Él sabe lo que son la honestidad y la decencia.
orinar|Muchos hombres no se lavan las manos después de orinar.
payaso|Daniel vino a su fiesta de cumpleaños vestido de payaso.
bañar|Me tengo que bañar antes de ir a la cena.
corona|Una corona de flores ha sido puesta en la tumba.
derramar|Ella soportó la tristeza sin derramar ni una sola lágrima.
macho|Entre las ranas, el macho conquista a la hembra cojeando.
pasaje|Solo tienes que apretar el botón para obtener un pasaje.
recorrer|Tengo que recorrer todo el camino desde un barrio lejano.
tasa|Esta medicina aumentará la tasa de supervivencia de los pacientes.
tortuga|De lejos, la pequeña isla se parecía a una tortuga.
análisis|La profusión de datos dificultaba el análisis de la situación.
audiencia|¿Eres consciente de cómo puede influir esto en tu audiencia?
autopista|La responsable, dicen que es la concesionaria de la autopista.
avance|Los altibajos de terreno dificultan el avance de las tropas.
coincidencia|Me pregunto si verdaderamente se trataba de una coincidencia.
estadio|Para la final, cada equipo trajo su bandera al estadio.
gloria|Todos los pueblos deben honrar la gloria de sus antepasados.
granjero|Lo que el granjero no conoce, no se lo come.
mezquita|Sami estaba sentado en la parte trasera de la mezquita.
neumático|No puedo cambiar el neumático del micro yo solo.
paliza|La víctima de la brutal paliza continúa en estado crítico.
pato|Le pedí que comprara un pato, pero compró una piña.
portar|Un chico de tu edad se tiene que portar bien.
proporcionar|Tuve que proporcionar a Tom un poco de ayuda.
reputación|Tom tiene reputación de jamás escuchar el consejo de nadie.
resistir|Un amor tan fuerte es capaz de resistir cualquier adversidad.
sudar|Él puede hacer cinco saltos mortales sin sudar en absoluto.
circular|Las calles fueron explayadas para que pudieran circular más vehículos.
crecimiento|Creo que los recortes de impuestos pueden estimular el crecimiento.
debate|Preferiría quedarme fuera de ese debate porque no quiero problemas.
formulario|Adjunte una fotografía reciente a su formulario de solicitud.
impresionar|Esa chica inglesa trata de impresionar a las familias italianas.
marinero|El padre de Mary fue un marinero que nunca regresó.
soledad|La peor soledad es no sentirte a gusto contigo mismo.
tensión|La foto captó la tensión en la corte muy bien.
vocabulario|Soy incapaz de retener la mayoría de vocabulario del mandarín.
águila|El águila extendió las alas, preparado para echar a volar.
alienígena|El híspido alienígena hizo vibrar y entrechocar sus púas óseas.
corresponder|Debes corresponder a las expectativas de tus padres.
cuidadosamente|El doctor piensa cuidadosamente antes de decidir qué medicamento entregar.
divorcio|La esposa de Tom pidió el divorcio después del incidente.
introducir|Introducir ideas democráticas en aquel país será un proceso lento.
magia|El príncipe fue transformado en sapo por arte de magia.
nativo|No necesitas sonar como un nativo para que te entiendan.
préstamo|Ella no lo pudo convencer de que pidiera un préstamo.
rastro|El niño desapareció de un día para otro sin dejar rastro.
sacerdote|Él fue nombrado sacerdote de la capilla de San Pablo.
terror|Infundir el terror en tu enemigo es fundamental para vencerlo.
venganza|La venganza es un veneno que uno se toma frío.
alba|Fuimos despertados al alba por el silbato de un tren.
antiguamente|Antiguamente, el nacimiento de una niña era motivo de tristeza.
biología|Muchos términos usados en biología son derivados del latín.
cabaña|La nieve profunda impidió al equipo llegar a la cabaña.
capa|Las calles estaban cubiertas por una fina capa de nieve.
entorno|Donde sea que ella viva, siempre disfrutará de su entorno.
especialista|Además de ser una buena profesora, era una gran especialista.
higo|Qué pena que no haya galletas de higo en el refectorio.
onda|Esa señal de tráfico tan rara me saca de onda.
precisión|Ella es capaz de evaluar las inversiones con mucha precisión.
profundidad|Si no conoces la profundidad, no te metas al río.
agradar|Él hace aeróbic únicamente para agradar a su novia.
aprecio|Es una de las cualidades que más aprecio en ti.
batir|Los huevos se tienen que batir a punto nieve.
chaval|A estas alturas, el chaval ya es un insomne irrecuperable.
chimenea|El tiro de la chimenea ayuda a avivar el fuego.
defensa|La defensa de la tesis tuvo lugar por la mañana.
diablo|Según algunas religiones, el diablo es el señor del mal.
extremo|El pueblo está ubicado en el extremo norte de Japón.
fijamente|Si usted mira fijamente el cielo, se perderá el objetivo.
generar|Su relato busca generar mayor empatía hacia este grupo etario.
incrementar|Necesitas incrementar las cantidades de magnesio en tu dieta
insultar|Insultar siempre es fácil. Sus consecuencias no siempre lo son.
marisco|¿Tu última comida contenía fruta, frutos secos, huevo o marisco?
multa|Si vas sin casco en la moto, te pondrán multa.
posponer|Tengo tanto trabajo que hacer que necesito posponer mi viaje.
reflexionar|Estoy demasiado cansado para ponerme ahora a reflexionar sobre el problema.
asignatura|No presentarse al examen supone un cero en la asignatura.
campeón|El campeón del peso mosca peleó con un fuerte aspirante.
claridad|La claridad del cielo indicaba que la tormenta había pasado.
compasión|La compasión es un regalo; la envidia hay que ganársela.
dispositivo|Este dispositivo se caracteriza por una variadísima versatilidad de usos.
década|Pasó otra década en un abrir y cerrar de ojos.
enigma|Resuelve el enigma que se oculta tras el asesinato.
historieta|Todos los personajes de esta historieta son mujeres jóvenes.
postura|Me duele mucho el codo debido a una mala postura.
recurrir|No hace falta recurrir al lenguaje soez para decir eso.
registro|El registro es válido solo después de pago de adelanto.
tortilla|No se puede hacer una tortilla sin romper los huevos.
valla|Me apoyé en la valla, se venció y me caí.
árbitro|El árbitro ha tomado muchas decisiones erróneas en el partido.
órgano|La posibilidad de rechazo de este órgano es muy grande.
acero|El grafeno es 200 veces más fuerte que el acero.
ajustar|Puedes ajustar el color de la imagen girando ese botón.
calmar|Los padres necesitan calmar a estos niños. Están muy inquietos.
cerezo|Este templo es famoso por sus flores de cerezo.
cifra|Esa me parece una cifra muy inflada.
cigarro|Alí encendió su segundo cigarro con el fuego del primero.
composición|Se inició en el mundo de la composición escribiendo sinfonías.
desmayar|Tom sintió de repente como si se fuera a desmayar.
gorrión|Él que se asusta de un gorrión, nunca sembrará cebada.
grasa|Si quieres evitar el colesterol, come carnes magras sin grasa.
habitar|Quiero habitar en Lisboa.
memorizar|Todos los empleados tuvieron que memorizar el código de acceso.
perfección|La perfección seguirá siendo el aburrido privilegio de los dioses.
prevenir|El fuego no se puede prevenir con medidas a medias.
rincón|¿Por qué te ocultaste en ese rincón lleno de telarañas?
susurrar|Estoy afónica, así que tengo que susurrar.
acceder|No se puede acceder al yacimiento. Está acordonado y vigilado.
cómplice|Tom y su cómplice estaban armados con fusiles de asalto.
despachar|Úrsula tiene poco trabajo que despachar.
escondidas|¿No os enseñaron que no está bien escuchar a escondidas?
estrategia|No tolero la intimidación así que mejor cambia de estrategia.
expectativa|No hay ninguna expectativa de que él se recupere.
filósofo|El secreto quedó sepultado en la tumba del famoso filósofo.
huracán|El huracán Ida dañó la red eléctrica de Nueva Orleans.
labor|No fui yo quién se aprovechó de su ardua labor.
mago|Cuál es la diferencia entre un mago y un hechicero?
pastor|El pastor dijo que Tom iba a arder en el infierno.
roncar|Podía oír roncar a un estudiante al fondo del aula.
sinvergüenza|Ojalá que atrapen al sinvergüenza que maltrató a los animales.
tinto|¿Cuál es tu comida favorita para acompañarla con vino tinto?
adicto|¡Tú eres un adicto a las drogas como yo!
antigüedad|El coturno era un tipo de calzado de la antigüedad.
arquitectura|La arquitectura en esta parte de la ciudad es fea.
catástrofe|Me temo que sucederá una catástrofe si te vas ahora.
creencia|El cristianismo está dominado por la creencia en la trinidad.
cuerno|Una hiena impaciente muerde el cuerno.
entusiasmo|No puedo decir que comparta tu entusiasmo por la idea.
evolución|La evolución biológica es en buena parte un proceso simbiótico.
formación|La formación de la juventud es la renovación del mundo.
fuga|El prófugo se dio a la fuga hacia la frontera.
imponer|No está bien querer imponer nuestras ideas a los demás.
jersey|¿Has visto por algún lugar mi jersey de navidad favorito?
lío|Es un lío total y me pone de los nervios.
maquillaje|Teresa no tiene cejas y se las pinta con maquillaje.
padecer|A pesar de padecer artrosis, Tom realizó el servicio militar.
petición|Ella se presentó a la reunión por petición del presidente.
planchar|Si hay algo que Lucas odia de veras es planchar.
regularmente|Hay que descansar regularmente para evitar caer víctima del hartazgo.
tribunal|El tribunal la condenó a seis meses de libertad condicional.
abusar|Los países grandes no deberían abusar de los países pequeños.
acariciar|¡Acuérdate de acariciar al gato y regar el árbol!
astronauta|El primer astronauta afrodescendiente fue el cosmonauta Arnaldo Tamayo Méndez.
bala|La bala penetró su pecho, dejándolo en una situación crítica.
balón|¿Cómo lograste despejar el balón en una situación tan imposible?
castigo|Debería haber una proporción entre el castigo y el crimen.
centímetro|Cada centímetro de su piel está cubierto de tatuajes.
coca|Muchos peruanos tienen el hábito de mascar hojas de coca.
contribución|Dos aportaciones tan exiguas no son una gran contribución.
dimitir|La impudicia de nuestros gobernantes es intolerable, deberían dimitir inmediatamente.
invertir|Están pensando en invertir en la modernización de la ciudad.
necesariamente|No todo lo que ven nuestros ojos es necesariamente cierto.
protección|¿Qué es más importante, desarrollo económico o protección medio ambiental?
quema|Nadie puede negar el hecho de que el fuego quema.
regañar|No puedo regañar a Taninna. Aún es una niña pequeña.
timbre|Creo que escuché sonar el timbre. ¿Puedes chequear, por favor?
agitar|Un pájaro puede planear por el aire sin agitar sus alas.
anochecer|Cuando llegue el cambio de hora empezará a anochecer antes.
atracción|Ningún hombre puede resistir la atracción de una mujer.
barro|Vi que se cayó y estaba en el barro.
esclavitud|La esclavitud era legal en la nueva República de Texas.
fortaleza|Saber que existes me da la fortaleza para seguir adelante.
fumador|Tú ya sabías que yo jamás besaré a un fumador.
infección|No le darán el alta hasta que remita la infección.
pingüino|¿Cual es la diferencia entre un frailecillo y un pingüino?
pulpo|A mí, del pulpo, sólo me gusta comer los tentáculos.
rock|Él sólo escucha bandas de rock de los años cincuenta.
régimen|Durante este régimen se vive mejor que con el anterior.
salvaje|El salvaje me robó mis preciosas joyas y se escapó.
tendencia|Yo no me apego a ninguna tendencia política en particular.
vaquero|¿Alguna vez te has puesto un sombrero de vaquero?
ventilador|No hace falta encender el ventilador, no hace tanto calor.
verbo|El verbo "ser" tiene conjugación irregular en todos los idiomas.
vomitar|Celia tuvo arcadas muy intensas pero no llegó a vomitar.
actuación|Si se cancela la actuación ¿cuál será nuestro plan B?
colonia|Hubo una época en la que Nigeria era colonia británica.
combate|¿Será verdad que el huevo podrido combate la impotencia sexual?
conexión|La conexión está hecha una mierda. Voy a intentar reiniciarla.
consideración|El trofeo más grande que pude recibir fue la consideración.
contexto|Dependiendo del contexto, algunas palabras pueden variar mucho su significado.
criatura|¿Qué vínculo podría haber entre esa criatura y mi esposa?
diariamente|La tierra recibe diariamente una enorme cantidad de radiación solar.
enojar|Tengo muchísimo sueño. ¿Te vas a enojar si me duermo?
frenar|El ejército fue convocado para frenar a la multitud.
hada|El hada madrina aparece mucho en los cuentos de hadas.
injusticia|Becar a ese alumno vago e ignorante es una injusticia.
mojar|¿Cómo se puede comer un huevo frito sin mojar pan?
ofender|Ella no quería ofender a nadie con su comentario.
prejuicio|Las minorías étnicas combaten contra el prejuicio y la pobreza.
silbar|Mi sobrino tiene cinco años y aún no sabe silbar.
tremendamente|Las posturas de los personajes del cuadro son tremendamente expresivas.
vagar|Simplemente vagar sin rumbo puede ser una buena manera de viajar.
volante|No puedes tomar el volante por el momento: ¡has tomado!
adecuadamente|Sus partituras solo podían ser adecuadamente interpretadas por auténticos virtuosos.
busca|El policía investigó cuidadosamente el cuarto en busca de evidencia.
deprisa|Vámonos deprisa de aquí. No quiero meterme en ningún follón.
desprecio|No siento nada más que desprecio por semejante conducta deshonesta.
destacar|Es importante destacar que las consecuencias no son las mismas
dólar|Te apuesto un dólar a que Tom no se presenta.
experto|Lo mejor es pedirle a un experto que la repare.
garantizar|Si quieres garantizar la calidad en las escuelas, algo debe cambiar.
gobernante|El actual gobernante es igual que el anterior.
gotear|No me di cuenta que el vaso estaba rajado hasta que empezó a gotear.
identificar|Los símbolos químicos se utilizan para identificar los elementos químicos.
interpretación|Leí el artículo "Reseña de una interpretación de discordia cuántica".
intérprete|No conocía a la intérprete, y por fin la encontré.
inversión|Comprar una casa ha dejado de ser una buena inversión.
melocotón|Hace ya mucho tiempo que no como melocotón en almíbar.
oposición|La oposición venezolana ha presentado una queja contra el Gobierno.
pulsera|Él ojeaba su reloj de pulsera de vez en cuando.
redacción|Jim me ha señalado algunos errores gramaticales en la redacción.
sacrificar|Van a sacrificar a este buey mañana en la tarde.
seriamente|¿Estás pensando seriamente en comprar un computador de esa tienda?
torno|El número real es en torno al doble de eso.
tragedia|¿Quién hubiera pensado que semejante tragedia podía ocurrir? Es increíble.
tramar|Vicente nunca podría haber llegado a tramar algo tan sibilino y taimado como eso.
ópera|La ópera no termina hasta que cante la señora gorda.
analizar|No podemos culpar a nadie. Tenemos que analizar las circunstancias.
atardecer|Ver nubes rojas al atardecer me produce una profunda tristeza.
ateo|Él se quedó congelado cuando le dije que era ateo.
cerradura|Esta llave cada vez se atasca más en la cerradura.
continuación|Queridos oyentes, a continuación escucharán las noticias de las seis.
continuamente|Él continuamente se ha esforzado por ayudar a los pobres.
corrupción|Tenemos que luchar activamente contra la corrupción en las autoridades.
holandés|Cuando ya hable bien el holandés, charlaré con las flamencas.
hornear|Planeo hornear una torta para el cumpleaños de María.
impresora|La impresora tiene varias funciones: imprime, copia y hasta escanea.
oponer|Estoy seguro de que Tom no se va a oponer.
prioridad|La siguiente señal significa que tiene prioridad el otro carril.
rascar|El andar, el rascar y el hablar, todo es empezar.
tropezar|El grupo de payasos comenzó a tropezar mientras corrían.
verso|El mismo verso se repite en cada estrofa.
abismo|Vencido, el excampeón cayó en el abismo de la desesperación.
agencia|La agencia de viajes ha hecho la reserva para mí.
alerta|Elevaron el nivel de alerta dos veces en tres horas.
castaño|Tenía una mirada profunda y bonitos ojos de color castaño ambarino.
cruce|Él estuvo a punto de ser atropellado en el cruce.
debilidad|Eso es una política de debilidad, impotencia y confusión total.
decepción|La esperanza no es más que la decepción diferida.
descender|Si este equipo sigue jugando tan mal, volverá a descender.
distrito|No sé cuál es el código de mi distrito postal.
francés|Es bastante difícil dominar el francés en 2, 3 años.
grabar|¿Solías grabar muchas canciones de la radio en una casette?
helar|Creo que esta noche va a helar.
hormiguero|Donde viven las hormigas no se llama madriguera sino hormiguero.
limpia|Algunas cosas se vuelven más feas si se las limpia.
nombrar|¿Puedes nombrar los dos países que limitan con tres océanos?
organismo|Esta proteína es importantísima para el buen funcionamiento del organismo.
patrón|Puede que las letras estén descolocadas siguiendo un patrón concreto.
relajar|Después del ejercicio, conviene estirar y relajar los músculos.
suicidio|Hacer algo así en este momento es un suicidio político.
traición|Fueron capaces del más execrable de los crímenes: la traición.
viuda|Ana es una viuda que no sale de la iglesia.
cacao|Hay árboles de cacao alrededor de la casa de Miguel.
carbono|El dióxido de carbono no es tóxico en sí mismo.
diagnosticar|En ocasiones no es nada sencillo diagnosticar casos de autismo.
dimensión|Esto suma una nueva dimensión de complejidad al problema.
disposición|Siempre había café recién hecho a disposición de los huéspedes.
homicidio|José fue condenado a siete años por tentativa de homicidio.
impacto|El impacto de la ciencia en la sociedad es grande.
inspiración|Los momentos de estrés son también mis momentos de inspiración máxima.
ladrillo|Esperamos aportar un ladrillo a la construcción del idioma cabilo.
lector|Se supone que los encabezados capten el interés del lector.
libra|Una libra de coraje vale más que mucha suerte.
medalla|Fue la primera medalla de oro que ella había ganado.
mona|Aunque de seda se vista la mona, mona se queda.
pesimista|En general tiendo a ser pesimista con respecto al futuro.
pronunciación|Ella le dio un par de indicaciones sobre la pronunciación.
protesta|La protesta toma formas cada vez más creativas en Tatoeba.
rescatar|Estuve a punto de ahogarme al intentar rescatar a un chico.
reto|Sé que estamos a punto de enfrentarnos a un reto.
sacudir|Un terremoto de magnitud 7,1 acaba de sacudir Filipinas.
sentencia|Tom llegó a la mitad de la sentencia cuando murió.
terriblemente|Estuve en una aldea nepalesa terriblemente afectada por el seísmo.
tumbar|Me voy a tumbar por un minuto.
vicio|Pero este vicio de estar en Tatoeba nunca me sacia.
bondad|No existe grandeza donde no hay facilidad, bondad y verdad.
caminata|Tengo los dedos de los pies inflamados de la caminata.
certeza|Tengo la certeza de que Tom está en lo cierto.
decena|El establo era espacioso, con una decena de vacas que rumiaban tranquilamente.
diseñar|Aún quedan por diseñar las cuatro torres de la edificación.
estrés|El estrés térmico está afectando negativamente esta zona de manglares.
faraón|El faraón se mordió los labios pero asintió.
fijar|Sería prematuro fijar una fecha para la boda ya mismo.
humedad|Que con el calor y la humedad, no dormí bien.
marea|Solo descubres quién está nadando desnudo cuando baja la marea.
presionar|Todo lo que tienes que hacer es presionar este botón.
regular|El que conoce lo excelente, lo bueno le parece regular.
reventar|El frigorífico está a reventar de comida.
algodón|Los negros eran forzados a trabajar en campos de algodón.
atleta|Todos los profesores saben que Ann es una buena atleta.
cabilio|El español es mi segundo idioma después del cabilio.
campamento|¡Parece que en este campamento solo los maleducados tienen privilegios!
cocer|Hay que cocer las castañas por al menos quince minutos.
conectar|Su trabajo es conectar los computadores a la red.
emperador|El temible emperador les dio un ultimátum a sus opositores.
escala|Estamos planeando una vacunación a gran escala en la capital.
golondrina|¡Mi corazón es un nido para ti, golondrina mía!
ida|Yo compré un pasaje de ida y vuelta.
lanza|La punta de la lanza fue bañada en un veneno mortal.
ligeramente|Dependiendo de modelo y año, las medidas pueden diferir ligeramente.
pascua|Una canasta de huevos de pascua se sorteará este domingo.
presupuesto|Me puede dar un presupuesto del arreglo de estos zapatos.
relativamente|Para la hora que era, el supermercado estaba relativamente vacío.
ruego|Le ruego me dé su opinión sobre este artículo.
sinceramente|Sinceramente, no creo ni una palabra de lo que dices.
tercio|Apenas un tercio del país tiene acceso a la red.
abundancia|¡Qué la miseria se vaya y qué venga la abundancia!
acertar|Nadie pudo acertar, pero mi hijo disparó muy próximo.
acontecimiento|Todos los días es el aniversario de algún acontecimiento histórico.
acusación|No hay indicios sólidos que avalen tamaña acusación.
agenda|Tom anotó la hora de la reunión en su agenda.
apresurar|Sé más cuidadoso. Apresurar las cosas va a arruinar tu trabajo.
cartón|López entró en la cocina por un cartón de leche.
costilla|Dibuja esta costilla más separada de esta otra, Elsa.
cristianismo|El cristianismo, el islam y el judaísmo son religiones monoteístas.
domicilio|Tres agentes especiales del gobierno se personaron en su domicilio.
equilibrio|Él perdió el equilibrio y se cayó de la escalera.
especialidad|¿Cuál es el puntaje para aprobar esta especialidad este año?
fastidiar|Puedes estar tranquilo, que nadie te va a fastidiar.
gala|Nunca juzgues a un ejército por sus uniformes de gala.
huésped|Alguna vez conocí a un huésped que creció en Boston.
institución|La guardia civil se ha convertido en una institución lamentable.
judío|No, Adolfo; no conozco a ningún judío con ese nombre.
microonda|Colocé mi bebé dentro de la microonda y luego cerré la puerta.
novedad|Buenas, ¿cómo va la cosa? ¿Todavía no hay ninguna novedad?
percatar|Pensaba que Tom no se iba a percatar de que María no estaba.
taxista|Tuvimos una agradable charla con el taxista en el camino.
testamento|Dejó todas sus propiedades a su mujer en su testamento.
tigre|El tigre se recostó en el medio de la jaula.
ambición|Ella descubrió su ambición de convertirse en una gran científica.
armenio|¿Por qué Turquía se rehusa a reconocer el genocidio armenio?
atentamente|Déjate de tanto esparajismo, cálmate un poco y escúchame atentamente.
baja|Te veo muy mal es mejor que cojas la baja.
cirugía|Ni siquiera la cirugía plástica hará nada con tu fealdad.
demandar|Me pregunto si podrían demandar a alguien de su mismo sexo por acoso sexual.
dominio|La derivada de una función está definida en un dominio.
equivocar|Yo digo lo que creo y no me suelo equivocar.
esencia|Es realmente lamentable. Tú no comprendes en absoluto su esencia.
estampilla|¿Le puedes pegar una estampilla de 60 yenes al sobre?
exacto|¿Me explicarías el significado exacto de la palabra, por favor?
excesivamente|Acerté que el gobierno iba a subir excesivamente los impuestos.
fregar|La limpiadora es muy vaga, no quiere fregar el suelo.
gravedad|En ese punto, yo comprendí la gravedad de la situación.
ladra|El perro de al lado ladra todo el tiempo.
literalmente|Sabemos que es difícil, pero por favor, no traduzcas literalmente.
maldad|Lucifer es malvado, pero nuestros gobernantes le superan en maldad.
motocicleta|Reutilizó el motor de una vieja motocicleta para su ultraligero.
muralla|La muralla es blanca por dentro, y verde por fuera.
negociación|Fue importantísimo el papel del embajador jordano para desbloquear la negociación.
optar|Tom podrá optar a libertad condicional en cinco años.
patear|Vine aquí a patear traseros y masticar goma de mascar... Y ando sin nada de goma de mascar.
periodo|El periodo crítico en un matrimonio es durante el desayuno.
picadura|¿Hay algún antídoto contra la picadura de la mamba negra?
plenamente|Nosotros estamos plenamente consientes de la importancia de la situación.
polilla|Una polilla enorme se acaba de posar sobre mi escritorio.
porción|Las dos naciones luchaban por esa porción de tierra.
presumir|El primer paso de la ignorancia es presumir de saber.
reemplazar|Me dicen que las piezas defectuosas son fáciles de reemplazar.
resbalar|Ve despacio, porque el suelo está fregado y puedes resbalar.
robot|Tom piensa más como un robot que como una persona.
sacrificio|Un buen sacrificio es un sacrificio que no lo es.
socio|Además, volvió a encontrar a su socio predilecto: Diego Costa.
sujetar|Este robot es capaz de sujetar un huevo sin romperlo.
transportar|El conductor del camión fue detenido por transportar madera ilegal.
adaptar|Él se esforzó para adaptar su personalidad al nuevo ambiente.
adversidad|Ella sigue sonriendo aún en la cara de la adversidad.
asistencia|Sami le habló a Layla de sus faltas de asistencia.
boli|En verano siempre compro un boli de fresa después del colegio.
casamiento|Quiero participarlos a todos en la noticia de mi casamiento.
coco|¿Sabe igual el agua de coco enlatada que la natural?
completar|Acabo de completar mi álbum de la Copa del Mundo.
compositor|Él no es más que un compositor de segunda categoría.
concentración|No me hagas perder la concentración, que esto es importantísimo.
cordón|La escalera mecánica me agarró un cordón del zapato.
despejar|No llego a despejar las dudas que tengo sobre ello.
dignidad|Tom es un lambiscón de su jefe, no tiene dignidad.
euskera|Hay más de 800.000 hablantes de euskera en el mundo.
falta|Sucedió un accidente como resultado de su falta de atención.
grabación|Cuando termine la grabación, reprodúcelo y déjame escucharlo, por favor.
intervenir|Las Naciones Unidas mandaron tropas para intervenir en el conflicto.
invento|Aquel día nació el invento más importante de la humanidad.
manifestación|Esperemos que después de esta manifestación las cosas cambien radicalmente.
ordeñar|Yanni tarda siete u ocho minutos en ordeñar cada cabra.
período|Él puede quedarse bajo el agua por un gran período.
propaganda|Estamos imbuidos en propaganda simplificadora y narcotizante que nos zombifica.
raramente|Esta araña muy raramente muerde a los seres humanos.
refugio|La consistencia es el último refugio del poco imaginativo.
remordimiento|No me arrepiento de lo que hice, tampoco tengo remordimiento.
reporte|Por favor, entreguen el reporte para el final del mes.
retrato|Un retrato de mi abuelo está colgado en la pared.
soborno|Fue muy sabio de su parte rechazar el soborno.
tranquilamente|Para poder copiar tranquilamente, Alí se sentó atrás del todo.
yacer|A un enfermo no le ayuda yacer en una cama de oro.
acordeón|Tom está haciendo arreglos extremos de música contemporánea para acordeón.
bastón|No sé en dónde dejé el bastón; ¿no lo ves?
bendición|La lluvia de abril es una bendición para la tierra.
campesino|El campesino cavó un hoyo para plantar un árbol.
corredor|Él siguió a su guía a lo largo del corredor.
cría|Caminando por el parque encontré una cría de pájaro.
dictadura|Durante la dictadura franquista mis abuelos se exiliaron a Francia.
duchar|Tom dijo que se quería duchar antes de irse a la cama.
erupción|El volcán hizo erupción de repente matando a mucha gente.
esquí|No sé dónde están los guantes de esquí de Tom.
exoplaneta|Haumea no es un exoplaneta sino un planeta enano.
gravemente|La crisis energética afectará gravemente a la industria alimentaria mundial.
griego|El griego antiguo y el moderno son lenguas muy diferentes.
hembra|Muchos leones se lesionan, mientras que luchan por la hembra.
hidrógeno|Júpiter es un planeta compuesto principalmente por hidrógeno y helio.
hipótesis|¿Son lo mismo una conjetura, una teoría y una hipótesis?
iluminar|Los genios son meteoros destinados a quemarse para iluminar su siglo.
inspirar|"La arte tiene el poder de transformar, iluminar, educar, inspirar y motivar."
interlingua|La interlingua es un moderno instrumento para la comunicación internacional.
modificar|La locución un rato se usa para modificar adjetivos.
nimiedad|No comprendo por qué te altera tanto una nimiedad así.
otorgar|No te puedo otorgar ni un día más.
pandilla|Tom fue asesinado por los miembros de su propia pandilla.
pimiento|Esta salsa de pimiento está riquísima con pechugas de pollo.
potencia|En el siglo XV, Portugal fue una gran potencia colonial.
puñetazo|Mary le dio un puñetazo en la cara a Tom.
póquer|Pase lo que pase no juegues al póquer con Tom.
reclamar|Puedes reclamar la devolución de los costos de viaje.
ruso|Su conocimiento del ruso puede, para ser cortés, mejorarse aún.
tatuaje|Todo lo que quiero para Navidad es un tatuaje nuevo.
urgencia|Seguramente la ingresaran de urgencia porque la operaron muy rápido.
utilidad|Aquí está, lleva esto contigo, te podría ser de utilidad.
voleibol|Él se torció el tobillo durante un partido de voleibol.
adicción|La adicción a las drogas ha destrozado a muchas personas.
adversario|El adversario es formidable pero de juego vil y rastrero.
afrontar|Tendremos que afrontar todos los obstáculos que se nos presenten.
alivio|Al nacer y al morir siempre hay dolor y alivio.
altamente|Creo que es altamente improbable que Tom beba algo de cerveza.
bombón|No os comáis ningún bombón, los tengo contados.
cartel|Había un cartel que decía, "Prohibido pisar el césped."
categoría|¡El retrete aquí en el hotel es de primera categoría!
coronavirus|Todavía no se ha demostrado la existencia del famoso coronavirus.
ecuación|El niño no puede resolver la ecuación de tercer grado.
estufa|No te olvides de apagar la estufa antes de irte.
influir|¿Por qué te dejas influir por un cretino como ese?
instalación|Tienes que controlar la instalación eléctrica de la segunda planta.
invadir|A Hull se le dieron órdenes inmediatas de invadir Canadá.
marioneta|No... tú no eres más que una simple marioneta.
meditar|Todas las mañanas se va a meditar a un centro budista.
merced|La pobre gente estaba a la merced del cruel dictador.
molécula|El genoma de este virus es una molécula de ARN.
pela|La verdad es que la Fundéu me la pela.
racismo|El racismo es la enfermedad más peligrosa de nuestro tiempo.
rebaño|Al llevar tu rebaño a pastar, llevaste tu comida contigo.
reflejo|Mi gato mira con perplejidad su reflejo en el agua.
rehén|El rehén estaba confinado en una celda de 3 metros cuadrados.
secuestrar|A Fadil le arrestaron por secuestrar a un menor.
sándwich|El almuerzo de Tom incluye un sándwich y una manzana.
zanja|Tom retó a Mary a saltar sobre la zanja.
antibiótico|Siga tomando este antibiótico hasta que se acabe.
arrepentimiento|El arrepentimiento de no haber empezado antes será más grande.
complejo|El complejo alberga soldados casados y solteros con sus familias.
consuelo|Un consuelo celestial, no sé cómo, se apodera de mí.
divorciar|Se quieren divorciar después de cuarenta años de matrimonio.
embajador|El gobierno nombró al señor Brown como embajador en Perú.
guerrero|La premonición del guerrero jaguar se cumplió un año después.
huerto|El granjero cazó al chico robando manzanas de su huerto.
jubilar|No creo que Tomasa se vaya a jubilar jamás.
justificar|Es necesario justificar por medio de datos y fuentes.
manipular|Puedes manipular erizos cuando sus púas están agachadas, incluso acariciarlos.
monedero|Este monedero es igual al que perdí hace una semana.
morena|La morena no es un pez tan agresivo como parece.
observación|Leí el artículo "Guía práctica para la observación de exoplanetas".
ortografía|Estoy a favor de la reforma a la ortografía alemana.
perspectiva|Muchos de sus comportamientos pueden explicarse desde una perspectiva determinista.
pertenencia|La población reprimida no tenía derecho a llevarse ninguna pertenencia.
plancha|Ten cuidado con la plancha, no te vayas a quemar.
porcentaje|¿Cuál es el porcentaje de mercado extranjero para tus productos?
reflexión|El problema decía si ocurriría reflexión total de la luz.
refugiado|La bienqueriente es la madre del refugiado.
sequía|Algunas lagunas se acabarán secando si esta pertinaz sequía persiste.
transmitir|Es esencial transmitir competencias y conocimientos de generación en generación.
tripulación|Ahí estaba yo, el único miembro intacto de la tripulación.
abordar|Abordar un barco pirata podría ser peligroso para tu vida.
admiración|Su talento para el baile despierta la admiración de todos.
alojar|Este hotel puede alojar a más de 1000 huéspedes.
alterar|Le detendrá por alterar la paz de las calles.
anular|No quiero anular mi viaje, pero no me queda otra.
auricular|Olvidé levantar el auricular antes de marcar el número.
chispa|Una pequeña chispa y se quemó todo el bosque.
complicación|Una complicación más podría llevar la operación entera al traste.
comprensión|Estos números van más allá de la comprensión humana.
concebir|No logro concebir claramente esa presunta realidad que me describes.
confusión|Esta etapa se atasca en un estado de extrema confusión.
corteza|El corcho se obtiene de la corteza de los alcornoques.
desgraciadamente|Desgraciadamente me topé con el horario punta de la mañana.
elogio|Vale más la injuria inteligente que el elogio tonto.
encargo|Ya no dispongo del tiempo suficiente para terminar este encargo.
entrenamiento|Lleva muchos años de entrenamiento convertirse en un astronauta.
escombro|Hay un gran montón de escombro donde el edificio del colegio solía estar.
furgoneta|Esta calle es demasiado estrecha para maniobrar con la furgoneta.
jirafa|La coz de una jirafa puede matar a un león.
juramento|El juramento de un amante no se toma en serio.
longitud|La longitud de A es cinco veces la de B.
mandarín|Puede hablar una variedad del chino, pero no el mandarín.
maya|Los números en el maya clásico tenían una base vigesimal.
nostalgia|Tus cartas dejaban traslucir una cierta nostalgia difusa e inaprensible.
peón|Si se captura un peón, abandona el tablero de juego.
polluelo|El polluelo de vencejo caído del nido estaba totalmente indefenso.
reconocimiento|El mundo ha rendido el debido reconocimiento a su talento.
recta|El caballo se torció la pata en la recta final.
reprobar|Si no estudias vas a reprobar el examen.
revolver|Bajá el fuego, pero sin olvidarte de revolver.
secta|Mantenía en estricto secreto que formaba parte de una secta.
sorprendentemente|Mi método es sorprendentemente simple, pero el efecto es grande.
sumamente|No hay modo de procesar bien algo tan sumamente complejo.
tango|El tango es la expresión vertical de un deseo horizontal.
tanque|No sirvió de nada que el tanque estuviera blindado.
vanidad|Hemos hinchado los pechos de vanidad como unos pavos reales.
vietnamita|¿Es cierto que "Gracias" suena como "Come on" en vietnamita?
afirmación|Los experimentos han demostrado que esta afirmación es correcta.
automáticamente|Cuando uno apreta este interruptor, la cortina se abre automáticamente.
bigote|Leonardo se dejó bigote para el baile de la universidad.
bombilla|La bombilla de mi habitación se ha fundido, ¿puedes cambiarla?
característica|Es una característica vestigial propia de esta especie de aves.
carnero|Este carnero es del mismo tamaño que los demás.
cebra|Todo lo que sobró de la cebra fue la carcasa.
ceniza|Todo estaba cubierto por una capa de ceniza negruzca.
concha|Lo que tengo en mi mano es una concha endurecida.
condena|Las atrocidades del EI ameritan nuestra condena más severa.
contador|El nuevo contador de la luz es más difícil de manipular.
electrón|El protón es 1836 veces más pesado que el electrón.
freno|Alí pisó por error el acelerador en lugar del freno.
fundamento|Las matemáticas son el fundamento de todas las ciencias.
incertidumbre|La lógica es una incertidumbre entre la verdad o falsedad.
intercambio|Fabio está intentando entrar en un programa de intercambio lingüístico.
interrogar|La policía ha vuelto a interrogar a Óscar e Idoya.
invención|El lenguaje es la más importante invención del ser humano.
investigador|¿Por qué Leonardo dejó inconclusa su obra de investigador?
justamente|Créeme, estaba justamente pensando en ti antes de que entrarás.
maletín|Tom le preguntó a Mary qué tenía en el maletín.
ocasionar|Los borrachos al volante pueden ocasionar accidentes mortales.
peluca|Silvia vio su peluca amarilla en las manos del muñeco.
peluche|No soy un pez de verdad, sólo soy un peluche.
portazo|¿Por qué siempre tienes que irte dando un portazo?
precaución|Hay que tener precaución porque este líquido es extremadamente inflamable.
precisar|¿Dónde lo encontraste? En algún sitio del bosque. No podría precisar.
renta|Tom estaba feliz de que el dueño bajara la renta.
bandido|Cuando la policía entró en acción, el bandido se rindió.
capitalismo|En el capitalismo, un ciudadano no está obligado a comprar.
caridad|Tom ha dado un montón de dinero a la caridad.
celebración|Haber conseguido 100.000 frases en francés es motivo de celebración.
cemento|¿Qué vas a hacer con todo ese cemento que compraste?
cepillar|Me gusta cepillar mis dientes con esta pasta dentífrica.
champú|La avena sirve para hacer: champú, mascarillas faciales, como alimento...
consolar|Nadie te puede consolar de esa pena, salvo tú mismo.
constelación|Sirio es una estrella en la constelación de Can Mayor.
disfraz|Hubo muchos que no lo pudieron reconocer con ese disfraz.
disputa|Go es un juego de disputa y conquista de territorios.
edición|¿Cuál es más completa, la primera edición o la segunda?
enormemente|Las piruetas del payaso eran enormemente divertidas para los chicos.
escape|Nuestro escape no fue otra cosa que un milagro.
estancia|Tengo muchas anécdotas que contaros sobre mi estancia en Canarias.
extensión|En el centro, los distritos postales tienen una extensión pequeña.
fantasía|Me gustaría escribir un libro de fantasía con otro coautor.
fórmula|¿Cuál es la fórmula para calcular el área del círculo?
himno|El himno de Escocia se llama "La flor de Escocia".
implicación|La implicación era que donde había un pozo, había residentes.
indignar|En este mundo, normalmente los que tienen mayores razones para indignarse son los que menos se suelen indignar.
llanto|No pudimos soportar escuchar el patético llanto del niño enfermo.
masacre|Hubo una masacre y no tuvimos el coraje de intervenir.
micro|Como no habrá paradas, tendremos que comer en el micro.
nieta|Ella es la hija de mi hija. Es mi nieta.
pajarito|Un pajarito me contó que no estás yendo a misa.
peluquero|El peluquero le tiñó a Liisa el pelo de rubio.
perjudicar|Él parece que ni siquiera pudiera perjudicar a una mosca.
salar|Debemos salar o secar los pescados que queramos conservar hasta el invierno.
semestre|Algunos estudiantes no van a volver el semestre que viene.
sierra|Me fui a la sierra a respirar aire fresco.
abstener|Favor de abstener de fumar cuando esta el bebé.
afilar|Me dijeron que tú me podías enseñar cómo afilar un cuchillo.
aluminio|Una vez el aluminio fue más caro que el oro.
amazona|Cayetana ya es una amazona excepcional.
averiar|Se me acaba de averiar la licuadora.
bicho|Se me paró un repugnante bicho en el hombro.
básicamente|Las palabras están formadas básicamente por raíz y desinencia.
calculadora|Esta calculadora no es lo suficientemente capaz para calcular logaritmos.
ciruela|¿Qué prefieres, torta de ciruela o torta de manzana?
comunismo|El comunismo es el sistema practicado en la Unión Soviética.
concreto|Él quebró un bloque de concreto con un martillo.
conllevar|Creo que no visteis las implicaciones que podía conllevar esta póliza de seguros.
definición|Estoy totalmente de acuerdo con su definición de la amistad.
depresión|A partir de aquella depresión dejé de ser el mismo.
desempleo|Este aumento del desempleo es una consecuencia de la recesión.
enciclopedia|Esta enciclopedia es la más usada en las escuelas primarias.
enojo|Deberías buscar una forma más constructiva de expresar tu enojo.
estacionamiento|El estacionamiento en frente al banco estaba completamente lleno.
fideo|María es más flaca que un fideo.
fogata|¿Cuántos malvaviscos os comisteis al calor de la fogata?
gominola|¿Dé qué están hechos los deliciosos ositos de gominola?
improvisar|La vida nos obliga a improvisar de vez en cuando.
indicio|Ningún indicio ha resultado todavía crucial en la investigación.
infusión|Una infusión de estas raices trituradas te aliviará las molestias.
inundar|La confluencia de los ríos empezó a inundar los alrededores.
mazo|Pon el mazo de cartas sobre la mesa de roble.
microscopio|¿Conoces la diferencia entre un microscopio y un telescopio?
minoría|Solo una minoría eran traducciones literales, el resto eran adaptaciones.
monje|Era como un monje leyendo en las bibliotecas universitarias.
percibir|Tom parece capaz de percibir cuándo alguien tiene problemas.
platillo|Un Objeto Volador No Identificado no es un platillo volante.
predicción|Es extraño decirlo pero, su predicción se hizo realidad.
presentimiento|Tuve un presentimiento de que algo agradable iba a ocurrir.
provecho|Usado con inteligencia, se puede sacar buen provecho del dinero.
revolotear|Quiero ver a los pájaros revolotear sobre los árboles y llorar de alegría.
satélite|El satélite gira a la misma velocidad que la Tierra.
sinceridad|Incluso los más descreídos se sorprendieron de su sinceridad.
trasladar|¿Necesitabas a alguien que te ayudase a trasladar el frigo?
verter|Asegúrese de no verter agua sobre el teclado.
avenida|Ellos vivían en un lujoso caserón en la avenida principal.
bailarín|La actuación grácil del bailarín hechizó a la audiencia.
carnaval|El carnaval es un tiempo de ayuno y recogimiento espiritual.
champán|¿Por qué suben a la superficie las burbujas de champán?
cometa|¿Cuál es la diferencia entre un asteroide y un cometa?
cooperación|El alcalde pidió la cooperación de todos los grupos políticos.
coste|Se quejan del coste de vida en Tokio con frecuencia.
creatividad|Nos gusta la calidad, la cantidad, la creatividad y compartir.
diversidad|En esta región hay una gran diversidad genética de tubérculos.
empeño|Desiste de tu empeño o tendrás que afrontar las consecuencias.
espectador|Todo lo que pedimos es televisión que dignifique al espectador.
gestión|Al senado no le gusta la gestión de la ministra.
gradualmente|Mientras se iba, su silueta desaparecía gradualmente bajo la nieve.
grúa|Por supuesto que se requiere licencia para operar una grúa.
habitualmente|Hay alcohólicos que habitualmente se dedican al consumo subrepticio de alcohol.
hervir|Ni siquiera sé hervir agua, mucho menos asar un pavo.
maceta|Se pueden ver unas flores en maceta por la ventana.
municipio|Viana es un municipio brasilero de aproximadamente 65 mil habitantes.
murmurar|Tiendo a murmurar en algunas ocasiones.
músico|Raul Seixas es un músico muy famoso entre los brasileños.
noción|Los niños no tienen noción del bien y el mal.
obstáculo|Ella tiene la maravillosa habilidad de sobreponerse a cualquier obstáculo.
orbitar|A Neptuno le toma 165 años orbitar alrededor del sol.
palomita|A Omer se le fue la palomita por el otro lado.
perpetua|Tom fue condenado a perpetua por haberle disparado a Mary.
piedad|No van a tener ningún tipo de piedad con nosotros.
rabo|Se fue con el rabo entre las piernas.
recortar|María necesita recortar con regularidad sus pestañas internas por un optometrista.
reptil|La tortuga es un reptil que se mueve lentamente.
rodeo|La calle por donde debía ir estaba en obras y tuve que dar un rodeo.
sardina|La sardina evitó al atún en el último momento.
separación|La muerte es la separación del alma y del cuerpo.
sindicato|El sindicato ha suspendido hoy su huelga de 24 horas.
suministro|Me han cortado el suministro de electricidad, gas y agua.
triángulo|Un triángulo equilátero tiene tres lados y tres ángulos iguales.
técnica|Él está practicando técnica de respiración para reducir el estrés.
valija|Tom abrió su valija y sacó una camisa limpia.
aburrimiento|La curiosidad y el aburrimiento sirven para aprovechar el cerebro.
acuarela|En la escuela pintábamos a menudo con pinceles y acuarela.
antena|¿Hay algún problema con la antena colectiva de la comunidad?
apuro|Escrita en un apuro, su carta era difícil de leer.
armadura|La armadura no tenía la pieza para proteger la cara.
bola|No puedo entender por qué ella no me da bola.
brote|No puede haber un rebrote si nunca hubo un brote.
calificación|¿A cuántos estudiantes les has dado la máxima calificación?
canilla|La mayoría de los japoneses toman agua de la canilla.
carné|Ella no es bastante mayor para sacar un carné de conducción.
choque|Anoche oí un choque cerca de las diez en punto.
cigüeña|La cigüeña comenzó a castañetear con el pico.
cochera|Tom quiere vender todo lo que hay en su cochera.
convenientemente|Habríamos de disponer de más tiempo para poder solucionarlo convenientemente.
creación|Estoy en contra de la creación de la nueva ley.
criminal|La policía ordenó que el criminal les entregara el arma.
crucigrama|Olivia resolvió un crucigrama que nadie antes había podido resolver.
cumbre|Dimos la gran andada para llegar a la cumbre.
definir|Tenía que definir algunos límites, decirle qué pasa.
depilar|¿Cuándo te vas a depilar esas cejas?
desatar|No soy digno de desatar las correas de su calzado.
descarga|Este programa posee ambas capacidades, de descarga y de subida.
donación|¿Hay alguna religión que no permita la donación de órganos?
entendimiento|Su idea va más allá del alcance de mi entendimiento.
episodio|No repetiré un episodio tan rocambolesco como el de ayer.
felizmente|Natalia y Felipe llevan más de cincuenta años felizmente casados.
físicamente|Generalmente los hombres son físicamente más fuertes que las mujeres.
gasolinera|¿Queda alguna gasolinera donde todavía no sirvan gasolina sin plomo?
globo|¿Alguna vez has inflado un globo tan grande como este?
golosina|Un helado es un alimento, no solo una golosina.
gozar|Tengo la suerte de gozar de buena salud.
graduación|¿Qué te vas a poner para ir a la graduación?
hinchar|Soy incapaz de hinchar esta colchoneta solo con mis pulmones.
incendiar|Una cerilla no puede incendiar un bosque, en cambio, muchas latas de gasolina y mecheros, sí pueden.
infinidad|El terreno tenía infinidad de árboles frutales robustos y lozanos.
ingenio|Lo que le faltaba de ingenio lo compensaba con energía.
interferir|Interferir en un funeral es una grave falta de respeto.
jardinero|El jardinero dijo que los fertilizantes minerales son más eficaces.
lesión|Mary ya casi se ha recuperado totalmente de su lesión.
localizar|Juan no sabe localizar su propio país en el mapa.
manejo|Él tiene un buen manejo en la lectura del francés.
mansión|Son ricos. Viven en una lujosa mansión junto al mar.
mito|¿Es peligroso tragarse un chicle o solo es un mito?
mora|Mora tras mora, acabamos recogiendo dos cestos llenos de ellas.
moño|Las perogrulladas de Valentina me tienen ya hasta el moño.
peinar|Ella siempre se hace peinar por un famoso peluquero.
portón|Tom le pidió a María que abra el portón.
potencial|Desde el punto de vista cualitativo, todavía veo mucho potencial.
progresar|No cesas de progresar, estoy muy orgulloso de ti.
pulsar|Todo lo que tienes que hacer es pulsar el botón.
puntuación|Las reglas de puntuación cambian de un idioma a otro.
pupitre|¿De quién es el libro que está sobre el pupitre?
puré|¡Puré con picatostes! ¡Bien! ¡Me encanta el puré con tropezones!
pétalo|Las mujeres son como un pétalo de una rosa - suaves y hermosas.
reproducir|Los programadores están intentando reproducir el error para poder corregirlo.
retroceder|No podemos retroceder a nuestros tiempos juveniles.
rifle|Un disparo de rifle rompió la calma de la madrugada.
salpicar|Saltó del trampolín, hizo un tirabuzón y cayó en el agua sin apenas salpicar.
seña|Él me hizo una seña de que me quedara quieto.
suspiro|Este libro parece larguísimo pero se lee en un suspiro.
albergar|Estos dormitorios aún no están acondicionados para albergar a clientes.
aprobación|Yo estaría agradecido por su aprobación a esta demanda.
arresto|La familia Jackson se desprestigió tras el arresto de Tom.
caracterizar|Si tuvieras que caracterizar a tu mujer con tres palabras, ¿cuáles elegirías?
censura|La tan cacareada moción de censura nunca llegó a término.
chiripa|Nos fugamos por una alcantarilla que descubrimos por pura chiripa.
colmo|Carecer de libros propios es el colmo de la miseria.
componente|La danza es un importante componente cultural de la humanidad.
congelador|Se puede congelar un alimento sin necesidad de un congelador.
consumidor|Si no reducen los impuestos al consumidor, no hay acuerdo.
corpus|He añadido 51515 frases en portugués al corpus de Tatoeba.
denuncia|La víctima no quiso presentar una denuncia contra los agresores.
destrucción|Nadie debería tener acceso a un arma de destrucción masiva.
dictar|Tom no cree que su género le deba dictar cómo actuar.
dosis|Él médico le recetó dos dosis diarias al paciente.
estrictamente|Lo que te voy a decir es estrictamente entre nosotros.
eternamente|Piensas que no importa caer eternamente si se logra escapar.
ferrocarril|Millones de viajeros de ferrocarril en Alemania pueden respirar tranquilos.
fluidamente|Quizás pueda hablar fluidamente dentro de un mes.
fuertemente|Que un chiste sea divertido depende fuertemente de la cultura.
igualmente|Todos se oponían, pero Sally y Bob se casaron igualmente.
indicación|Una indicación de usted es bastante.
inflación|La inflación está dando al país muchos quebraderos de cabeza.
intensidad|Estar sin la intensidad de la densidad es una absurdería.
jengibre|Tom y Mary hicieron unas ardillas de pan de jengibre.
lema|Mejor sufrir que morir, es el lema de los humanos.
limitar|La vergüenza puede limitar lo que la ley no prohíbe.
mejillón|Las empanadillas de mejillón y huevo las hizo mi hermana.
mentiroso|Resultó que él no era nada más que un mentiroso.
padrastro|Tom se lleva bien con el padrastro de Mary.
parrilla|El chorizo estuvo mucho tiempo en la parrilla, y se quemó.
pop|¡Hoy es el cumpleaños de la reina del pop Kylie Minogue!
protagonista|Sin embargo, el protagonista es consciente de sus propios errores.
reposar|Te ves cansado. Deberías reposar por una o dos horas.
superstición|El ser humano ha convivido con la superstición durante milenios.
taco|Mi taco de repes no es tan gordo como el tuyo.
telescopio|El telescopio Hubble registró el nacimiento de una nueva estrella.
trasto|Tira ese trasto y dispondrás de mucho sitio nuevo.
trazar|Debemos trazar la línea entre asuntos públicos y privados.
untar|Tienes que untar la tostada con mantequilla cuando esté caliente.
votación|Las papeletas de la votación eran de tres colores diferentes.
yate|Este yate de pasajeros va desde Valencia hasta Roma costeando.
apodo|Sabemos que su apodo es Ju, ¿pero cómo se llama?
arbusto|Hacía mucho calor, y ni un solo arbusto daba sombra.
atajo|No podremos llegar al puerto a tiempo. Tomemos un atajo.
barbaridad|Cada enero suben los precios de los alimentos una barbaridad.
baúl|Quiero comprar la réplica de un baúl del siglo XVIII.
bombardeo|¿Cuál de los tres edificios se derrumbó durante el bombardeo?
calentamiento|En este proceso, el calentamiento se realiza de tres formas.
captura|La captura del príncipe por el rey llevó a otra guerra.
castellano|El euskera es un idioma más difícil que el castellano.
chupar|Él tiene un hábito de chupar su lápiz.
ciclista|Es por eso que no soy un ciclista ávido.
corpiño|Estaría bien que este corpiño fuera restaurado y expuesto en un museo.
croqueta|La croqueta cuesta más cara que los otros salados.
cultivo|El maíz es el cultivo más subsidiado en Estados unidos.
descifrar|No existe contraseña que un buen hacker no pueda descifrar.
desmoronar|Ese edificio se puede desmoronar en cualquier momento.
escalofrío|Un escalofrío me recorre la espalda cuando veo al ladrón.
escrúpulo|Tenía un poco de escrúpulo sobre hacer ese tipo de cosas.
exactitud|No sé cómo eres capaz de imitarlo con tanta exactitud.
exclamar|No paraban de exclamar lo mismo una y otra vez.
explorador|El explorador oteaba el horizonte desde lo alto del risco.
facilitar|La responsabilidad de Sami es la de facilitar la investigación.
florero|Tomó una flor del florero y me la tendió.
campeonato|No nos preparamos para el campeonato, de ahí nuestra derrota.
fundir|Sólo con luz solar concentrada se pueden fundir metales.
granizo|La caída de granizo en Bs As provocó grandes destrozos.
heredero|La reina fracasó en darle un heredero varón al rey.
hipocresía|Muchos afirman que la hipocresía es peor que la ignorancia.
identificación|¿Cuál es el código de identificación fiscal de la empresa?
inesperadamente|A esta altitud el tiempo puede cambiar rápida e inesperadamente.
inflamación|La inflamación del peritoneo, causada por alguna infección, provoca peritonitis.
ingeniería|No es magia potagia, es ciencia aplicada, o sea, ingeniería.
iniciativa|Se lo pregunto a usted, el que impulsó esta iniciativa.
irritar|Mejor que manipules esto con guantes porque te puede irritar la piel.
libremente|A mí, así me gusta mi vida, andando libremente afuera.
mecanismo|Al final Tomasa se va a acabar cargando el mecanismo.
mendigo|No necesitas un lenguaje para entender qué quiere el mendigo.
miga|Del pan me gusta más la corteza que la miga.
mitología|Esta figura representa a un dios de la mitología Tupí.
monja|Cuando se hizo monja tomó el nombre de "hermana Teresa".
mugre|Toda esta mugre no va a ser fácil de quitar.
naturalmente|«Tienes un acento extranjero». «Naturalmente. No soy turco, soy brasileño».
navaja|Ay no, me salió una verruga. ¿Dónde dejé la navaja?
orador|La voz del orador se escucha bien en toda la sala.
pandemia|Deberían cancelarse todas las fiestas hasta que la pandemia remita.
plaga|Muy a menudo la hambruna es acompañada por la plaga.
plantear|Te lo puedo plantear de otro modo si quieres.
polémica|Después de las palabras de Celeste, la polémica está servida.
presidenta|La presidenta parecía como si no creyera su explicación.
profeta|Los musulmanes se adhieren a las enseñanzas del profeta Mohammed.
proporción|Pues, al menos en proporción, no es tanto como parece.
puchero|Había una cucaracha enorme entre el puchero y el cascanueces.
rasgo|La curiosidad es un rasgo definitorio de los seres humanos.
rebosar|La cubeta estaba llena, casi a rebosar, de anguilas vivas.
recrear|El toki pona es un intento de recrear el primer idioma hablado en las cuevas de África.
rescate|El equipo de rescate nunca encontró a los cuatro individuos.
revisión|La revisión de la ley no puede demorar más.
sanción|Una falta así no se enmienda con una simple sanción.
sobornar|Tom no pudo sobornar a Mary. Sin embargo, lo intentó.
sobrevolar|Lindbergh fue el primer hombre en sobrevolar el Océano Atlántico.
suavemente|La sotana del sacerdote se ondulaba suavemente en el viento.
submarino|El ambiente dentro del submarino no era adecuado para claustrofóbicos.
tonelada|Media tonelada de cocaína fue encontrada entre la carga del camión.
torturar|Ahí va un hombre más que torturar en el infierno.
administración|Necesitamos a alguien que tenga algo de experiencia en administración.
ahuyentar|No puedo ahuyentar a los pájaros. No soy un espantapájaros.
albóndiga|¿Quién se comió la última albóndiga?
alegremente|Chris siguió a los dos y saludó alegremente a Kate.
aparición|La aparición de estereotipos y la televisión están muy relacionados.
arrepentir|Te vas a arrepentir si lo dejas a medio camino.
artrosis|Los climas húmedos son perjudiciales para las personas con artrosis.
aurora|Cantaré hasta la aurora para brizar la salida del sol.
auxilio|Sin el auxilio de las estrellas, perdimos irremediablemente el rumbo.
calzado|Ellos compran y venden calzado y ropa en aquella tienda.
cañón|Nunca uses un cañón para matar a una mosca.
colaboración|¿Te interesa si nos juntamos y discutimos una posible colaboración?
combinación|El tiempo es una combinación fugaz de memoria y esperanza.
consola|Ten cuidado, no vayas a cargarte la consola de videojuegos.
convicción|Una opinión es terrible sólo si es una convicción.
corrección|Pronuncia con corrección, pero tiene un vocabulario muy limitado.
cuervo|Le dijo el grajo al cuervo: quítate allá, que tiznas.
depositar|Se prohíbe depositar aquí, bajo pena de multa, basura y escombros.
desembocar|La desesperanza puede desembocar en el suicidio.
diarrea|Llevo todo el día con dolor de tripa y diarrea.
diputado|Interrumpieron la intervención del diputado con panderetas, silbatos y carracas.
discoteca|Cuando era estudiante, solía ir con frecuencia a la discoteca.
encuesta|Para participar en esta encuesta online, podemos solicitarle información personal.
entierro|El entierro se celebró en un día frío y seco.
escondite|Apenas se quitaron, el niño salió de su escondite.
estadística|Nunca creas una estadística que no hayas falsificado tú mismo.
fraude|Muchos piensan que los atentados del 11/9 fueron un fraude.
hidroavión|¿Qué conocimientos específicos se requieren para poder pilotar un hidroavión?
importación|La importación japonesa de bienes manufacturados se ha incrementado considerablemente.
lazo|Ella llevaba un lazo como el de su madre.
lombriz|Hay una lombriz de tierra debajo de la piedra.
masaje|¿Quieres que yo te dé un masaje en el pecho?
olímpico|Michael Phelps es ahora el olímpico más galardonado de todos los tiempos.
perdedor|Confío en que, a la larga, no seré un perdedor.
propagar|No es bueno propagar rumores falsos.
reinar|Más vale reinar en el Infierno que servir en el Cielo.
resolución|El primer ministro no cedió una pulgada en su resolución.
sanguijuela|La sanguijuela es una criatura que se alimenta de sangre.
show|Los jóvenes hicieron fila para comprar las entradas del show.
sonda|La sonda espacial solitaria atravesó los coloridos anillos de Saturno.
taburete|Este taburete rechina demasiado... ¿no estará a punto de romperse?
testimonio|Los testigos podían haber refutado el testimonio falso del sospechoso.
turco|Espero que algún día pueda leer un libro en turco.
visa|Tom fue a la embajada australiana a conseguir una visa.
zombi|Juan soñó que lo había mordido un zombi.
índice|Tom atrapó un mosquito entre su pulgar y su índice.
andén|El próximo tren hacia el aeropuerto sale del andén 2.
ansiedad|¡Libérate de la tristeza, la ansiedad y el miedo!
anteriormente|Él no negó que anteriormente estuvo involucrado en el programa.
articulación|El hombro forma la articulación entre el brazo y el tronco.
ascenso|Estados Unidos no puede frenar el ascenso de China.
aterrizaje|El piloto realizó un aterrizaje de emergencia en el desierto.
bancarrota|Se rumorea que él se fue a la bancarrota.
bloque|La India y China son dos países del bloque BRIC.
camarón|Estos tacos de camarón son fáciles de hacer y son exquisitos.
cancha|Los niños del pueblo están jugando fútbol en una cancha.
chatarra|¡Increíble! ¡Después de tanto tiempo esa chatarra todavía funciona!
crustáceo|Las cochinillas de la humedad en realidad son un tipo de crustáceo.
delantero|No sé quién es el delantero de mi equipo.
despensa|¿No oyes un tintineo extraño que viene de la despensa?
detective|Tom piensa que está siendo seguido por un detective privado.
eje|La Tierra está inclinada en relación a su propio eje.
excepcionalmente|Un apuesto príncipe conoció a una excepcionalmente bella princesa.
expedición|La expedición fracasó debido a las inesperadas inclemencias del tiempo.
favorecer|Es importante favorecer un ambiente empático.
fibra|La achicoria es una bebida muy rica en fibra.
fotógrafo|Ese fotógrafo es un experto haciendo fotografías a contraluz.
fragancia|Una fragancia indescriptible emanaba de las flores de loto.
gema|La gema que compré en la tienda es auténtica.
gratitud|El que espera gratitud en la política es un optimista incorregible.
hospedar|La verdad es que hice lo imposible para hospedar a Tom.
ideal|La desigualdad absoluta también es corrosiva para nuestro ideal democrático.
infinitamente|Como soy es infinitamente más importante que lo que tengo.
inyección|Mi cola todavía me duele a causa de aquella inyección.
kanji|No seas flojo, usa el kanji que te enseñaron.
manzano|Recoge las hojas secas del manzano y limpia el jardín.
maullar|No puedo maullar como un gato. ¡Soy un ratón!
monitor|La imagen del monitor no tenía los colores bien calibrados.
mudanza|Al final no vamos a poder ayudarte con la mudanza.
multar|Te pueden multar por saltarte el semáforo en rojo.
mérito|Es demasiado modesta para reconocer su propio mérito.
naipe|El naipe que ocultas seguro que es un as.
objeción|Él rechazaba cualquier objeción que le pusieran a la propuesta.
ondear|Ese ruido lo provoca el ondear de las banderas en los mástiles.
parcela|El viento arrasó con todo lo plantado en esa parcela.
parpadear|Este tubo fluorescente empieza a parpadear. Tendremos que cambiarlo.
partícula|Muchos nobles auténticos no tenían una partícula nobiliaria en sus nombres.
patada|La patada en la espinilla me hizo ver las estrellas.
patito|El patito feo se convirtió en un hermoso cisne blanco.
perecer|La gente prefiere perecer a cambiar sus hábitos.
persuadir|A veces es difícil persuadir a los niños a comer.
pomo|El pomo se desprendió de la puerta cuando lo agarré.
popularidad|La ciudad está ganando popularidad como un importante destino turístico.
posesión|Portugal ha despenalizado la posesión de drogas para consumo personal.
preferencia|Ella tiene una inusual preferencia por las novelas de crimen.
programación|¿Qué lenguaje de programación le gusta a todo el mundo?
proposición|La legitimidad de esa proposición de ley es muy controvertida.
recuperación|Después del primer año la recuperación del paciente se estancó.
redactar|¿Por qué os resulta con difícil redactar frases que suenen naturales?
riñón|Nuestra nueva tele nos costó un riñón.
selección|Ninguna de esas tres será rival de la selección española.
shock|Las niñas que estaban en el lugar recibieron un shock.
sobresalir|Eso no tiene que sobresalir tanto.
suegro|Él es el padre de mi mujer. Es mi suegro.
superhéroe|¿Te gustaría tomarte un té con tu superhéroe favorito?
termómetro|La enfermera le tomó la temperatura con un termómetro.
trompeta|La corneta es más fácil de tocar que la trompeta.
vainilla|Probad a hacerla con claras de huevo batidas y vainilla.
verificar|Nunca cruces la calle sin comenzar por verificar que no vengan vehículos.
vigor|Él dijo haber perdido su vigor a los cuarenta.
volcar|Una gran ola hizo volcar al ferry.
ángulo|El ángulo agudo es más cerrado que el ángulo recto.
órbita|La Pioneer 10 cruzó la órbita de Plutón en 1983.
acatar|Todos debemos acatar las leyes para vivir en cualquier sociedad.
acuario|¿De verdad se puede entrenar un pez en un acuario?
aplauso|La cortina descendió en medio del salvaje aplauso de la audiencia.
bahía|El monte Fuji es hermoso visto desde la bahía Suruga.
barrera|Una barrera en el medio hace el amor más fuerte.
bote|En ese bote gigantesco hay cientos de bolas de vidrio.
buque|El Capitán Jackson está al mando del buque insignia.
búho|¿Cuál es la diferencia entre un búho y una lechuza?
calamidad|El gobierno socialista llevó la calamidad a mi nación.
cana|La noche del sábado eché una cana al aire.
capricho|A veces te puedes dar un capricho con algún lujo.
circulación|La Segunda Familia del Real ya está en circulación.
cohete|Nuestros cálculos muestran que el cohete está fuera de curso.
comandante|Un comandante tuvo que tomar el mando de la división.
comprador|Estoy haciendo negocios con un comprador de tierras.
cortesía|El Presidente me hizo la cortesía de responder mi carta.
cálculo|Dicen algunos que mi clase de cálculo es un culto.
cántaro|Fue a la fuente y llenó un cántaro con agua.
dedicación|La dedicación de Carlota a la lexicografía siempre fue vocacional.
defensor|Mahatma Gandhi, el defensor de la no-violencia, nació en 1869.
delegado|Elijan un delegado por cada grupo.
delincuente|El delincuente intentó huir corriendo, pero la policía lo detuvo.
disciplina|José compró carpetas coloridas para archivar sus tareas por disciplina.
ego|Las naciones tienen su ego, al igual que las personas.
elfo|Creo que he visto a un elfo en el bosque.
embustero|Todos saben que eres un caradura y un embustero.
epidemia|Últimamente se ha hablado incluso de una epidemia de amor.
escalón|Sólo el escalón superior tiene acceso a los mejores formadores.
fósforo|Un hombre se me acercó y me pidió un fósforo.
gatillo|El hombre se armó de valor y apretó el gatillo.
hambruna|A causa de la hambruna, el ganado murió de hambre.
homenaje|Esto es un pequeño homenaje a todos mis profesores.
ilustración|Compré el libro por la fantástica ilustración de la portada.
incremento|El incremento es muy marcado porque sigue una secuencia logarítmica.
inquietar|Algo inconcreto comenzó a inquietar a nuestras monturas.
ligar|Espero poder ligar los dos pedacitos.
madrina|Mi madrina me trajo este muñeco de porcelana de Rusia.
mama|¿Sabías que los hombres pueden tener cáncer de mama?
manteca|La manteca y el queso se hacen con leche.
manuscrito|Él me enseñó el manuscrito de su nueva obra.
mayonesa|Es la primera vez que mezclo ají con mayonesa.
medicación|La inflamación fue remitiendo lentamente gracias a la medicación.
mimar|No puedo mimar a Ken en presencia de la profesora.
ministra|La antigua ministra de energía salió electa presidente el domingo.
multinacional|Es inútil litigar contra esa multinacional, tiene los mejores abogados del mundo.
núcleo|El núcleo del átomo está rodeado de una nube de electrones.
océano|Estudio los seres vivos que habitan las profundidades del océano.
originalmente|Hulk es verdoso pero originalmente fue concebido de color gris.
padrino|Eres un buen compositor, pero necesitas un padrino para triunfar.
panel|Un panel es un trozo de vidrio en una ventana.
participación|Él está haciendo una activa participación en la política.
particularmente|Me llamó la atención que tenía unas piernas particularmente largas.
poste|Un camión derribó un poste de luz y un semáforo.
psiquiatra|¿Tomas actualmente algún medicamento que te haya prescrito un psiquiatra?
razonar|Hay con gente con la que no se puede razonar.
recitar|Su hija es capaz de recitar un montón de poemas.
repollo|¿Cuál es la diferencia entre el repollo y la lechuga?
reportar|Las estaciones de noticias utilizan helicópteros para reportar el tráfico.
sorabo|Ella puede hablar no solo alemán, sino también bajo sorabo.
subida|La subida de precios es el resultado de múltiples factores.
supervivencia|Esa es, además, la premisa indispensable de la supervivencia humana.
tacto|Voy a tener que contérselo con muchísimo tacto.
traidor|–¡Pardiez! –masculló Jairo–. ¡Entonces Gabriel es un verdadero traidor infame!
trueno|¿Cuántos segundos has contado entre el relámpago y el trueno?
tuerto|En el reino de los ciegos, el tuerto es rey.
vajilla|"¿Te puedo ayudar con la vajilla?" "Si quieres, puedes secar."
violación|Dijeron que fue una clara violación de la ley internacional.
violentamente|Casi todos los presentes estamos en contra de manifestarnos violentamente.
abanico|En verano, mucha gente usa el abanico para refrescarse.
agotamiento|¡Pobres esclavos! El agotamiento se les ve en la cara.
ají|A partir de ese día, nunca comió un ají picante.
alardear|No me gusta alardear, pero soy un clarinetista bastante bueno.
amainar|La lluvia acaba de amainar. Podemos comenzar.
anhelo|La vida eterna es un anhelo imparable del ser humano.
arrodillar|No van a volverse a arrodillar ante nadie.
bicarbonato|Las cucarachas no pueden metabolizar el bicarbonato diluido en agua.
campanario|Oigo a las cigüeñas crotorar desde lo alto del campanario.
catalejo|Este catalejo con incrustaciones de nácar perteneció a mi tatarabuelo.
cautela|Iglesias entra en campaña con cautela para no perder apoyos.
cera|El museo Grévin es famoso por sus estatuas de cera.
chef|El chef japonés era especialista en elaborar sushi.
circuito|Usted debe desconectar la alimentación antes de comprobar el circuito.
cobertura|La cobertura mediática hacia nuestros países no es muy buena.
condón|Con una risita de vergüenza, ella le tendió el condón.
correspondencia|Un código postal es un número para la correspondencia.
cómic|Tú leerás el primer cómic de "Los Cuatro Fantásticos".
demora|Este asunto es muy importante. Tenemos que resolverlo sin demora.
efectivamente|Para traducir efectivamente, piensa en conceptos y no en palabras.
eludir|Esta vez no vas a eludir tu castigo.
espectro|El espectro tenía los ojos de un azul acuoso hipnótico.
establo|Amontona toda la paja en esa esquina del establo.
extraterrestre|Esto no es un extraterrestre, es sólo un animalito raro.
firmemente|Ella se cubría firmemente las orejas con las manos.
flaco|Stan Laurel era "el flaco"; Oliver Hardy era "el gordo".
folleto|¿Podría darme otra copia de este folleto?
francamente|Para decirlo francamente, no quiero que vengas a nuestra fiesta.
gobernador|En este país, cualquier tilingo es gobernador, diputado o senador.
gramo|Pon un gramo de audacia en todo lo que hagas.
hockey|Me gustan tales deportes como el boxeo y el hockey.
improvisación|A decir verdad, no soy muy dado a la improvisación.
incubadora|Me dicen que hay un problema técnico con una incubadora.
intervención|La intervención estatal debe hacerse generando incentivos correctos e intensos.
lamer|Besar a alguien que fuma es como lamer un cenicero.
    """.trimIndent().lines().associate { line ->
        val i = line.indexOf('|')
        line.substring(0, i) to line.substring(i + 1)
    }

    fun forLemma(lemma: String): String? = BY_LEMMA[lemma]
    val size: Int get() = BY_LEMMA.size
}
