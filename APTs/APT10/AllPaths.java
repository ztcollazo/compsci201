public class AllPaths {
    public String[] paths(TreeNode t) {
        if (t == null) return new String[0];
        if (t.left == null && t.right == null) return new String[]{Integer.toString(t.info)}; 

        String[] paths = merge(paths(t.left), paths(t.right));

        for (int i = 0; i < paths.length; i ++) {
            paths[i] = Integer.toString(t.info) + "->" + paths[i];
        }

        return paths;
    }

    public String[] merge(String[] left, String[] right) {
        int l = 0;
        int r = 0;
        String[] result = new String[left.length + right.length];

        while (l + r < left.length + right.length) {
            if (l < left.length && (r >= right.length || left[l].compareTo(right[r]) <= 0)) {
                result[l + r] = left[l];
                l++;
            } else {
                result[l + r] = right[r];
                r++;
            }
        }

        return result;
    }
}
