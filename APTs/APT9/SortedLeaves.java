public class SortedLeaves {
    public String[] values(TreeNode tree) {
        if (tree == null) return new String[0];
        if (tree.left == null && tree.right == null) return new String[]{Character.toString((char) tree.info)};
        else if (tree.left == null) return values(tree.right);
        else if (tree.right == null) return values(tree.left);
        return merge(values(tree.left), values(tree.right));
    }

    public String[] merge(String[] left, String[] right) {
        String[] res = new String[left.length + right.length];
        int l = 0;
        int r = 0;
        int i = 0;

        while (i < res.length) {
            if ((r < right.length && l < left.length && right[r].compareTo(left[l]) < 0) || l >= left.length) {
                res[i] = right[r];
                r++;
            } else {
                res[i] = left[l];
                l++;
            }
            i++;
        }

        return res;
    }
}