# Diseño v1.1 - Ahorcado

## Qué cambia respecto a la v1.0
- Nuevo modo de competición para 2 jugadores, al mejor de 5 partidas
- Repetir una letra ya dicha no cuenta como intento
- Menú al principio para elegir modo (1 jugador o 2 jugadores)

## Clases

**Partida** (se modifica)
- yaUsada(char letra) -> nuevo, dice si esa letra ya se había dicho
- probarLetra no cambia, pero desde fuera se comprueba antes con yaUsada
  para no gastar un intento si la letra está repetida

**Juego** (nueva)
- Saco aquí el bucle de una partida que antes estaba en el Main,
  para poder usarlo en los dos modos sin repetir código
- jugar(Partida partida, Scanner teclado) -> juega la partida entera
  (dibujo, fallos, pedir letra...) y devuelve true si se ha adivinado la palabra

**Competicion** (nueva)
- Guarda los nombres de los 2 jugadores y las partidas ganadas por cada uno
- VICTORIAS_PARA_GANAR = 3 (mejor de 5)
- jugar() -> va alternando: en cada partida un jugador pone la palabra y
  el otro adivina. En la siguiente se cambian los papeles
- Si el que adivina acierta, gana él la partida; si no, la gana el que puso la palabra
- Después de cada partida se enseña el marcador
- Termina cuando alguien llega a 3 victorias

**Main** (se modifica)
- Enseña un menú: 1 jugador o 2 jugadores
- Modo 1: como en la v1.0, pero usando Juego
- Modo 2: pide los nombres y crea una Competicion

**Diccionario** y **Dibujo** no cambian.

## Cómo se oculta la palabra
El jugador que pone la palabra la escribe y después se imprimen muchas
líneas en blanco para que desaparezca de la pantalla antes de que juegue el otro.

## Cómo va una competición
1. Se piden los nombres de los dos jugadores
2. El jugador que propone escribe la palabra y se oculta
3. El otro jugador la intenta adivinar con las reglas normales
4. Se suma la victoria al que corresponda y se enseña el marcador
5. Se cambian los papeles y se repite hasta que alguien llegue a 3
6. Se anuncia el ganador de la competición