class Solution {
    public int getSum(int a, int b) {
        int overhead = 0;
        int res = 0;
        for (int i = 0; i < 32; i++) {
            int b1 = a & 1;
            int b2 = b & 1;

            res = res | (b1 ^ b2 ^ overhead) << i;
            overhead = (b1 & b2) | (b1 | b2) & overhead;

            a = a >>> 1;
            b = b >>> 1;
        }
        return res;
    }
}
