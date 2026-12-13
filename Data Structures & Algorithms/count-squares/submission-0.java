class CountSquares {

    Map<Integer, List<Integer>> xAxis;

    public CountSquares() {
        xAxis = new HashMap();
    }

    public void add(int[] point) {
        xAxis.computeIfAbsent(point[0], (x) -> new LinkedList()).add(point[1]);
    }

    public int count(int[] point) {
        List<Integer> candidates = xAxis.get(point[0]);
        if (candidates == null) return 0;

        int ways = 0;

        for (int c : candidates) {
            if (c == point[1]) continue;

            int diff = c - point[1];

            // Check right side
            List<Integer> otherXAxis = xAxis.get(point[0] + diff);
            if (otherXAxis != null) {
                int foundXPair = 0;
                int foundXYPair = 0;

                for (int oc : otherXAxis) {
                    if (oc == point[1]) foundXPair++;
                    if (oc == c) foundXYPair++;
                }

                ways += foundXPair * foundXYPair;
            }

            // Check left side
            List<Integer> otherOtherXAxis = xAxis.get(point[0] - diff);
            if (otherOtherXAxis != null) {
                int foundXPair = 0;
                int foundXYPair = 0;

                for (int oc : otherOtherXAxis) {
                    if (oc == point[1]) foundXPair++;
                    if (oc == c) foundXYPair++;
                }

                ways += foundXPair * foundXYPair;
            }
        }

        return ways;
    }
}