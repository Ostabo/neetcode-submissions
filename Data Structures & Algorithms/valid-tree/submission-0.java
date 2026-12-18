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
        DSU d = new DSU(n);
        Map<Integer, Set<Integer>> al = new HashMap<>();
        for (int i = 0; i < n; i++) al.put(i, new HashSet());
        for (int[] e : edges) {
            d.union(e[0], e[1]);
            al.get(e[0]).add(e[1]);
            al.get(e[1]).add(e[0]);
        }
        if (d.components != 1) return false;

        boolean[] seen = new boolean[n];

        Queue<Integer> q = new LinkedList();
        q.offer(0);

        while(!q.isEmpty()) {
            int cur = q.poll();
            if (seen[cur]) return false;
            Set<Integer> next = al.get(cur);
            for (int option : next) {
                al.get(option).remove(cur);
            }
            seen[cur] = true;
            q.addAll(next);
        }

        return true;
    }
}
