class Solution {
    public Map<Integer, Integer> shortestPath(int n, List<List<Integer>> edges, int src) {
        Map<Integer, Integer> res = new HashMap();
        res.put(src, 0);
        Map<Integer, List<int[]>> g = new HashMap();
        for (List<Integer> e : edges) {
            List<int[]> l = g.getOrDefault(e.get(0), new LinkedList<>());
            l.add(new int[]{e.get(1), e.get(2)});
            g.put(e.get(0), l);
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        pq.addAll(g.getOrDefault(src, List.of()));

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int latest = res.getOrDefault(cur[0], Integer.MAX_VALUE);
            if (latest > cur[1]) {
                res.put(cur[0], cur[1]);
                for (int[] opt : g.getOrDefault(cur[0], List.of())) {
                    pq.offer(new int[]{opt[0], cur[1] + opt[1]});
                }
            }
        }

        for (int i = 0; i < n; i++) res.putIfAbsent(i, -1);
        return res;
    }  
}
