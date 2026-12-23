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
    private void checkTree1(TreeNode root1, List<Integer> list1) {
        if (root1 == null) {
            return;
        }

        if (root1.left == null && root1.right == null) {
            list1.add(root1.val);
        }

        checkTree1(root1.left, list1);
        checkTree1(root1.right, list1);
    }

    private void checkTree2(TreeNode root2, List<Integer> list2) {
        if (root2 == null) {
            return;
        }

        if (root2.left == null && root2.right == null) {
            list2.add(root2.val);
        }

        checkTree1(root2.left, list2);
        checkTree1(root2.right, list2);
    }

    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        List<Integer> list1 = new ArrayList<>();
        List<Integer> list2 = new ArrayList<>();

        checkTree1(root1, list1);
        checkTree2(root2, list2);

        return list1.equals(list2);
    }
}