import java.util.*;

public class SortByFreqs {
    public String[] sort(String[] data) {
        TreeMap<String, Integer> map = new TreeMap<>();

        for (String val : data) {
            map.put(val, map.getOrDefault(val, 0) + 1);
        }

        return map.sequencedEntrySet()
            .stream()
            .sorted(Comparator.<Map.Entry<String, Integer>,Integer>comparing(Map.Entry::getValue).reversed())
            .map(Map.Entry::getKey)
            .toArray(String[]::new);
    }
}