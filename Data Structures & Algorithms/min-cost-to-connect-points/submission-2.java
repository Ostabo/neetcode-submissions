class Solution {

    class DSU {
        public int[] parent;
        public int[] rank;

        public DSU(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                rank[i] = 0;
            }
        }

        public int find(int c) {
            if (parent[c] != c) {
                parent[c] = find(parent[c]);
            }
            return parent[c];
        }

        public boolean union(int c1, int c2) {
            int p1 = find(c1);
            int p2 = find(c2);
            if (p1 == p2) return false;
            if (rank[p1] < rank[p2]) {
                parent[p2] = p1;
                rank[p1]++;
            } else {
                parent[p1] = p2;
                rank[p2]++;
            }
            return true;
        }
    }

    private int manhattan(int[] p1, int[] p2) {
        return Math.abs(p1[0] - p2[0]) + Math.abs(p1[1] - p2[1]);
    }

    public int minCostConnectPoints(int[][] points) {
        if (points.length <= 1) return 0;
        if (points.length <= 2) return manhattan(points[0], points[1]);
        DSU dsu = new DSU(points.length);

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[2] - b[2]);
        for (int i = 0; i < points.length; i++) {
            for (int j = i + 1; j < points.length; j++) { 
                pq.offer(new int[]{ i, j, manhattan(points[i], points[j]) });
            }
        }

        int totalCost = 0;
        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            if (dsu.union(cur[0], cur[1])) totalCost += cur[2];
        }

        return totalCost;
    }
}
