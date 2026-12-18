class PrefixTree {

    class Trie {

        Character val;
        Map<Character, Trie> next;

        public Trie(Character val, Map<Character, Trie> next) {
            this.val = val;
            this.next = next;
        }
    };

    Trie root;

    public PrefixTree() {
        root = new Trie(';', new HashMap());
    }

    public void insert(String word) {
        Trie t = root;
        int i = 0;
        for (; i < word.length() && t.next.containsKey(word.charAt(i)); i++) {
            t = t.next.get(word.charAt(i));
        }
        for (; i < word.length(); i++) {
            char cur = word.charAt(i);
            Trie next = new Trie(cur, new HashMap());
            t.next.put(cur, next);
            t = next;
        }
        t.next.put(';', new Trie(';', null));
    }

    public boolean search(String word) {
        Trie t = root;
        int i = 0;
        for (; i < word.length() && t.next.containsKey(word.charAt(i)); i++) {
            t = t.next.get(word.charAt(i));
        }
        return i == word.length() && t.next.containsKey(';');
    }

    public boolean startsWith(String prefix) {
        Trie t = root;
        int i = 0;
        for (; i < prefix.length() && t.next.containsKey(prefix.charAt(i)); i++) {
            t = t.next.get(prefix.charAt(i));
        }
        return i == prefix.length();
    }
}
