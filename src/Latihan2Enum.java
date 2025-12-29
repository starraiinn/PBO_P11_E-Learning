enum Level {
    BEGINNER(0),
    INTERMEDIATE(100),
    EXPERT(500);

    private int poinMinimum;

    Level(int poinMinimum) {
        this.poinMinimum = poinMinimum;
    }

    public int getPoinMinimum() {
        return poinMinimum;
    }
}

public class Latihan2Enum {
    public static void main(String[] args) {
        for (Level level : Level.values()) {
            System.out.println(level + " - Poin minimum: " + level.getPoinMinimum());
        }
    }
}
