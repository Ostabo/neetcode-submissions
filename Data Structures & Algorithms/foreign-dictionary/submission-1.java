class Solution {
    public String foreignDictionary(String[] words) {
        Map<Character, Set<Character>> pre = new HashMap<>();

        for (String s : words) {
            for (char c : s.toCharArray()) {
                if (!pre.containsKey(c)) pre.put(c, new HashSet());
            }
        }

        for (int i = 0; i < words.length - 1; i++) {
            String w1 = words[i];
            String w2 = words[i + 1];
            int w1i = 0;
            int w2i = 0;
            while (w1i < w1.length() && w2i < w2.length() && w1.charAt(w1i) == w2.charAt(w2i)) {
                w1i++;
                w2i++;
            }
            if (w2i >= w2.length() && w1i < w1.length()) return "";
            if (w1i >= w1.length()) continue;
            pre.get(w2.charAt(w2i)).add(w1.charAt(w1i));
        }

        Queue<Character> q = new LinkedList();
        for (char c : pre.keySet()) q.offer(c);

        StringBuilder sb = new StringBuilder();
        int lastProcess = q.size();
        while (!q.isEmpty()) {
            char cur = q.poll();
            if (!pre.containsKey(cur)) continue;
            Set<Character> curSet = pre.get(cur);
            if (curSet.isEmpty()) {
                sb.append(cur);
                lastProcess = q.size();
                pre.remove(cur);
                for (Set<Character> s : pre.values()) {
                    s.remove(cur);
                }
            } else {
                if (lastProcess <= 0) return "";
                lastProcess--;
                q.offer(cur);
            }
        }
        return sb.toString();
    }
}
