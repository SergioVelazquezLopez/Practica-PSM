import java.util.Random;

public class Diccionario {

    private String[] palabras = {
        "programa", "teclado", "pantalla", "ordenador", "variable",
        "algoritmo", "servidor", "archivo", "memoria", "proceso"
    };

    private Random random = new Random();

    public String elegirPalabra() {
        int posicion = random.nextInt(palabras.length);
        return palabras[posicion];
    }
}