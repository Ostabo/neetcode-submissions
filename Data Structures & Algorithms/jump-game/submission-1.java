class Solution {
    public boolean canJump(int[] nums) {
        int needs = -1;
        for (int i = nums.length - 1; i >= 0; i--) {
            needs++;
            if (nums[i] >= needs) needs = 0;
        }
        return needs == 0;
    }
}
