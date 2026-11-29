class Solution {

    Map<String, Map<String, Integer>> cache;

    public int longestCommonSubsequence(String text1, String text2) {
        cache = new HashMap();
        return dfs(text1, text2);
    }

    private int dfs(String t1, String t2) {
        if (cache.containsKey(t1) && cache.get(t1).containsKey(t2)) return cache.get(t1).get(t2);
        if (t1.isBlank() || t2.isBlank()) {
            cache(t1, t2, 0);
            return 0;
        }
        char[] c1 = t1.toCharArray();
        char[] c2 = t2.toCharArray();
        if (c1[0] == c2[0]) {
            int res = 1 + dfs(t1.substring(1), t2.substring(1));
            
            cache(t1, t2, res);

            return res;
        }
        int res = Math.max(dfs(t1.substring(1), t2), dfs(t1, t2.substring(1)));
        cache(t1, t2, res);
        return res;
    }

    private void cache(String t1, String t2, int res) {
        if (cache.containsKey(t1)) {
            cache.get(t1).put(t2, res);
        } else {
            Map<String, Integer> m = new HashMap();
            m.put(t2, res);
            cache.put(t1, m);
        }
    }
}
