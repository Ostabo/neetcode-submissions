class Solution {

    public int[] findOrder(int numCourses, int[][] prerequisites) {
        Map<Integer, Set<Integer>> c = new HashMap<>();
        int[] inDegree = new int[numCourses];
        for (int i = 0; i < numCourses; i++) c.put(i, new HashSet());
        for (int[] p : prerequisites) {
            c.get(p[0]).add(p[1]);
            inDegree[p[0]]++;
        }
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < numCourses; i++) {
            q.offer(i);
        }

        int[] res = new int[numCourses];
        int resSize = 0;
        int lastProcess = q.size();
        while (!q.isEmpty()) {
            int cur = q.poll();
            if (inDegree[cur] > 0) {
                if (lastProcess <= 0) return new int[]{};
                q.offer(cur);
                lastProcess--;
            } else {
                lastProcess = q.size();
                res[resSize++] = cur;
                c.remove(cur);
                for (Map.Entry<Integer, Set<Integer>> e : c.entrySet()) {
                    if (e.getValue().contains(cur)) {
                        e.getValue().remove(cur);
                        inDegree[e.getKey()]--;
                    }
                }
            }
        }

        return res;
    }
}
