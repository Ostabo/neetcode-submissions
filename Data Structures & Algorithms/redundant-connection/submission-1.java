class Solution {

    class DSU {
        int[] parent;
        int[] rank;

        public List<int[]> candidates;

        public DSU(int n) {
            n++; // 1-indexed
            parent = new int[n];
            for (int i = 0; i < n; i++) parent[i] = i;
            rank = new int[n];
            candidates = new LinkedList();
        }

        public int find(int n) {
            if (n != parent[n]) 
                parent[n] = find(parent[n]);
            return parent[n];
        }

        public void union(int[] n) {
            int p1 = find(n[0]);
            int p2 = find(n[1]);
            if (p1 == p2) {
                candidates.add(n);
                return;
            }
            if (rank[p1] > rank[p2]) {
                parent[p2] = p1;
                rank[p1]+=rank[p2];
            } else {
                parent[p1] = p2;
                rank[p2]+=rank[p1];
            }
        }
    }

    public int[] findRedundantConnection(int[][] edges) {
        int max = 0;
        for (int[] e : edges) {
            max = Math.max(max, Math.max(e[0], e[1]));
        }
        DSU dsu = new DSU(max);
        for (int[] e : edges) {
            dsu.union(e);
        }
        return dsu.candidates.get(dsu.candidates.size() - 1);
    }
}
