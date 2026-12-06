import java.util.*;

public class BSTcount {
    HashMap<Integer, Long> memo = new HashMap<>();

    public long howMany(int[] values) {
        return helper(values.length);
    }

    public long helper(int len) {
        if (len <= 1) return 1;
        if (memo.containsKey(len)) return memo.get(len);

        long total = 0l;
        for (int l = 0; l <= len - 1; l++) {
            total += helper(l) * helper(len - 1 - l);
        }

        memo.put(len, total);
        return total;
    }
}