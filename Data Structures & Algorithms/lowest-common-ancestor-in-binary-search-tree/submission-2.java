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

    TreeNode res;

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        dfs(root, p, q);
        return res;
    }

    private boolean dfs(TreeNode n, TreeNode p, TreeNode q) {
        if (n == null) return false;
        boolean amOne = false;
        if (n == p || n == q) amOne = true;
        boolean l = dfs(n.left, p, q);
        boolean r = dfs(n.right, p, q);
        if (res == null && (amOne && (l || r)) || (l && r))
            res = n;
        return amOne || l || r;
    }
}
