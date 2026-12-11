import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Diccionario diccionario = new Diccionario();
        Partida partida = new Partida(diccionario.elegirPalabra());
        Dibujo dibujo = new Dibujo();

        System.out.println("=== EL AHORCADO ===");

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
            if (partida.probarLetra(letra)) {
                System.out.println("¡Bien! La letra está en la palabra.");
            } else {
                System.out.println("La letra no está.");
            }
        }

        System.out.println();
        System.out.println(dibujo.dibujar(partida.getFallos()));
        System.out.println("Palabra: " + partida.getPalabraOculta());

        if (partida.haGanado()) {
            System.out.println("¡Enhorabuena, has ganado!");
        } else {
            System.out.println("Has perdido. La palabra era: " + partida.getPalabraSecreta());
        }

        teclado.close();
    }
}

