class Solution {

    Set<String> done;
    List<List<Integer>> res;

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        done = new HashSet();
        res = new LinkedList();
        res.add(List.of());
        dfs(nums, 0, new LinkedList());
        return res;
    }

    private void dfs(int[] nums, int i, List<Integer> path) {
        if (i >= nums.length) {
            return;
        }

        dfs(nums, i + 1, new LinkedList(path));

        List<Integer> next = new LinkedList(path);
        next.add(nums[i]);
        String key = keyFromList(next);
        if (!done.contains(key)) {
            res.add(next);
            done.add(key);
        }
        dfs(nums, i + 1, next);
    }

    private String keyFromList(List<Integer> l) {
        l.sort((a, b) -> a - b);
        StringBuilder sb = new StringBuilder();
        for (int n : l) sb.append(n);
        return sb.toString();
    }
}
