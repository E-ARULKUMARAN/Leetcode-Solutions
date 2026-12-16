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
    void inOrder(TreeNode root, List<Integer> res) {
        if (root == null) {
            return;
        }
        if (root.left == null && root.right == null) {
            res.add(root.val);
        }
        inOrder(root.left, res);
        inOrder(root.right, res);
    }

    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        List<Integer> order1 = new ArrayList<>();
        List<Integer> order2 = new ArrayList<>();
        inOrder(root1, order1);
        inOrder(root2, order2);
        int n = order1.size();
        int m = order2.size();
        if (n != m) {
            return false;
        }
        for (int i = 0; i < n; i++) {
            if (!order1.get(i).equals(order2.get(i))) {
                return false;
            }
        }
        return true;
    }
}