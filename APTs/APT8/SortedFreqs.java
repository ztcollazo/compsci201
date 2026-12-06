import java.util.*;

public class SortedFreqs {
    public int[] freqs(String[] data) {
        TreeMap<String, Integer> map = new TreeMap<>();

        for (String val : data) {
            map.put(val, map.getOrDefault(val, 0) + 1);
        }

        return map.entrySet().stream().sorted(Comparator.comparing(Map.Entry::getKey)).mapToInt(Map.Entry::getValue).toArray();
    }
}