package UnitSix;

import java.util.*;

public class QueueChecker {
    public static <T> boolean isSegmentEqual(Queue<T> queue, int i, int j) {
        if (i < 0 || j < i || queue == null) return false;

        List<T> list = new ArrayList<>(queue);
        if (j >= list.size()) return false;

        T first = list.get(i);
        for (int k = i + 1; k <= j; k++) {
            if (!Objects.equals(first, list.get(k))) {
                return false;
            }
        }
        return true;
    }
}