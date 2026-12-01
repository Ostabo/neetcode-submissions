class Solution {
    public int missingNumber(int[] nums) {
        int expexted = nums.length;
        int real = 0;
        for (int i = 0; i < nums.length; i++) {
            expexted += i;
            real += nums[i];
        }
        return expexted - real;
    }
}
