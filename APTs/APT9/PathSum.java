public class PathSum {
    public int hasPath(int target, TreeNode tree){
        if (tree == null) return 0;
        if (target == tree.info && tree.left == null & tree.right == null) return 1;
        return hasPath(target - tree.info, tree.left) == 1 || hasPath(target - tree.info, tree.right) == 1 ? 1 : 0;
    }
}