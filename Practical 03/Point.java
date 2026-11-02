import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Point {
    private final int x;
    private final int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Point point)) {
            return false;
        }
        return x == point.x && y == point.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    public static void main(String[] args) {
        Point[] points = {new Point(1, 2), new Point(3, 4), new Point(1, 2), new Point(5, 6), new Point(3, 4)};
        List<Point> distinct = new ArrayList<>();
        for (Point point : points) {
            if (!distinct.contains(point)) {
                distinct.add(point);
            }
        }
        System.out.println("Distinct: " + distinct.size());
    }
}