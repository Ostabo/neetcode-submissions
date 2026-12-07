class Solution {
    public boolean checkInclusion(String s1, String s2) {
        Map<Character, Integer> f = new HashMap();
        for (char c : s1.toCharArray()) {
            f.put(c, f.getOrDefault(c, 0) + 1);
        }

        Map<Character, Integer> c = new HashMap(f);
        int l = 0;
        int r = l + s1.length() - 1;
        char[] cs = s2.toCharArray();
        while (r < cs.length) {
            char key = cs[r];
            if (!c.containsKey(key)) {
                l++;
                r = l + s1.length() - 1;
                c = new HashMap(f);
                continue;
            }

            int count = c.get(key);
            if (count == 1) {
                c.remove(key);
            } else {
                c.put(key, count - 1);
            }

            if (c.size() <= 0) {
                return true;
            }
            r--;
        }

        return false;
    }
}
