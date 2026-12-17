class Solution {

    final Set<Character> vowels = new HashSet<>(
        Arrays.asList('a', 'e', 'i', 'o', 'u')
    );

    public int findTheLongestSubstring(String s) {
        int[] mask = new int[s.length() + 1];

        int[] bits = new int[128];
        bits['a'] = 1;
        bits['e'] = 2;
        bits['i'] = 4;
        bits['o'] = 8;
        bits['u'] = 16;

        Map<Integer, Integer> first = new HashMap<>();
        first.put(0, -1);

        int max = 0;

        for (int i = 1; i <= s.length(); i++) {
            mask[i] = mask[i - 1];

            char c = s.charAt(i - 1);

            if (vowels.contains(c)) {
                mask[i] ^= bits[c];
            }

            if (first.containsKey(mask[i])) {
                max = Math.max(max, i - 1 - first.get(mask[i]));
            } else {
                first.put(mask[i], i - 1);
            }
        }

        return max;
    }
}