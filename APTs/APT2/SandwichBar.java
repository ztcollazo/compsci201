import java.util.*;

public class SandwichBar {
    public int whichOrder(String[] available,
                            String[] orders){
        List<String> avail = Arrays.asList(available);

        for (int i = 0; i < orders.length; i++) {
            boolean shouldContinue = false;
            for (String ingredient : new HashSet<>(Arrays.asList(orders[i].split(" ")))) {
                if (!avail.contains(ingredient)) {
                    shouldContinue = true;
                    break;
                }
            }

            if (shouldContinue) {
                continue;
            }

            return i;
        }

        return -1;
    }
}