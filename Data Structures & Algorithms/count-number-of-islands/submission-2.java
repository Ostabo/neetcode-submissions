class Solution {

    public int numIslands(char[][] grid) {
        if (grid.length <= 0) return 0;
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        Queue<int[]> q = new LinkedList();
        int noi = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == '0' || visited[i][j]) continue;
                noi++;
                q.add(new int[]{i, j});
                while(!q.isEmpty()) {
                    int[] coords = q.poll();
                    if (visited[coords[0]][coords[1]] || grid[coords[0]][coords[1]] == '0') continue;
                    visited[coords[0]][coords[1]] = true;
                    for (int x = -1; x <= 1; x+=2) {
                        int newX = coords[0] + x;
                        int newY = coords[1] + x;
                        if (newX >= 0 && newX < grid.length) {
                            q.offer(new int[]{newX, coords[1]});
                        }
                        if (newY >= 0 && newY < grid[0].length) {
                            q.offer(new int[]{coords[0], newY});
                        }
                    }
                }
            }
        }
        return noi;
    }

}
