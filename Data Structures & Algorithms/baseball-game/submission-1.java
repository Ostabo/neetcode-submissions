class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> s = new Stack();
        int sum = 0;
        for (String cur : operations) {
            if ("+".equals(cur)) {
                int tmp = s.pop();
                int next = tmp + s.peek();
                sum += next;
                s.push(tmp);
                s.push(next);
            } else if ("D".equals(cur)) {
                int add = s.peek() * 2;
                sum += add;
                s.push(add);
            } else if ("C".equals(cur)) {
                sum -= s.pop();
            } else {
                int add = Integer.valueOf(cur);
                sum += add;
                s.push(add);
            }
        }
        return sum;
    }
}