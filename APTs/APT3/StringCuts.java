import java.util.ArrayList;
import java.util.HashSet;

public class StringCuts {
    public String[] filter(String[] list, int minLength) {
        ArrayList<String> ls = new ArrayList<>();
        HashSet<String> seen = new HashSet<>();

        for (String item : list) {
            if (!seen.contains(item) && item.length() >= minLength) {
                ls.add(item);
                seen.add(item);
            }
        }

        return ls.toArray(String[]::new);
    }
}