class Solution {
    public int largestRectangleArea(int[] heights) {
        if (heights.length <= 0) return 0;
        int max = heights[0];
        Stack<int[]> s = new Stack();
        s.push(new int[]{max, 0});
        for (int i = 1; i <= heights.length; i++) {
            int[] top = new int[]{i == heights.length ? 0 : heights[i], i};
            while (!s.isEmpty() && top[0] < s.peek()[0]) {
                int[] p = s.pop();
                int area = p[0] * (i - p[1]);
                if (area > max) max = area;
                top[1] = p[1];
            }
            s.push(top);
        }
        return max;
    }
}
