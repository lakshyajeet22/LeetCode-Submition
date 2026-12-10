/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    int count = 0, res=-1;
    public void tre(TreeNode root,int k ){
        if(root==null || res!=-1) return;
        tre(root.left, k);
        count++;
        if(count==k){ 
            res=root.val;
            return;
        }
        tre(root.right, k);
    }
    public int kthSmallest(TreeNode root, int k) {
        tre(root, k);
        return res;
    }
}