class MyHashSet {

    final private int prime = 5393 ;
    private boolean[] s;

    public MyHashSet() {
        s = new boolean[prime];
    }
    
    public void add(int key) {
        s[key % prime] = true;
    }
    
    public void remove(int key) {
        s[key % prime] = false;
    }
    
    public boolean contains(int key) {
        return s[key % prime];
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */