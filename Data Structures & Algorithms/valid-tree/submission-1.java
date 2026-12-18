class Solution {

    class DSU {
        int[] parent;
        int[] rank;

        public int components;

        public DSU(int n) {
            components = n;
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) parent[i] = i;
        }

        public int find(int f) {
            if (parent[f] == f) return parent[f];
            parent[f] = find(parent[f]);
            return parent[f];
        }

        public void union(int n1, int n2) {
            int p1 = find(n1);
            int p2 = find(n2);
            if (p1 == p2) return;
            if (rank[p1] > rank[p2]) {
                parent[p2] = p1;
                rank[p1]++;
            } else {
                parent[p1] = p2;
                rank[p2]++;
            }
            components--;
        }
    }

    public boolean validTree(int n, int[][] edges) {
        if (edges.length > n - 1) {
            return false;
        }
        
        DSU d = new DSU(n);
        for (int[] e : edges) {
            d.union(e[0], e[1]);
        }
        return d.components == 1;
    }
}
