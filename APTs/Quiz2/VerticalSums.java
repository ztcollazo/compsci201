import java.util.*;

public class VerticalSums {
    TreeMap<Integer, Integer> map = new TreeMap<>();

    public int[] sums(TreeNode tree) {
        sum(tree, 0);
        return map.values().stream().mapToInt((a) -> a).toArray();
    }

    private void sum(TreeNode tree, int col) {
        if (tree == null) return;

        map.put(col, map.getOrDefault(col, 0) + tree.info);
        sum(tree.left, col - 1);
        sum(tree.right, col + 1);
    }
}