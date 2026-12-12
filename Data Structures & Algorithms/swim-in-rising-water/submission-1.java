class Solution {
    public int swimInWater(int[][] grid) {
        int[][] dist = new int[grid.length][grid[0].length];
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length;j++) {
                dist[i][j] = -1;
            }
        }       

        dist[0][0] = grid[0][0];
        PriorityQueue<int[]> q = new PriorityQueue<>((a, b) -> a[2] - b[2]);
        q.offer(new int[]{0 , 0, dist[0][0]});
        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int x = cur[0], y = cur[1];
            for (int i = -1; i <= 1; i+=2) {
                if (x + i >= 0 && x + i < grid.length) {
                    int newDist = Math.max(dist[x][y], grid[x + i][y]);
                    if (dist[x + i][y] == -1 || newDist < dist[x + i][y]) {
                        dist[x + i][y] = newDist;
                        q.offer(new int[]{x + i, y, dist[x + i][y]});
                    }
                }
                if (y + i >= 0 && y + i < grid.length) {
                    int newDist = Math.max(dist[x][y], grid[x][y + i]);
                    if (dist[x][y + i] == -1 || newDist < dist[x][y + i]) {
                        dist[x][y + i] = newDist;
                        q.offer(new int[]{x, y + i, dist[x][y + i]});
                    }
                }
            }
        }

        return dist[grid.length - 1][grid[0].length - 1];
    }
}
