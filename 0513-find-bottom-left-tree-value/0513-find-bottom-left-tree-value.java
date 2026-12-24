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
    int ans = 0;
    boolean found = false;

    private int depthOfTree(TreeNode root) {
        if (root == null) {
            return 0;
        }

        return 1 + Math.max(depthOfTree(root.left), depthOfTree(root.right)); 
    }

    private void leaf(TreeNode root, int curr, int depth) {
        if (root == null) {
            return;
        }

        if (root.left == null && root.right == null) {
            if (curr == depth && !found) {
                ans = root.val;
                found = true;
                return;
            }
        }
        
        leaf(root.left, curr + 1, depth);
        leaf(root.right, curr + 1, depth);
    }

    public int findBottomLeftValue(TreeNode root) {
        int depth = depthOfTree(root);
        leaf(root, 1, depth);

        return ans;
    }
}