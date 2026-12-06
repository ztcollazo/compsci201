import java.util.Arrays;
import java.util.HashSet;

public class Measuring {
    public int[] calculate(String[] data) {
        HashSet<String> seen = new HashSet<>();
        return Arrays.asList(data).stream().mapToInt((s) -> {
           if (seen.contains(s)) {
            return 0;
           } 

           seen.add(s);
           return s.length();
        }).toArray();
    }
}