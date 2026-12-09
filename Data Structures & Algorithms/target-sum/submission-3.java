class Solution {


    public int findTargetSumWays(int[] nums, int target) {
        Map<Integer, Map<Integer, Integer>> memo = new HashMap();
        Map<Integer, Integer> base = new HashMap();
        base.put(0, 1);
        memo.put(0, base);
        for (int i = 1; i <= nums.length; i++) {
            Map<Integer, Integer> last = memo.get(i - 1);
            Map<Integer, Integer> next = new HashMap();
            for (Map.Entry<Integer, Integer> e : last.entrySet()) {
                next.put(e.getKey() + nums[i - 1], e.getValue() + next.getOrDefault(e.getKey() + nums[i - 1], 0));
                next.put(e.getKey() - nums[i - 1], e.getValue() + next.getOrDefault(e.getKey() - nums[i - 1], 0));
            }
            memo.put(i, next);
        }
        return memo.get(nums.length).getOrDefault(target, 0);
    }
}
