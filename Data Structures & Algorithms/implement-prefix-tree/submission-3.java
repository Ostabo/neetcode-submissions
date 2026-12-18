class PrefixTree {

    class Trie {

        String val;
        List<Trie> next;

        public Trie(String val, List<Trie> next) {
            this.val = val;
            this.next = next;
        }
    };

    Trie root;

    public PrefixTree() {
        root = new Trie("", new LinkedList());
    }

    public void insert(String word) {
        Trie dfs = root;
        boolean progress = true;
        while (dfs != null && progress) {
            progress = false;
            for (Trie opt : dfs.next) {
                if (word.startsWith(opt.val)) {
                    dfs = opt;
                    progress = true;
                    break;
                }
            }
            dfs.next.add(new Trie(word, new LinkedList()));
            break;
        }
    }

    public boolean search(String word) {
        Trie dfs = root;
        boolean progress = true;
        while (progress) {
            progress = false;
            for (Trie opt : dfs.next) {
                if (opt.val.equals(word)) return true;
                if (word.startsWith(opt.val)) {
                    dfs = opt;
                    progress = true;
                    break;
                }
            }
        }
        return false;
    }

    public boolean startsWith(String prefix) {
        Trie dfs = root;
        boolean progress = true;
        while (progress) {
            progress = false;
            for (Trie opt : dfs.next) {
                if (opt.val.startsWith(prefix)) return true;
                if (prefix.startsWith(opt.val)) {
                    dfs = opt;
                    progress = true;
                    break;
                }
            }
        }
        return false;
    }
}
