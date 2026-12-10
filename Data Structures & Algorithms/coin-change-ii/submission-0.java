class Solution {
    int[][] memo;
    public int change(int amount, int[] coins) {
        memo = new int[coins.length][amount + 1];
        for (int i = 0; i < coins.length; i++) {
            for (int j = 0; j <= amount; j++) {
                memo[i][j] = -1;
            }
        }
        return dfs(amount, coins, 0, 0);
    }

    private int dfs(int target, int[] coins, int cur, int i) {
        if (cur > target) return 0;
        if (cur == target) return 1;
        if (memo[i][cur] != -1) return memo[i][cur];

        int sum = 0;
        for (int j = i; j < coins.length; j++) {
            sum += dfs(target, coins, cur + coins[j], j);
        }
        memo[i][cur] = sum;
        return sum;
    }
}
