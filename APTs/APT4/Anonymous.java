import java.util.*;

public class Anonymous {
    public int howMany(String[] headlines, String[] messages) {
        HashMap<Character, Integer> letters = new HashMap<>();
        int count = 0;

        for (String headline : headlines) {
            for (char letter : headline.toLowerCase().toCharArray()) {
                if (letter != ' ') {
                    letters.put(letter, letters.getOrDefault(letter, 0) + 1);
                }
            }
        }

        for (String message : messages) {
            HashMap<Character, Integer> msgLetters = new HashMap<>();
            boolean complete = true;

            for (char letter : message.toLowerCase().toCharArray()) {
                if (letter != ' ') {
                    msgLetters.put(letter,  msgLetters.getOrDefault(letter, 0) + 1);
                }
            }

            for (Character l : msgLetters.keySet()) {
                if (letters.getOrDefault(l, 0) < msgLetters.get(l)) {
                    complete = false;
                    break;
                }
            }

            if (complete) {
                count += 1;
            }
        }

        return count;
    }
}