class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> s = new Stack();
        for (String cur : operations) {
            if ("+".equals(cur)) {
                int tmp = s.pop();
                int next = tmp + s.peek();
                s.push(tmp);
                s.push(next);
            } else if ("D".equals(cur)) {
                s.push(s.peek() * 2);
            } else if ("C".equals(cur)) {
                s.pop();
            } else {
                s.push(Integer.valueOf(cur));
            }
        }
        int sum = 0;
        while (!s.isEmpty()) sum += s.pop();
        return sum;
    }
}