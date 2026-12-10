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
    public TreeNode invertTree(TreeNode root) {
        if(root == null) {
            return root;
        }
        inverse(root);
        return root;
    }

    private void inverse(TreeNode node) {

        if (node.left != null) {
            inverse(node.left);
        }
        if (node.right != null) {
            inverse(node.right);
        }

        TreeNode temp = node.left;
        node.left=  node.right;
        node.right = temp;
    }
}
