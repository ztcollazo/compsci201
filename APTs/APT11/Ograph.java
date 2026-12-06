import java.util.*;

public class Ograph {
    HashMap<Integer, List<Integer>> graph;

    public int[] components(String[] data) {
        graph = new HashMap<>();

        for (int i = 0; i < data.length; i++) {
            List<Integer> rs = Arrays.asList(data[i].split(" ")).stream().map(a -> Integer.parseInt(a)).toList();
            graph.put(i, new ArrayList<>());
            graph.get(i).addAll(rs);
        }

        HashSet<Integer> visited = new HashSet<>();
        ArrayList<Integer> sizes = new ArrayList<>();

        for (int i = 0; i < graph.size(); i++) {
            if (visited.contains(i)) continue;

            Stack<Integer> stack = new Stack<>();
            int total = 0;
            stack.add(i);

            while (!stack.isEmpty()) {
                int num = stack.pop();
                if (visited.contains(num)) continue;

                visited.add(num);
                total++;
                stack.addAll(graph.get(num));
            }

            sizes.add(total);
        }
        
        return sizes.stream().mapToInt(a -> a).sorted().toArray();
    }
}