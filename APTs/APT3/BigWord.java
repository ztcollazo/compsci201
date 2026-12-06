import java.util.Comparator;
import java.util.HashMap;
import java.util.Map.Entry;

public class BigWord {
    public String most(String[] sentences) {
        HashMap<String, Integer> map = new HashMap<>();

        for (String sentence : sentences) {
            for (String word : sentence.split(" ")) {
                map.put(word.toLowerCase(), map.getOrDefault(word.toLowerCase(), 0) + 1);
            }
        }

        return map.entrySet().stream().max(Comparator.comparingInt(Entry::getValue)).get().getKey();
    }
}