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

    List<Integer> res;

    public List<Integer> preorderTraversal(TreeNode root) {
        res = new LinkedList();
        dfs(root);
        return res;
    }

    private void dfs(TreeNode n) {
        if (n == null) return;
        res.add(n.val);
        dfs(n.left);
        dfs(n.right);
    }
}