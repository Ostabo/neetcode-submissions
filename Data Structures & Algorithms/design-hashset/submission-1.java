class MyHashSet {

    final private int prime = 7867;
    private int[] s;

    public MyHashSet() {
        s = new int[prime];
        Arrays.fill(s, -1);
    }
    
    public void add(int key) {
        s[key % prime] = key;
    }
    
    public void remove(int key) {
        s[key % prime] = -1;
    }
    
    public boolean contains(int key) {
        return s[key % prime] != -1;
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */