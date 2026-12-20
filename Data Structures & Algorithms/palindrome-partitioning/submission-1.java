class Solution {

    Map<String, Boolean> memo;
    private boolean isPalindrome(String s) {
        if (s.length() <= 1) return true;
        if (memo.containsKey(s)) return memo.get(s);
        Stack<Character> st = new Stack();
        for (int i = 0; i < s.length(); i++) {
            if (s.length() % 2 == 1 && i == s.length() / 2) continue;
            if (i < s.length() / 2) {
                st.push(s.charAt(i));
            } else {
                if (st.pop() != s.charAt(i)) {
                    memo.put(s, false);
                    return false;
                }
            }
        }
        memo.put(s, st.isEmpty());
        return st.isEmpty();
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
            if (i - lastTook <= 1) res.add(l);
            return;
        }
        String cur = s.substring(lastTook, i);
        
        dfs(s, lastTook, i + 1, l);

        if (!isPalindrome(cur)) return;

        List<String> next = new LinkedList();
        next.addAll(l);
        next.add(cur);
        dfs(s, i, i + 1, next);
    }
}
