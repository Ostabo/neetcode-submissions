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
            if (inDegree[i] <= 0) q.offer(i);
        }

        int[] res = new int[numCourses];
        int resSize = 0;
        while (!q.isEmpty()) {
            int cur = q.poll();
            
            res[resSize++] = cur;
            c.remove(cur);
            for (Map.Entry<Integer, Set<Integer>> e : c.entrySet()) {
                if (e.getValue().contains(cur)) {
                    e.getValue().remove(cur);
                    inDegree[e.getKey()]--;
                    if (inDegree[e.getKey()] <= 0) q.offer(e.getKey());
                }
            }
        }
        if (resSize != numCourses) return new int[]{};

        return res;
    }
}
