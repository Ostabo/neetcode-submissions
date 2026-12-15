class Solution {

    int[][] memo;

    public int numSquares(int n) {
        List<Integer> candidates = new LinkedList();
        for (int i = n; i >= 1; i--) {
            if (Math.sqrt(i) % 1.0 == 0) {
                if (n == i) return 1;
                candidates.add(i);
            }
        }
        memo = new int[candidates.size()][n + 1];
        return dfs(candidates, n, 0, 0);
    }

    private int dfs(List<Integer> candidates, int target, int i, int cur) {
        if (i >= candidates.size() || target < 0) return Integer.MAX_VALUE;
        if (target == 0) return cur;
        if (memo[i][target] != 0) return memo[i][target];
        int min = Integer.MAX_VALUE;
        for (int j = i; j < candidates.size(); j++) {
            min = Math.min(min, dfs(candidates, target - candidates.get(j), j, cur + 1));
        }
        memo[i][target] = min;
        return min;
    }
}