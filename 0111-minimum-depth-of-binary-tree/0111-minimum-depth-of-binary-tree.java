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
    public int minDepth(TreeNode root) {
        if(root == null){
            return 0;
        }
        int leftroot = minDepth(root.left);
        int rightroot = minDepth(root.right);

        if(root.left == null){
            return 1 + rightroot;
        }
        if(root.right == null){
            return 1 + leftroot;
        }

        return 1 + Math.min(leftroot, rightroot);
    }
}