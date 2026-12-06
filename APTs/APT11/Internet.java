import java.util.*;

public class Internet {
    Map<Integer, List<Integer>> graph;
    Map<Integer, Integer> disc;
    HashMap<Integer, Integer> low; 

    public int articulationPoints(String[] routers) {
        graph = new HashMap<>();

        for (int i = 0; i < routers.length; i++) {
            List<Integer> rs = Arrays.asList(routers[i].split(" ")).stream().map(a -> Integer.parseInt(a)).toList();
            graph.put(i, new ArrayList<>());
            graph.get(i).addAll(rs);
        }

        disc = new HashMap<>();
        low = new HashMap<>();
        int start = 0;
        
        return dfsRecursive(start, start);
    }

    public int dfsRecursive(int start, int parent) {
        disc.put(start, disc.size());

        int newLow = disc.get(start);
        int result = 0;

        boolean isArticulation = false;
        int children = 0;

        for (int child : graph.get(start)) {
            if (child == parent) continue;
            if (disc.containsKey(child)) {
                newLow = Math.min(newLow, disc.get(child));
            } else {
                children++;
                result += dfsRecursive(child, start);
                int childLow = low.get(child);
                if (childLow >= disc.get(start) && start != 0) {
                    isArticulation = true;
                } else {
                    newLow = Math.min(newLow, childLow);
                }
            }
        }

        low.put(start, newLow);
        if (start == 0 && children > 1) isArticulation = true;
        if (isArticulation) result++;
        
        return result;
    }
}