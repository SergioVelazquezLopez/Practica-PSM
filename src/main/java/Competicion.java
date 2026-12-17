import java.util.Scanner;

public class Competicion {

    public static final int NUM_PARTIDAS = 5;

    private String[] jugadores = new String[2];
    private Scanner teclado;

    public Competicion(String jugador1, String jugador2, Scanner teclado) {
        jugadores[0] = jugador1;
        jugadores[1] = jugador2;
        this.teclado = teclado;
    }

    public void jugar() {
        for (int i = 0; i < NUM_PARTIDAS; i++) {
            int proponente = i % 2;
            int adivinador = 1 - proponente;

            System.out.println();
            System.out.println("=== PARTIDA " + (i + 1) + " ===");
            String palabra = pedirPalabra(jugadores[proponente]);
            ocultarPantalla();
            System.out.println(jugadores[adivinador] + ", te toca adivinar.");

            boolean acierto = Juego.jugar(new Partida(palabra), teclado);
            if (acierto) {
                System.out.println("Gana la partida " + jugadores[adivinador] + ".");
            } else {
                System.out.println("No la ha adivinado. La palabra era: " + palabra);
                System.out.println("Gana la partida " + jugadores[proponente] + ".");
            }
        }
    }

    private String pedirPalabra(String jugador) {
        while (true) {
            System.out.print(jugador + ", escribe la palabra secreta (sin tildes): ");
            String palabra = teclado.nextLine().trim().toLowerCase();
            if (palabra.matches("[a-z]+")) {
                return palabra;
            }
            System.out.println("Solo se permiten letras de la a a la z, sin espacios.");
        }
    }

    private void ocultarPantalla() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }
}