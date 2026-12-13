class CountSquares {

    Map<Integer, Map<Integer, Integer>> xAxis;

    public CountSquares() {
        xAxis = new HashMap();
    }

    public void add(int[] point) {
        xAxis.computeIfAbsent(point[0], x -> new HashMap<>())
             .merge(point[1], 1, Integer::sum);
    }

    public int count(int[] point) {
        Map<Integer, Integer> candidates = xAxis.get(point[0]);
        if (candidates == null) return 0;

        int ways = 0;

        for (int c : candidates.keySet()) {
            if (c == point[1]) continue;

            int diff = c - point[1];
            int candidateCount = candidates.get(c);

            // Check right side
            Map<Integer, Integer> otherXAxis = xAxis.get(point[0] + diff);
            if (otherXAxis != null) {
                int foundXPair = otherXAxis.getOrDefault(point[1], 0);
                int foundXYPair = otherXAxis.getOrDefault(c, 0);

                ways += candidateCount * foundXPair * foundXYPair;
            }

            // Check left side
            Map<Integer, Integer> otherOtherXAxis = xAxis.get(point[0] - diff);
            if (otherOtherXAxis != null) {
                int foundXPair = otherOtherXAxis.getOrDefault(point[1], 0);
                int foundXYPair = otherOtherXAxis.getOrDefault(c, 0);

                ways += candidateCount * foundXPair * foundXYPair;
            }
        }

        return ways;
    }
}