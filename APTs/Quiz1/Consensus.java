import java.util.*;

public class Consensus {
    public String consensus(String[] words){
        char[] letter = new char[words[0].length()];
        Arrays.fill(letter, 'z');

        for (int i = 0; i < words[0].length(); i++) {
            HashMap<Character, Integer> letters = new HashMap<>();
            for (String word : words) {
                letters.put(word.charAt(i), letters.getOrDefault(word.charAt(i), 0) + 1);
            }

            int count = 0;

            for (char let : letters.keySet()) {
                if (letters.get(let) > count || (letters.get(let) == count && let < letter[i])) {
                    letter[i] = let;
                    count = letters.get(let);
                }
            }
        }

        return new String(letter);
    }
}
