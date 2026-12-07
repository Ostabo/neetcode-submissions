class Solution {

    public String longestPalindrome(String s) {
        if (s.length() <= 1) return s;
        if (s.length() <= 2) return s.charAt(0) == s.charAt(1) ? s : "" + s.charAt(0);
        String res = "" + s.charAt(0);

        for (int i = 0; i < s.length(); i++) {
            for (int j = 0; j <= 1; j++) {
                int l = i - j;
                int r = i + 1;
                while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
                    l--;
                    r++;
                }
                String sub = s.substring(l + 1, r);
                if (sub.length() > res.length()) res = sub;
            }
        }
        return res;
    }
}
