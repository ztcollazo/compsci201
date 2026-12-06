import java.util.*;

public class Common {
    public int count(String a, String b) {
        HashMap<Character, Integer> aLetters = new HashMap<>();
        HashMap<Character, Integer> bLetters = new HashMap<>();

        for (char let : a.toCharArray()) {
            aLetters.put(let, aLetters.getOrDefault(let, 0) + 1);
        }

        for (char let : b.toCharArray()) {
            bLetters.put(let, bLetters.getOrDefault(let, 0) + 1);
        }

        return aLetters.entrySet().stream().mapToInt((e) -> Math.min(e.getValue(), bLetters.getOrDefault(e.getKey(), 0))).sum();
    }
}