package UnitSeven;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Collectors;

public class StreamProcessor {

    public static Polyline processPoints(List<Point> points) {
        List<Point> result = points.stream()
                .distinct()
                .sorted(Comparator.comparingInt(Point::getX))
                .peek(p -> {
                    if (p.getY() < 0) p.setY(-p.getY());
                })
                .collect(Collectors.toList());
        return new Polyline(result);
    }

    public static Map<Integer, List<String>> groupPeopleByNumber(String filename) throws IOException {
        return Files.lines(Paths.get(filename))
                .map(String::trim)
                .filter(line -> line.contains(":"))
                .map(line -> {
                    String[] parts = line.split(":", 2);
                    String name = parts[0].trim();
                    String numStr = parts[1].trim();
                    if (numStr.isEmpty()) return null;
                    try {
                        int num = Integer.parseInt(numStr);
                        name = name.substring(0, 1).toUpperCase() +
                                name.substring(1).toLowerCase();
                        return new AbstractMap.SimpleEntry<>(num, name);
                    } catch (NumberFormatException e) {
                        return null;
                    }
                })
                .filter(Objects::nonNull)
                .collect(Collectors.groupingBy(
                        Map.Entry::getKey,
                        Collectors.mapping(Map.Entry::getValue, Collectors.toList())
                ));
    }
}