import java.util.*;

public class LengthSort {
    public String[] rearrange(String[] values){
        ArrayList<String> vals = new ArrayList<>(Arrays.asList(values));
        Collections.sort(vals, Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()));

        return vals.toArray(String[]::new);
    }
}