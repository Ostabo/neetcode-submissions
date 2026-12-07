class Solution {
    public int largestRectangleArea(int[] heights) {
        if (heights.length <= 0) return 0;
        int max = 0;
        for (int h : heights) max = Math.max(max, h);

        int[] s = new int[max];
        Arrays.fill(s, -1);

        int res = 0;
        for (int i = 0; i < heights.length; i++) {
            int cur = heights[i];
            if (cur > res) res = cur;
            for (int j = 0; j < max; j++) {
                if (j >= cur) {
                    s[j] = i;
                }
            }
            for (int j = 0; j < s.length; j++) {
                int area = (i - s[j]) * (j + 1);
                if (area > res) res = area;
            }
        }

        return res;
    }
}
