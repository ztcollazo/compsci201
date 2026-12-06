import java.util.*;

public class UniqueTreeValues {
    TreeSet<Integer> set = new TreeSet<>();

    public int[] unique(TreeNode root) {
        if (root == null) return new int[0];
        set.add(root.info);
        unique(root.left);
        unique(root.right);

        return set.stream().mapToInt(a -> a).toArray();
    }

}
