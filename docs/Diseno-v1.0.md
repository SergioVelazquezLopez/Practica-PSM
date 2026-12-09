# Diseño v1.0 - Ahorcado

## Clases

**Diccionario**
- Tiene un array de String con las palabras.
- elegirPalabra() -> devuelve una al azar (con Random)

**Partida**
- Guarda la palabra secreta, las letras que se van diciendo (lista de char) y los fallos
- MAX_FALLOS = 6
- probarLetra(char letra) -> la paso a minúscula, la guardo en las letras usadas
  y si no está en la palabra sumo un fallo. Devuelve true si acierta
- getPalabraOculta() -> la palabra con las letras acertadas y guiones donde no (ej: "_ a _ _ a")
- getFallos()
- haGanado() -> cuando están todas las letras acertadas
- haPerdido() -> cuando fallos llega a 6

**Dibujo**
- Array con 7 dibujos del muñeco (de 0 a 6 fallos)
- dibujar(int fallos) -> devuelve el que toca

**Main**
- Crea el diccionario y la partida y hace el bucle del juego leyendo con Scanner

## Cómo va una partida
1. Se elige una palabra y se crea la partida
2. Se muestra el dibujo, la palabra con guiones y los fallos
3. El jugador mete una letra y se comprueba
4. Se repite hasta que gane o pierda
5. Si gana, mensaje de victoria; si pierde, mensaje de derrota y se enseña la palabra