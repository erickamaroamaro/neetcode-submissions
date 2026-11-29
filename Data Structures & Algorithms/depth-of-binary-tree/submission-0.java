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
    public int maxDepth(TreeNode root) {
        return dfs(root, 0, 0);
    }

    public int dfs (TreeNode root, int depthL, int depthR){
        if(root == null) return 0;

        int leftDepth = dfs(root.left, depthL+1, 0);
        int rightDepth = dfs(root.right, depthR+1, 0);

        return 1 + Math.max(leftDepth, rightDepth);
    } 
}
