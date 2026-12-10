class Solution {
    boolean solve(TreeNode root, long max, long min) {
        if (root == null) return true;

        if (root.val <= min || root.val >= max) return false;

        return solve(root.left, root.val, min)
            && solve(root.right, max, root.val);
    }

    public boolean isValidBST(TreeNode root) {
        return solve(root, Long.MAX_VALUE, Long.MIN_VALUE);
    }
}