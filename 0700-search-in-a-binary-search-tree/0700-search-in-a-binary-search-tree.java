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
    static TreeNode search(TreeNode root, int val){

        // Base case: node does not exist
        if (root == null) {
            return null;
        }

        // Target found
        if (root.val == val) {
            return root;
        }

        // Search left subtree
        TreeNode res = search(root.left, val);

        // If found in left subtree, return it
        if (res != null) {
            return res;
        }

        // Otherwise search right subtree
        return search(root.right, val);
        
    }
    public TreeNode searchBST(TreeNode root, int val) {
        return search(root, val);
    }
}