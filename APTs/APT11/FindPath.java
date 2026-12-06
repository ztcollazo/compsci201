import java.util.*;

public class FindPath {
    TreeSet<String> set = new TreeSet<>(Comparator.comparing(String::length).thenComparing(Comparator.naturalOrder()));

    public String path(TreeNode root, int target) {
        if (root == null) return "nopath";
        helper(root, target, "");

        if (set.size() == 0) return "nopath";
        return set.getFirst();
    }

    void helper(TreeNode node, int target, String path) {
        if (node == null) return;
        if (node.info == target) {
            set.add(path);
        } else {
            helper(node.left, target, path + "0");
            helper(node.right, target, path + "1");
        }
    }
}