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
    private void dfs(TreeNode root, PriorityQueue<Integer> pq) {
        if (root == null) {
            return;
        }

        pq.add(root.val);

        dfs(root.left, pq);
        dfs(root.right, pq);
    }

    public int kthSmallest(TreeNode root, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int num = 0;

        dfs(root, pq);

        while (!pq.isEmpty()) {
            num = pq.poll();
            k--;

            if (k == 0) {
                break;
            }
        }

        return num;
    }
}