class Solution {

    class DSU {
        int[][][] parent;
        int[][] rank;
        char[][] grid;
        int components;

        public DSU(char[][] grid) {
            this.grid = grid;
            components = 0;
            parent = new int[grid.length][grid[0].length][2];
            for (int i = 0; i < parent.length; i++) {
                for (int j = 0; j < parent[0].length; j++) {
                    parent[i][j] = new int[]{i, j};
                    if (grid[i][j] == '1') components++;
                }
            }
            rank = new int[grid.length][grid[0].length];
        }

        public int[] find(int[] n) {
            if (parent[n[0]][n[1]][0] == n[0] && parent[n[0]][n[1]][1] == n[1]) return parent[n[0]][n[1]];
            parent[n[0]][n[1]] = find(parent[n[0]][n[1]]);
            return parent[n[0]][n[1]];
        }

        public void union(int[] n1, int[] n2) {
            if (n1[0] < 0 || n1[0] >= grid.length || n1[1] < 0 || n1[1] >= grid[0].length) return;
            if (n2[0] < 0 || n2[0] >= grid.length || n2[1] < 0 || n2[1] >= grid[0].length) return;
            if (grid[n1[0]][n1[1]] == '0' || grid[n2[0]][n2[1]] == '0') return;
            int[] p1 = find(n1);
            int[] p2 = find(n2);
            if (p1[0] == p2[0] && p1[1] == p2[1]) return;
            if (rank[p1[0]][p1[1]] > rank[p2[0]][p2[1]]) {
                parent[p2[0]][p2[1]] = p1;
                rank[p1[0]][p1[1]]++;
            } else {
                parent[p1[0]][p1[1]] = p2;
                rank[p2[0]][p2[1]]++;
            }
            components--;
        }
    }

    public int numIslands(char[][] grid) {
        if (grid.length <= 0) return 0;
        DSU d = new DSU(grid);
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == '1') {
                    int[] base = new int[]{i, j};
                    if (i > 0 && grid[i - 1][j] == '1') d.union(base, new int[]{i - 1, j});
                    if (j > 0 && grid[i][j - 1] == '1') d.union(base, new int[]{i, j - 1});
                }
            }
        }
        return d.components;
    }

}
