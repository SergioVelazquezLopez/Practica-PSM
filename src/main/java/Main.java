import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("=== EL AHORCADO ===");
        System.out.println("1. Un jugador");
        System.out.println("2. Dos jugadores (competición)");

        String opcion = "";
        while (!opcion.equals("1") && !opcion.equals("2")) {
            System.out.print("Elige una opción: ");
            opcion = teclado.nextLine().trim();
        }

        if (opcion.equals("1")) {
            Diccionario diccionario = new Diccionario();
            Partida partida = new Partida(diccionario.elegirPalabra());
            if (Juego.jugar(partida, teclado)) {
                System.out.println("¡Enhorabuena, has ganado!");
            } else {
                System.out.println("Has perdido. La palabra era: " + partida.getPalabraSecreta());
            }
        } else {
            System.out.print("Nombre del jugador 1: ");
            String jugador1 = teclado.nextLine().trim();
            System.out.print("Nombre del jugador 2: ");
            String jugador2 = teclado.nextLine().trim();
            Competicion competicion = new Competicion(jugador1, jugador2, teclado);
            competicion.jugar();
        }

        teclado.close();
    }
}
