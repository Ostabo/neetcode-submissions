class Solution {
    public int missingNumber(int[] nums) {
        boolean[] seen = new boolean[nums.length + 1];
        Arrays.fill(seen, false);
        for (int i = 0; i < nums.length; i++) {
            seen[nums[i]] = true;
        }
        for (int i = 0; i < seen.length; i++) {
            if (!seen[i]) return i;
        }
        return -1;
    }
}
