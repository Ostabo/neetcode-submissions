class DynamicArray {

    int[] a;
    int c;

    public DynamicArray(int capacity) {
        a = new int[capacity];
        c = 0;
    }

    public int get(int i) {
        return a[i];
    }

    public void set(int i, int n) {
        if (a[i] == 0) c++;
        a[i] = n;
    }

    public void pushback(int n) {
        if (c >= a.length) resize();
        a[c] = n;
        c++;
    }

    public int popback() {
        int r = a[c - 1];
        a[c - 1] = 0;
        c--;
        return r;
    }

    private void resize() {
        int[] n = new int[a.length * 2];
        for (int i = 0; i < a.length; i++) n[i] = a[i];
        a = n;
    }

    public int getSize() {
        return c;
    }

    public int getCapacity() {
        return a.length;
    }
}
