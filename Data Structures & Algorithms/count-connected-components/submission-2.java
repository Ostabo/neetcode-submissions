class Solution {

    int components;

    class DSU {
        public int[] parent;
        public int[] rank;

        public DSU(int n) {
            parent = new int[n];
            for (int i = 0; i < n; i++) parent[i] = i;
            rank = new int[n];
            Arrays.fill(rank, 1);
        }

        public int find(int n) {
            if (parent[n] != n) {
                parent[n] = find(parent[n]);
            }
            return parent[n];
        }

        public void union(int n1, int n2) {
            if (n1 == n2) return;

            int p1 = find(n1);
            int p2 = find(n2);
            if (p1 == p2) return;
            if (rank[p1] > rank[p2]) {
                int tmp = p1;
                p1 = p2;
                p2 = tmp;
            }

            components--;

            parent[p2] = p1;
            rank[p1] += rank[p2];
        }
    }

    public int countComponents(int n, int[][] edges) {
        components = n;
        DSU d = new DSU(n);
        for (int[] e : edges) {
            d.union(e[0], e[1]);
        }
        return components;
    }
}
