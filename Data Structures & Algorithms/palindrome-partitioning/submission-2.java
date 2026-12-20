class Solution {

    Map<String, Boolean> memo;
    private boolean isPalindrome(String s) {
        if (s.length() <= 1) return true;
        if (memo.containsKey(s)) return memo.get(s);
        int l = 0;
        int r = s.length() - 1;
        while (l < r && s.charAt(l) == s.charAt(r)) {
            l++;
            r--;
        }
        boolean res = s.length() % 2 == 1 ? r - l <= 1 : r - l <= 0;
        memo.put(s, res);
        return res;
    }

    List<List<String>> res;

    public List<List<String>> partition(String s) {
        res = new LinkedList();
        memo = new HashMap();
        dfs(s, 0, 1, new LinkedList());
        return res;
    }

    private void dfs(String s, int lastTook, int i, List<String> l) {
        if (i > s.length()) {
            if (i - lastTook <= 1) res.add(new LinkedList(l));
            return;
        }
        String cur = s.substring(lastTook, i);

        dfs(s, lastTook, i + 1, l);

        if (!isPalindrome(cur)) return;

        l.add(cur);
        dfs(s, i, i + 1, l);
        l.remove(l.size() - 1);
    }
}
