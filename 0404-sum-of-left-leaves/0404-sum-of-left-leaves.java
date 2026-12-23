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
    int sum = 0;

    private TreeNode dfs(TreeNode root) {
        if (root == null) {
            return null;
        }

        TreeNode left = null;
        TreeNode right = null;

        if (root.left != null) {
            left = dfs(root.left);
        }

        if (root.right != null) {
            right = dfs(root.right);
        }

        if (root.left != null && root.left.left == null && root.left.right == null) {
            sum += left.val;
        }

        return root;
    }

    public int sumOfLeftLeaves(TreeNode root) {
        dfs(root);
        return sum;
    }
}