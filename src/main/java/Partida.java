import java.util.ArrayList;
import java.util.List;

public class Partida {

    private String palabraSecreta;
    private List<Character> letrasUsadas = new ArrayList<>();
    public static final int MAX_FALLOS = 6;
    private int fallos = 0;

    public Partida(String palabraSecreta) {
        this.palabraSecreta = palabraSecreta;
    }

    public String getPalabraOculta() {
        StringBuilder resultado = new StringBuilder();
        for (int i = 0; i < palabraSecreta.length(); i++) {
            char letra = palabraSecreta.charAt(i);
            if (letrasUsadas.contains(letra)) {
                resultado.append(letra);
            } else {
                resultado.append('_');
            }
            resultado.append(' ');
        }
        return resultado.toString().trim();
    }

    public boolean probarLetra(char letra) {
        letra = Character.toLowerCase(letra);
        letrasUsadas.add(letra);
        boolean acierto = palabraSecreta.indexOf(letra) >= 0;
        if (!acierto) {
            fallos++;
        }
        return acierto;
    }

    public int getFallos() {
        return fallos;
    }

    public boolean haGanado() {
        return !getPalabraOculta().contains("_");
    }

    public boolean haPerdido() {
        return fallos >= MAX_FALLOS;
    }

    public String getPalabraSecreta() {
        return palabraSecreta;
    }

    public boolean yaUsada(char letra) {
        return letrasUsadas.contains(Character.toLowerCase(letra));
    }

}