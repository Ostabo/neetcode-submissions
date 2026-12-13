class Solution {
    public boolean validPalindrome(String s) {
        int l = 0;
        int r = s.length() - 1;
        boolean usedBuffer = false;
        while (l < r) {
            if (s.charAt(l) != s.charAt(r) && !usedBuffer) {
                usedBuffer = true;
                return validPalindromeNB(s.substring(l, r)) || validPalindromeNB(s.substring(l + 1, r + 1));
            } else if (s.charAt(l) != s.charAt(r)) {
                return false;
            } else {
                l++;
                r--;
            }
        }
        return true;
    }


    public boolean validPalindromeNB(String s) {
        int l = 0;
        int r = s.length() - 1;
        while (l < r) {
            if (s.charAt(l) != s.charAt(r)) {
                return false;
            } else {
                l++;
                r--;
            }
        }
        return true;
    }
}