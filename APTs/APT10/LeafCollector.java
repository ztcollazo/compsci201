import java.util.*;

public class LeafCollector {
    TreeMap<Integer, ArrayList<String>> map = new TreeMap<>();
    public String[] getLeaves(TreeNode tree) {
        helper(tree);

        return map.entrySet().stream().map(a -> String.join(" ", a.getValue())).toArray(String[]::new);
    }

    public int helper(TreeNode tree) {
        if (tree == null) return 0;
        int leftDepth = helper(tree.left);
        int rightDepth = helper(tree.right);

        int level = Math.max(leftDepth, rightDepth);

        map.putIfAbsent(level, new ArrayList<>());
        map.get(level).add(new Integer(tree.info).toString());

        return level + 1;
    }
}