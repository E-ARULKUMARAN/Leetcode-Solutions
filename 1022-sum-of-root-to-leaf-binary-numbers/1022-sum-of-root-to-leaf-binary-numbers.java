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
    void inOrder(TreeNode root, List<List<Integer>> res, List<Integer> list) {
        if (root == null) {
            return;
        }
        if (root.left == null && root.right == null) {
            list.add(root.val);
            res.add(new ArrayList<>(list));
            list.remove(list.size() - 1);
        }
        list.add(root.val);
        inOrder(root.left, res, list);
        inOrder(root.right, res, list);
        list.remove(list.size() - 1);
    }

    public int sumRootToLeaf(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        inOrder(root, res, new ArrayList<>());
        int result = 0;
        int n = res.size();
        for (int i = 0; i < n; i++) {
            int value = 0;
            for (int j = res.get(i).size() - 1, k = 0; j >= 0; j--, k++) {
                if (res.get(i).get(j) == 1)
                    value += Math.pow(2, k);
            }
            result += value;
        }
        return result;
    }

}