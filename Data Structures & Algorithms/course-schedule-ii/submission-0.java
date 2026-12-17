class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        Map<Integer, Set<Integer>> coursesToTake = new HashMap<>();
        for (int i = 0; i < numCourses; i++) coursesToTake.put(i, new HashSet());
        for (int[] p : prerequisites) {
            coursesToTake.get(p[0]).add(p[1]);
        }
        Set<Integer> done = new HashSet();
        int[] res = new int[numCourses];
        int count = 0;
        while (count < res.length) {
            int canBeDone = -1;
            for (int i = 0; i < numCourses; i++) {
                if (!done.contains(i) && coursesToTake.get(i).isEmpty()) {
                    canBeDone = i;
                    done.add(i);
                    break;
                }
            }
            res[count] = canBeDone;
            count++;
            for (int i = 0; i < numCourses; i++) {
                coursesToTake.get(i).remove(canBeDone);
            }
            if (canBeDone == -1) return new int[]{};
        }
        return res;
    }
}
