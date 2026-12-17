import java.util.Scanner;

public class Competicion {

    public static final int VICTORIAS_PARA_GANAR = 3;

    private String[] jugadores = new String[2];
    private int[] victorias = new int[2];
    private Scanner teclado;

    public Competicion(String jugador1, String jugador2, Scanner teclado) {
        jugadores[0] = jugador1;
        jugadores[1] = jugador2;
        this.teclado = teclado;
    }

    public void jugar() {
        int numPartida = 0;

        while (victorias[0] < VICTORIAS_PARA_GANAR && victorias[1] < VICTORIAS_PARA_GANAR) {
            int proponente = numPartida % 2;
            int adivinador = 1 - proponente;
            numPartida++;

            System.out.println();
            System.out.println("=== PARTIDA " + numPartida + " ===");
            String palabra = pedirPalabra(jugadores[proponente]);
            ocultarPantalla();
            System.out.println(jugadores[adivinador] + ", te toca adivinar.");

            boolean acierto = Juego.jugar(new Partida(palabra), teclado);
            int ganador;
            if (acierto) {
                ganador = adivinador;
            } else {
                System.out.println("No la ha adivinado. La palabra era: " + palabra);
                ganador = proponente;
            }
            victorias[ganador]++;
            System.out.println("Gana la partida " + jugadores[ganador] + ".");
            mostrarMarcador();
        }

        int campeon = victorias[0] == VICTORIAS_PARA_GANAR ? 0 : 1;
        System.out.println();
        System.out.println("*** " + jugadores[campeon] + " gana la competición ***");
    }

    private void mostrarMarcador() {
        System.out.println("Marcador: " + jugadores[0] + " " + victorias[0]
                + " - " + victorias[1] + " " + jugadores[1]);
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