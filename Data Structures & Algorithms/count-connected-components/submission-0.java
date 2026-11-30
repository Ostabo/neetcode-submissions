class Solution {

    Set<Integer> visited;
    int components;

    public int countComponents(int n, int[][] edges) {
        visited = new HashSet();
        components = 0;
        Map<Integer, List<Integer>> g = new HashMap();
        for (int i = 0; i < n; i++) g.put(i, new LinkedList());
        for (int[] e : edges) {
            g.get(e[0]).add(e[1]);
            g.get(e[1]).add(e[0]);
        }

        for (Map.Entry<Integer, List<Integer>> entry : g.entrySet()) {
            if (visited.contains(entry.getKey())) continue;
            dfs(entry.getValue(), entry.getKey(), g, true);
        }

        return components;
    }

    private void dfs(List<Integer> next, int cur, Map<Integer, List<Integer>> g, boolean start) {
        if (visited.contains(cur)) return;
        if (start) {
            start = false;
            components++;
        }
        visited.add(cur);
        for (int n : next) {
            if (visited.contains(n)) continue;
            dfs(g.get(n), n, g, false);
        }        
    }
}
