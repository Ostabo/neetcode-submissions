class Solution {
    public int[] replaceElements(int[] arr) {
        int[] res = new int[arr.length];
        for (int i = 0; i < res.length; i++) {
            int max = 0;
            for (int j = i + 1; j < arr.length; j++) {
                max = Math.max(max, arr[j]);
            }
            res[i] = max;
        }
        res[res.length - 1] = -1;
        return res;
    }
}