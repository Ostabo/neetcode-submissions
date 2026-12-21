class Solution {

    class State {
        String cur;
        int steps;
        int cost;

        public State(String cur, int steps, int cost) {
            this.cur = cur;
            this.steps = steps;
            this.cost = cost;
        }
    }

    public int openLock(String[] deadends, String target) {
        Set<String> dead = new HashSet<>(Arrays.asList(deadends));

        if (dead.contains("0000")) return -1;

        PriorityQueue<State> pq =
            new PriorityQueue<>((a, b) -> Integer.compare(a.cost, b.cost));

        Map<String, Integer> bestSteps = new HashMap<>();

        bestSteps.put("0000", 0);
        pq.offer(new State("0000", 0, calcCost("0000", target)));

        while (!pq.isEmpty()) {
            State s = pq.poll();

            if (s.steps != bestSteps.get(s.cur)) continue;

            if (s.cur.equals(target)) return s.steps;

            for (int i = 0; i < 4; i++) {
                for (int dir : new int[]{1, -1}) {
                    String next = rotate(s.cur, i, dir);

                    if (dead.contains(next)) continue;

                    int newSteps = s.steps + 1;

                    if (newSteps >= bestSteps.getOrDefault(next, Integer.MAX_VALUE)) {
                        continue;
                    }

                    bestSteps.put(next, newSteps);

                    int priority = newSteps + calcCost(next, target);

                    pq.offer(new State(next, newSteps, priority));
                }
            }
        }

        return -1;
    }

    private String rotate(String cur, int i, int dir) {
        char[] chars = cur.toCharArray();

        chars[i] = (char) ('0' + (chars[i] - '0' + dir + 10) % 10);

        return new String(chars);
    }

    private int calcCost(String cur, String target) {
        int cost = 0;

        for (int i = 0; i < 4; i++) {
            int a = cur.charAt(i) - '0';
            int b = target.charAt(i) - '0';

            int diff = Math.abs(a - b);

            cost += Math.min(diff, 10 - diff);
        }

        return cost;
    }
}