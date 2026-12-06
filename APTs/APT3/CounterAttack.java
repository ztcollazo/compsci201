import java.util.*;

public class CounterAttack {
    public int[] analyze(String str, String[] words) {
        int[] counts = new int[words.length];
        List<String> wds = Arrays.asList(str.split(" "));

        for (int i = 0; i < words.length; i++) {
            counts[i] = Collections.frequency(wds, words[i]);
        }

        return counts;
    }
}