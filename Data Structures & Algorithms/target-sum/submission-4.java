class Solution {


    public int findTargetSumWays(int[] nums, int target) {
        Map<Integer, Integer> memo = new HashMap();
        memo.put(0, 1);
        for (int n : nums) {
            Map<Integer, Integer> next = new HashMap();
            for (Map.Entry<Integer, Integer> e : memo.entrySet()) {
                next.merge(e.getKey() + n, e.getValue(), Integer::sum);
                next.merge(e.getKey() - n, e.getValue(), Integer::sum);
            }
            memo = next;
        }
        return memo.getOrDefault(target, 0);
    }
}
