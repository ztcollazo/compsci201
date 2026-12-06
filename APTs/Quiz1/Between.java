import java.util.ArrayList;

public class Between {
    public String[] sandwiched(String[] words, int low, int high) {
        ArrayList<String> between = new ArrayList<>();

        for (String word : words) {
            if (word.length() >= low && word.length() <= high) {
                between.add(word);
            }
        }

        return between.toArray(String[]::new);
    }
}