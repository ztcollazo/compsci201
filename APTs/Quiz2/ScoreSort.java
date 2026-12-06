import java.util.*;

public class ScoreSort {
    public String[] rank(String[] names, ListNode scores) {
        TreeMap<String, Integer> map = new TreeMap<>();

        int i = 0;
        while (scores != null) {
            map.put(names[i], map.getOrDefault(names[i], 0) + scores.info);
            scores = scores.next;
            i++;
        }

        ArrayList<Map.Entry<String, Integer>> entries = new ArrayList<>(map.entrySet());
        Collections.sort(entries, Comparator.comparing(Map.Entry<String, Integer>::getValue).reversed());

        String[] result = new String[entries.size()];
        for (int j = 0; j < entries.size(); j++) {
            result[j] = entries.get(j).getKey();
        }

        return result;
    }
}