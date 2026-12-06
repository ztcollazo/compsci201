import java.util.*;

public class EndOfWords {
    public String[] filter(String[] words){
        HashSet<Character> seen = new HashSet<>();
        ArrayList<String> things = new ArrayList<>();

        for (String w : words) {
            if (!seen.contains(w.charAt(0)) && w.charAt(0) == w.charAt(w.length() - 1)) {
                seen.add(w.charAt(0));
                things.add(w);
            }
        }

        return things.toArray(String[]::new);
    }
}