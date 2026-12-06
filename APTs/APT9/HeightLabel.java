public class HeightLabel {
    public TreeNode rewire(TreeNode t) {
        if (t == null) return null;

        TreeNode left = rewire(t.left);
        TreeNode right = rewire(t.right);

        int value = 1;
        if (left != null && right != null) value += Math.max(left.info, right.info);
        else if (left != null) value += left.info;
        else if (right != null) value += right.info;

        return new TreeNode(value, left, right);
    }
}