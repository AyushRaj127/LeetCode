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
    private int dfs(TreeNode root, int good) {
        if (root == null) {
            return 0;
        }

        int count = 0;

        if (root.val >= good) {
            count++;
            good = root.val;
        }

        count += dfs(root.left, good);
        count += dfs(root.right, good);

        return count;
    }

    public int goodNodes(TreeNode root) {
        return dfs(root, root.val);
    }
}