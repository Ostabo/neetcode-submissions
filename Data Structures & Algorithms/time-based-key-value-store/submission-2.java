class TimeMap {

    Map<String, TreeMap<Integer, String>> m;

    public TimeMap() {
        m = new HashMap();
    }
    
    public void set(String key, String value, int timestamp) {
        TreeMap<Integer, String> tm = m.getOrDefault(key, new TreeMap());
        tm.put(timestamp, value);
        m.put(key, tm);
    }
    
    public String get(String key, int timestamp) {
        TreeMap<Integer, String> tm = m.get(key);
        if (tm == null) return "";
        Integer k = tm.floorKey(timestamp);
        if (k == null) return "";
        return tm.getOrDefault(k, "");
    }
}
