class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        Map<Integer, Set<Integer>> coursesToTake = new HashMap<>();
        for (int i = 0; i < numCourses; i++) coursesToTake.put(i, new HashSet());
        for (int[] p : prerequisites) {
            coursesToTake.get(p[0]).add(p[1]);
        }
        int[] res = new int[numCourses];
        int count = 0;
        while (count < res.length) {
            int canBeDone = -1;
            for (Map.Entry<Integer, Set<Integer>> e : coursesToTake.entrySet()) {
                if (e.getValue().isEmpty()) {
                    canBeDone = e.getKey();
                    coursesToTake.remove(e.getKey());
                    break;
                }
            }
            res[count] = canBeDone;
            count++;
            for (Map.Entry<Integer, Set<Integer>> e : coursesToTake.entrySet()) {
                e.getValue().remove(canBeDone);
            }
            if (canBeDone == -1) return new int[]{};
        }
        return res;
    }
}
