class Solution {
    public int maxSubArray(int[] nums) {
        if (nums.length <= 0) return -1;
        int max = nums[0];
        int[] maxFromLeft = new int[nums.length];
        maxFromLeft[0] = nums[0];
        for (int i = 1; i < nums.length; i++) {
            int cur = maxFromLeft[i - 1] + nums[i];
            if (cur > nums[i]) {
                maxFromLeft[i] = cur;
            } else {
                maxFromLeft[i] = nums[i];
            }
            max = Math.max(maxFromLeft[i], max);
        }
        return max;
    }
}
