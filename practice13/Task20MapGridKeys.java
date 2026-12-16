package semester1.practice13;

import java.util.HashMap;
import java.util.Objects;

class Point2D {
    private final int x;
    private final int y;

    // Поля x та y оголошені як final, щоб ключ був незмінним після додавання у HashMap:
    // якщо змінити поля ключа, зміниться hashCode(), і мапа перестане знаходити запис.
    public Point2D(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Point2D other)) return false;
        return x == other.x && y == other.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}

public class Task20MapGridKeys {
    public static void main(String[] args) {
        HashMap<Point2D, String> mapCells = new HashMap<>();
        mapCells.put(new Point2D(0, 0), "Ліс");
        mapCells.put(new Point2D(1, 2), "Річка");
        mapCells.put(new Point2D(2, 3), "Місто");
        mapCells.put(new Point2D(4, 1), "Ліс");

        System.out.println("Клітинка (2, 3): " + mapCells.get(new Point2D(2, 3)));
    }
}
