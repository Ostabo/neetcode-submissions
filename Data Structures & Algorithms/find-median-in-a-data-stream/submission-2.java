class MedianFinder {

    ArrayList<Integer> list;

    public MedianFinder() {
        list = new ArrayList();
    }
    
    public void addNum(int num) {
        int l = 0;
        int r = list.size();
        while (l < r) {
            int m = l + (r - l) / 2;
            if (list.get(m) < num) {
                l = m + 1;
            } else {
                r = m;
            }
        }
        list.add(l, num);
    }
    
    public double findMedian() {
        if (list.size() % 2 == 1) {
            return list.get((list.size() - 1) / 2);
        }

        return (list.get((list.size() - 1) / 2) + list.get(list.size() / 2)) / 2.0;
    }
}
