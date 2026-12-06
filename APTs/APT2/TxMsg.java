import java.util.*;

public class TxMsg {
    public String getMessage(String original) {
        List<Character> vowels = Arrays.asList(new Character[]{'a', 'e', 'i', 'o', 'u'});
        ArrayList<String> message = new ArrayList<>();

        String[] words = original.split(" ");

        for (String word : words) {
            StringBuilder letters = new StringBuilder();
            int vowelCount = 0;
            for (int i = 0; i < word.length(); i++) {
                if (vowels.contains(word.charAt(i))) {
                    vowelCount++;
                } else if (i == 0 || vowels.contains(word.charAt(i - 1))) {
                    letters.append(word.charAt(i));
                }
            }

            if (vowelCount == word.length()) {
                letters.append(word.toCharArray());
            }

            message.add(letters.toString());
        }

        return String.join(" ", message);
    }
}