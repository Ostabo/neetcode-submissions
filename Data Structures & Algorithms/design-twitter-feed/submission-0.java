class Twitter {

    class Post {
        public int postId;
        public long timestamp;
        public Post(int postId, long timestamp) {
            this.postId = postId;
            this.timestamp = timestamp;
        }
    }

    Map<Integer, Set<Integer>> follows;
    Map<Integer, LinkedList<Post>> posts;

    public Twitter() {
        follows = new HashMap();
        posts = new HashMap();
        for (int i = 1; i <= 500; i++) {
            Set<Integer> f = new HashSet();
            f.add(i);
            follows.put(i, f);
            posts.put(i, new LinkedList<>());
        }
    }
    
    public void postTweet(int userId, int tweetId) {
        posts.get(userId).offer(new Post(tweetId, System.nanoTime()));
    }
    
    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<Post> pq = new PriorityQueue<>((p1, p2) -> Long.compare(p2.timestamp, p1.timestamp));
        for (int f : follows.get(userId)) {
            pq.addAll(posts.get(f));
        }
        List<Integer> res = new ArrayList(10);
        int count = 1;
        while (!pq.isEmpty() && count <= 10) {
            res.add(pq.poll().postId);
            count++;
        }
        return res;
    }
    
    public void follow(int followerId, int followeeId) {
        follows.get(followerId).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        follows.get(followerId).remove(followeeId);
    }
}
