import java.util.*;

public class WordLadder {
    public String ladderExists(String[] words, String from, String to) {
        Queue<String> queue = new LinkedList<>();
        HashSet<String> visited = new HashSet<>();
        queue.add(from);
        int iters = 0;

        while (!queue.isEmpty()) {
            String word = queue.remove();
            if (iters > 0 && oneDifferent(word, to)) return "ladder";
            for (String comp : words) {
                if (!visited.contains(comp) && oneDifferent(comp, word)) {
                    queue.add(comp);
                    visited.add(comp);
                }
            }
            iters++;
        }

        return "none";
    }

    boolean oneDifferent(String s1, String s2) {
        int count = 0;
        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i)) count++;
            if (count > 1) return false;
        }

        return count == 1;
    }
}