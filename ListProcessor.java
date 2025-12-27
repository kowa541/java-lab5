package UnitThree;

import java.util.List;
import java.util.Objects;

public class ListProcessor {
    public static <T> void removeElementsByValue(List<T> list, T value) {
        list.removeIf(item -> Objects.equals(item, value));
    }
}