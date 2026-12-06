import java.util.*;

public class LeafTrails {
    TreeMap<Integer, String> map = new TreeMap<>();

    public String[] trails(TreeNode tree) {
        helper(tree, "");

        return map.entrySet().stream().map((a) -> a.getValue()).toArray(String[]::new);
    }

    public void helper(TreeNode tree, String trail) {
        if (tree == null) return;
        if (tree.left == null && tree.right == null) map.put(tree.info, trail);
        else {
            helper(tree.left, trail + "0");
            helper(tree.right, trail + "1");
        } 
    }
}