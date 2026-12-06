import java.util.HashSet;

public class Starter {
    public int begins(String[] words, String first) {
        HashSet<String> valid = new HashSet<>();
        for (String word : words) {
            if (word.startsWith(first)) {
                valid.add(word);
            }
        }

        return valid.size();
    }
}