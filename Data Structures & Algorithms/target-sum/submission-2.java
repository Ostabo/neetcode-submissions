class Solution {

    Map<String, Integer> memo;

    public int findTargetSumWays(int[] nums, int target) {
        memo = new HashMap();
        return dfs(nums, target, 0);
    }

    private int dfs(int[] nums, int target, int i) {
        String key = i + "," + target;
        if (memo.containsKey(key)) return memo.get(key);
        if (i == nums.length && target == 0) {
            return 1;
        }
        if (i >= nums.length) return 0;

        int cur = nums[i];
        int res = dfs(nums, target + cur, i + 1) + dfs(nums, target - cur, i + 1);

        memo.put(key, res);
        return res;
    }
}
