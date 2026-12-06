import java.util.*;

public class AuntUncle {

    public String[] list(String[] parents, String target) {
        HashMap<String, List<List<String>>> graph = new HashMap<>();

        for (String parent : parents) {
            String[] triplet = parent.split(" ");
            graph.putIfAbsent(triplet[0], List.of(new ArrayList<>(), new ArrayList<>()));
            graph.putIfAbsent(triplet[1], List.of(new ArrayList<>(), new ArrayList<>()));
            graph.putIfAbsent(triplet[2], List.of(new ArrayList<>(), new ArrayList<>()));
            graph.get(triplet[0]).get(1).add(triplet[2]);
            graph.get(triplet[1]).get(1).add(triplet[2]);
            graph.get(triplet[2]).get(0).addAll(List.of(triplet[0], triplet[1]));
        }

        if (!graph.containsKey(target) || graph.get(target).get(0).size() < 2) return new String[0];
        List<String> p = graph.get(target).get(0);

        List<String> grandparents = new ArrayList<>();
        if (graph.get(p.get(0)).get(0).size() == 2) grandparents.addAll(graph.get(p.get(0)).get(0));
        if (graph.get(p.get(1)).get(0).size() == 2) grandparents.addAll(graph.get(p.get(1)).get(0));
        if (grandparents.size() < 2) return new String[0];

        TreeSet<String> auntsUncles = new TreeSet<>();

        for (String g : grandparents) {
            for (String child : graph.get(g).get(1)) {
                if (!p.contains(child) && !target.equals(child)) {
                    auntsUncles.add(child);
                }
            }
        }

        return auntsUncles.toArray(String[]::new);
    }
}
