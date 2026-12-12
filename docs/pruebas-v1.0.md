# Pruebas v1.0

| # | Caso de prueba | Resultado esperado | Resultado |
|---|---|---|---|
| 1 | Iniciar el juego | Muñeco vacío, 0/6 y la palabra con guiones |Si|
| 2 | Acertar una letra | Aparece en su posición y no suma fallo |Si|
| 3 | Acertar una letra que se repite en la palabra | Aparece en todas sus posiciones |Si|
| 4 | Fallar una letra | Suma 1 fallo y el dibujo avanza |Si|
| 5 | Escribir una letra en mayúscula | Funciona igual que en minúscula |Si|
| 6 | Pulsar Enter sin escribir | Avisa y no cuenta como fallo |Si|
| 7 | Escribir varias letras ("abc") | Solo se tiene en cuenta la primera |Si|
| 8 | Completar la palabra | Mensaje de victoria y fin del juego |Si|
| 9 | Llegar a 6 fallos | Muñeco completo y mensaje de derrota con la palabra |Si|
| 10 | Repetir una letra fallada | Cuenta como otro fallo (se corregirá en la v1.1) |Si|