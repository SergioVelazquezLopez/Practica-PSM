import java.util.ArrayList;
import java.util.List;

public class Partida {

    private String palabraSecreta;
    private List<Character> letrasUsadas = new ArrayList<>();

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
        return palabraSecreta.indexOf(letra) >= 0;
    }
}