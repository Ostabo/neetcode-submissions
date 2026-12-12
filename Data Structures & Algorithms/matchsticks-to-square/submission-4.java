class Solution {

    int originalTarget;

    public boolean makesquare(int[] matchsticks) {
        if (matchsticks.length < 4) return false;
        Arrays.sort(matchsticks);
        for (int i = 0; i < matchsticks.length / 2; i++) {
            int tmp = matchsticks[i];
            matchsticks[i] = matchsticks[matchsticks.length - i - 1];
            matchsticks[matchsticks.length - i - 1] = tmp;
        }

        int target = 0;
        for (int s : matchsticks) {
            target += s;
        }
        target /= 4;
        originalTarget = target;

        return dfs(matchsticks, target, new boolean[matchsticks.length]);
    }

    private boolean dfs(int[] ms, int target, boolean[] used) {
        if (target < 0) return false;
        if (target == 0) {
            target = originalTarget;
        }

        boolean skippedAll = true;
        boolean res = false;
        for (int i = 0; i < ms.length; i++) {
            if (used[i]) continue;
            skippedAll = false;
            used[i] = true;
            res = dfs(ms, target - ms[i], used);
            used[i] = false;
            if (res) return true;
            boolean skipped = false;
            while (i + 1 < ms.length && ms[i + 1] == ms[i]) {
                i++;
                skipped = true;
            }
            if (skipped) i--;
        }
        return skippedAll && target == originalTarget;
    }
}