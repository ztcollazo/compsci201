import java.util.*;

public class TreeDistinct {
    public int distinct(TreeNode tree) {
        if (tree == null) return 0;

        HashSet<Integer> set = new HashSet<>();
        Stack<TreeNode> stack = new Stack<>();

        stack.add(tree);

        while (!stack.isEmpty()) {
            tree = stack.pop();
            set.add(tree.info);
            if (tree.left != null) stack.add(tree.left);
            if (tree.right != null) stack.add(tree.right);
        }

        return set.size();
    }
}