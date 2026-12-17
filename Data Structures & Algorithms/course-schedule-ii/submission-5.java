class Solution {

    public int[] findOrder(int numCourses, int[][] prerequisites) {
        Map<Integer, Set<Integer>> c = new HashMap<>();
        int[] inDegree = new int[numCourses];

        for (int i = 0; i < numCourses; i++) {
            c.put(i, new HashSet<>());
        }

        for (int[] p : prerequisites) {
            if (c.get(p[1]).add(p[0])) {
                inDegree[p[0]]++;
            }
        }

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < numCourses; i++) {
            if (inDegree[i] == 0) q.offer(i);
        }

        int[] res = new int[numCourses];
        int resSize = 0;

        while (!q.isEmpty()) {
            int cur = q.poll();
            res[resSize++] = cur;

            for (int next : c.get(cur)) {
                inDegree[next]--;
                if (inDegree[next] == 0) q.offer(next);
            }
        }

        if (resSize != numCourses) return new int[]{};

        return res;
    }
}