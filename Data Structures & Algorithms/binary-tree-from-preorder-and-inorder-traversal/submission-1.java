class Solution {
    int[] preorder;
    Map<Integer, Integer> inOrderMap;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        this.preorder = preorder;
        this.inOrderMap = new HashMap();

        for (int i = 0; i < inorder.length; i++) {
            inOrderMap.put(inorder[i], i);
        }

        return dfs(0, 0, inorder.length - 1);
    }

    private TreeNode dfs(int p, int is, int ie) {
        if (is > ie) return null;

        int splitAt = inOrderMap.get(preorder[p]);
        int leftSize = splitAt - is;

        return new TreeNode(
            preorder[p], 
            dfs(p + 1, is, splitAt - 1), 
            dfs(p + leftSize + 1, splitAt + 1, ie)
        );
    }
}