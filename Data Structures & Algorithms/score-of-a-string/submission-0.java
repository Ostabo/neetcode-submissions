class Solution {
    public int scoreOfString(String s) {
        if (s.isBlank()) return 0;
        int res = 0;
        for (int i = 1; i < s.length(); i++) {
            res += Math.abs(s.charAt(i) - s.charAt(i - 1));
        }
        return res;
    }
}