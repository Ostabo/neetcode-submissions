class Solution {
    public String longestCommonPrefix(String[] strs) {
        String res = "";
        if (strs.length <= 0) return res;
        int i = 0;
        while (res.length() < strs[0].length()) {
            char cur = strs[0].charAt(i);
            for (String s : strs) {
                if (s.isEmpty() || i >= s.length()) return res;
                if (s.charAt(i) != cur) return res;
            }
            res += strs[0].charAt(i);
            i++;
        }
        return res;
    }
}