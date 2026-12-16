class MedianFinder {

    PriorityQueue<Integer> pql;
    PriorityQueue<Integer> pqr;

    public MedianFinder() {
        pql = new PriorityQueue(Comparator.naturalOrder().reversed());
        pqr = new PriorityQueue(Comparator.naturalOrder());
    }
    
    public void addNum(int num) {
        if (pql.size() <= 0) {
            pql.offer(num);
            return;
        }
        if (num <= pql.peek()) {
            pql.offer(num);
        } else {
            pqr.offer(num);
        }
        
        while (pql.size() > pqr.size() + 1) {
            pqr.offer(pql.poll());
        }
        while (pql.size() < pqr.size()) {
            pql.offer(pqr.poll());
        }
    }
    
    public double findMedian() {
        if (pql.size() > pqr.size()) return pql.peek();
        else return (pql.peek() + pqr.peek()) / 2.0;
    }
}
