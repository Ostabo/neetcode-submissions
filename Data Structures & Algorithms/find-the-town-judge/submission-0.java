class Solution {
    public int findJudge(int n, int[][] trust) {
        Map<Integer, Set<Integer>> isTrustedBy = new HashMap();
        Map<Integer, Set<Integer>> trusts = new HashMap();
        for (int i = 1; i <= n; i++) {
            isTrustedBy.put(i, new HashSet());
            trusts.put(i, new HashSet());
        }
        for (int[] edge : trust) {
            isTrustedBy.get(edge[1]).add(edge[0]);
            trusts.get(edge[0]).add(edge[1]);
        }

        List<Integer> candidates = new LinkedList();
        for (Map.Entry<Integer, Set<Integer>> e : trusts.entrySet()) {
            if (e.getValue().isEmpty() && isTrustedBy.get(e.getKey()).size() == n - 1) {
                candidates.add(e.getKey());
            }
        }
        return candidates.size() == 1 ? candidates.get(0) : -1;
    }
}