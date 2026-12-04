import java.util.*;
class Twitter {
    private int time = 0;
    private Map<Integer, List<int[]>> tweets = new HashMap<>();
    private Map<Integer, Set<Integer>> follows = new HashMap<>();
    public void postTweet(int userId, int tweetId) {
        tweets.computeIfAbsent(userId, k -> new ArrayList<>()).add(new int[]{time++, tweetId});
    }
    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<int[]> heap = new PriorityQueue<>((a,b)->Integer.compare(b[0],a[0]));
        Set<Integer> followees = follows.getOrDefault(userId, new HashSet<>());
        addTweets(heap,userId);
        for(int f: followees) addTweets(heap,f);
        List<Integer> result = new ArrayList<>();
        for(int i=0;i<10 && !heap.isEmpty();i++) result.add(heap.poll()[1]);
        return result;
    }
    private void addTweets(PriorityQueue<int[]> heap,int userId){
        List<int[]> list=tweets.get(userId);
        if(list!=null) heap.addAll(list);
    }
    public void follow(int followerId,int followeeId){
        if(followerId!=followeeId) follows.computeIfAbsent(followerId,k->new HashSet<>()).add(followeeId);
    }
    public void unfollow(int followerId,int followeeId){
        Set<Integer> s=follows.get(followerId);
        if(s!=null) s.remove(followeeId);
    }
}