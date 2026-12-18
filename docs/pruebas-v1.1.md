# Pruebas v1.1

## Pruebas nuevas (v1.1)

| # | Caso de prueba | Resultado esperado | ¿Supera? |
|---|---|---|---|
| 1 | Menú: elegir una opción que no es 1 ni 2 | Vuelve a pedir la opción |Si|
| 2 | Modo 2: escribir la palabra secreta | La palabra desaparece de la pantalla |Si|
| 3 | Modo 2: palabra con números, tildes o espacios | Avisa y vuelve a pedirla |No|
| 4 | Modo 2: roles alternos | El que pone la palabra en la partida 1 adivina en la 2 |Si|
| 5 | Modo 2: el adivinador acierta | Gana la partida el que adivina |Si|
| 6 | Modo 2: el adivinador falla | Gana la partida el que puso la palabra |Si|
| 7 | Modo 2: marcador | Se actualiza tras cada partida |Si|
| 8 | Modo 2: fin de la competición | Termina al llegar a 3 victorias y anuncia el ganador |Si|
| 9 | Repetir una letra fallada | Avisa y no suma fallo |Si|
| 10 | Repetir una letra acertada | Avisa y no cambia nada |Si|
| 11 | Repetir una letra en mayúscula ("a" y luego "A") | Avisa y no suma fallo |Si|
| 12 | Intentar con una tilde, un número o un símbolo | Avisa y no suma fallo |Si|

## Regresión: pruebas de la v1.0 (modo 1)

| # | Caso de prueba | Resultado esperado | ¿Supera? |
|---|---|---|---|
| R1 | Iniciar el juego | Muñeco vacío, 0/6 y la palabra con guiones |Si|
| R2 | Acertar una letra | Aparece en su posición y no suma fallo |Si|
| R3 | Acertar una letra que se repite en la palabra | Aparece en todas sus posiciones |Si|
| R4 | Fallar una letra | Suma 1 fallo y el dibujo avanza |Si|
| R5 | Escribir una letra en mayúscula | Funciona igual que en minúscula |Si|
| R6 | Pulsar Enter sin escribir | Avisa y no cuenta como fallo |Si|
| R7 | Escribir varias letras ("abc") | Solo se tiene en cuenta la primera |Si|
| R8 | Completar la palabra | Mensaje de victoria y fin del juego |Si|
| R9 | Llegar a 6 fallos | Muñeco completo y mensaje de derrota con la palabra |Si|
| R10 | Repetir una letra fallada | **Cambia respecto a la v1.0:** ahora no suma fallo (#8) |Si|