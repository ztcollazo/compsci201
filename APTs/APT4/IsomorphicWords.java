import java.util.*;

public class IsomorphicWords {
    public int countPairs(String[] words) {
        int count = 0;

        for (int i = 0; i < words.length; i++) {
            for (int j = i + 1; j < words.length; j++) {
                HashMap<Character, Character> chars = new HashMap<>();
                boolean success = true;

                for (int k = 0; k < words[i].length(); k++) {
                    if ((chars.containsKey(words[i].charAt(k)) || chars.containsValue(words[j].charAt(k))) && !chars.getOrDefault(words[i].charAt(k), (char) 0).equals(words[j].charAt(k))) {
                        success = false;
                        break;
                    } else {
                        chars.put(words[i].charAt(k), words[j].charAt(k));
                    }
                }

                if (success) {
                    count++;
                }
            }
        }

        return count;
    }
}