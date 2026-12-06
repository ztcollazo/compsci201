import java.util.*;

public class BestRecord {
    public String best(String[] games) {
        HashMap<String, Integer> records = new HashMap<>();
        for (String game : games) {
            String[] teams = game.split("-");
            records.put(teams[0], records.getOrDefault(teams[0], 0) + 1);
            records.put(teams[1], records.getOrDefault(teams[1], 0) - 1);
        }

        String team = "";
        int max = Integer.MIN_VALUE;

        for (String t : records.keySet()) {
            if (records.get(t) > max) {
                team = t;
                max = records.get(t);
            }
        }

        return String.format("%s:%d", team, max);
    }
}