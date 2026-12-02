class Solution {
    public int lengthOfLIS(int[] nums) {
        if (nums.length <= 0) return 0;
        int[] lis = new int[nums.length];
        int res = 1;
        lis[0] = 1;
        for (int i = 1; i < lis.length; i++) {
            int maxLis = 0;
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i] && maxLis < lis[j]) {
                    maxLis = lis[j];
                }
            }
            lis[i] = maxLis + 1;
            if (lis[i] > res) res = lis[i];
        }
        return res;
    }
}
