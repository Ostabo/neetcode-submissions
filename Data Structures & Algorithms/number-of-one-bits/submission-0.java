class Solution {
    public int hammingWeight(int n) {
        int r = 0;
        while (n > 0) {
            if (n % 2 > 0) r++;
            n = n >> 1;
        }
        return r;
    }
}
