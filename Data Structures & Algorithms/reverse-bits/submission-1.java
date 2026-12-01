class Solution {
    public int reverseBits(int n) {
        int[] bits = new int[32];
        for (int i = 0; i < 32; i++) {
            bits[31 - i] = n % 2;
            n = n >> 1;
        }
        int res = 0;
        for (int i = 31; i >= 0; i--) {
            if (bits[i] != 0) res += (1 << i);
        }
        return res;
    }
}
