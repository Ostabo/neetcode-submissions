class Solution {

    Map<String, Integer> cache;

    public int longestCommonSubsequence(String text1, String text2) {
        cache = new HashMap();
        return dfs(text1, text2);
    }

    private int dfs(String t1, String t2) {
        String key = t1 + ":" + t2;
        if (cache.containsKey(key)) return cache.get(key);
        if (t1.isBlank() || t2.isBlank()) {
            cache.put(key, 0);
            return 0;
        }
        char[] c1 = t1.toCharArray();
        char[] c2 = t2.toCharArray();
        if (c1[0] == c2[0]) {
            int res = 1 + dfs(t1.substring(1), t2.substring(1));
            cache.put(key, res);
            return res;
        }
        int res = Math.max(dfs(t1.substring(1), t2), dfs(t1, t2.substring(1)));
        cache.put(key, res);
        return res;
    }
}
