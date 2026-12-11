public class Dibujo {

    private static final String[] ESTADOS = {
        """
          +---+
          |   |
              |
              |
              |
              |
        =========""",
        """
          +---+
          |   |
          O   |
              |
              |
              |
        =========""",
        """
          +---+
          |   |
          O   |
          |   |
              |
              |
        =========""",
        """
          +---+
          |   |
          O   |
         /|   |
              |
              |
        =========""",
        """
          +---+
          |   |
          O   |
         /|\\  |
              |
              |
        =========""",
        """
          +---+
          |   |
          O   |
         /|\\  |
         /    |
              |
        =========""",
        """
          +---+
          |   |
          O   |
         /|\\  |
         / \\  |
              |
        ========="""
    };

    public String dibujar(int fallos) {
        return ESTADOS[fallos];
    }
}