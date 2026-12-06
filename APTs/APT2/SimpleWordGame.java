import java.util.*;

public class SimpleWordGame {
    public int points(String[] player, 
                    String[] dictionary) {
        int points = 0;

        HashSet<String> words = new HashSet<>(Arrays.asList(player));
        List<String> dict = Arrays.asList(dictionary);

        for (String word : words) {
            if (dict.contains(word)) {
                points += word.length() * word.length();
            }
        }

        return points;
    }
}