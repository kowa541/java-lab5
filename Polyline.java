package UnitSeven;

import java.util.List;

public class Polyline {
    private List<Point> points;

    public Polyline(List<Point> points) {
        this.points = points;
    }

    @Override
    public String toString() {
        return "Линия" + points.toString().replace("[", "[").replace("]", "]");
    }
}