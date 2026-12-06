import java.util.*;

public class Encryption {
    public String encrypt(String message){
        HashMap<Character, Character> subs = new HashMap<>();

        char letter = 'a';
        StringBuilder mb = new StringBuilder();
        for (Character c : message.toCharArray()) {
            if (!subs.containsKey(c)) {
                subs.put(c, (char) (letter + subs.size()));
            }
            mb.append(subs.get(c));
        }

        return mb.toString();
    }
}