import java.util.Scanner;

public class Juego {

    public static boolean jugar(Partida partida, Scanner teclado) {
        Dibujo dibujo = new Dibujo();

        while (!partida.haGanado() && !partida.haPerdido()) {
            System.out.println();
            System.out.println(dibujo.dibujar(partida.getFallos()));
            System.out.println("Fallos: " + partida.getFallos() + "/" + Partida.MAX_FALLOS);
            System.out.println("Palabra: " + partida.getPalabraOculta());
            System.out.print("Introduce una letra: ");
            String entrada = teclado.nextLine().trim();

            if (entrada.isEmpty()) {
                System.out.println("No has escrito nada.");
                continue;
            }

            char letra = entrada.charAt(0);
            char minuscula = Character.toLowerCase(letra);
            if (minuscula < 'a' || minuscula > 'z') {
                System.out.println("Introduce solo una letra de la a a la z, sin tildes.");
                continue;
            }
            if (partida.yaUsada(letra)) {
                System.out.println("Ya habías dicho la letra '" + letra + "'. No cuenta como intento.");
                continue;
            }
            if (partida.probarLetra(letra)) {
                System.out.println("¡Bien! La letra está en la palabra.");
            } else {
                System.out.println("La letra no está.");
            }
        }

        System.out.println();
        System.out.println(dibujo.dibujar(partida.getFallos()));
        System.out.println("Palabra: " + partida.getPalabraOculta());
        return partida.haGanado();
    }
}