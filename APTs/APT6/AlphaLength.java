import java.util.*;

public class AlphaLength {
    public ListNode create (String[] words) {
        String[] newWords = words;
        Arrays.sort(newWords);
        HashSet<String> seen = new HashSet<>();

        ListNode first = null;

        for (int i = words.length - 1; i >= 0; i--) {
            if (!seen.contains(newWords[i])) {
                first = new ListNode(newWords[i].length(), first);
                seen.add(newWords[i]);
            }
        }

        return first;
    }
}