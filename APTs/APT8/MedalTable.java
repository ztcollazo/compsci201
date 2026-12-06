import java.util.*;

public class MedalTable {
    public String[] generate(String[] results) {
        TreeMap<String, int[]> map = new TreeMap<>();

        for (String res : results) {
            String[] countries = res.split(" ");
            for (int i = 0; i < 3; i++) {
                map.putIfAbsent(countries[i], new int[3]);
                map.get(countries[i])[i]++;
            }
        }

        return map.sequencedEntrySet().stream().sorted(Comparator.<Map.Entry<String, int[]>>comparingInt((a) -> a.getValue()[0]).thenComparingInt((a) -> a.getValue()[1]).thenComparingInt((a) -> a.getValue()[2]).reversed()).map((a) -> String.format("%s %d %d %d", a.getKey(), a.getValue()[0], a.getValue()[1], a.getValue()[2])).toArray(String[]::new);
    }
}