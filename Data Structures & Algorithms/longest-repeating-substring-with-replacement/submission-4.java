class Solution {

    public int characterReplacement(String s, int k) {
        Map<Character, Integer> freq = new HashMap();
        int max = 1;
        int l = 0;
        int r = 1;
        freq.put(s.charAt(0), 1);
        char mf = s.charAt(0);
        while (r < s.length()) {
            freq.put(s.charAt(r), freq.getOrDefault(s.charAt(r), 0) + 1);
            if (freq.get(s.charAt(r)) > freq.get(mf)) {
                mf = s.charAt(r);
            }
            if (r - l - freq.get(mf) < k) {
                r++;
            } else {
                freq.put(s.charAt(l), freq.getOrDefault(s.charAt(l), 0) - 1);
                l++;
                r++;
            }
            max = Math.max(max, r - l);
        }
        return max;
    }
}
