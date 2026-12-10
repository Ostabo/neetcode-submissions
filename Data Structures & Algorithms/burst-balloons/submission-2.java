class Solution {

    /*int[][] memo;
    public int maxCoins(int[] nums) {
        memo = new int[nums.length + 1][nums.length + 1];
        memo[0][0] = 0;
        for (int i = 1; i <= nums.length; i++) {
            memo[i][0] = memo[i - 1][0] + 
                nums.get(i - 1) * 
                i - 2 >= 0 ? nums.get(i - 2) : 1 * 
                i < nums.length ? nums.get(i) : 1;
            memo[0][i] = 0;
        }
        for (int i = 1; i <= nums.length; i++) {
            for (int j = 1; j <= nums.length; j++) {
                memo[i][j] = 0;
            }
        }
        return memo[nums.length][nums.length];
    }*/
    Map<String, Integer> memo;
    public int maxCoins(int[] nums) {
        memo = new HashMap();
        List<Integer> l = new LinkedList();
        for (int n : nums) l.add(n);
        List<Integer> fl = new LinkedList(l);
        dfs(l);
        return memo.getOrDefault(fl.toString(), fl.get(0));
    }

    private int dfs(List<Integer> nums) {
        String key = nums.toString();
        if (nums.size() <= 1) {
            return nums.get(0);
        }
        if (memo.containsKey(key)) return memo.get(key);
        int max = 0;
        for (int i = 0; i < nums.size(); i++) {
            int tmp = nums.get(i);
            int product = tmp * (i > 0 ? nums.get(i - 1) : 1) * (i < nums.size() - 1 ? nums.get(i + 1) : 1);
            nums.remove(i);
            max = Math.max(max, product + dfs(new LinkedList(nums)));
            nums.add(i, tmp);
        }
        memo.put(key, max);
        return max;
    }
}
