package 设计推特;

import java.util.*;

class Twitter {
    // 存储每条推文的信息
    private static class Tweet {
        int tweetId;
        int timestamp;

        public Tweet(int tweetId, int timestamp) {
            this.tweetId = tweetId;
            this.timestamp = timestamp;
        }
    }

    // 全局时间戳，用于记录推文发布时间
    private int timestamp = 0;

    // 存储每个用户发布的推文
    private final Map<Integer, List<Tweet>> userTweets;

    // 存储每个用户的关注列表
    private final Map<Integer, Set<Integer>> userFollows;

    public Twitter() {
        userTweets = new HashMap<>();
        userFollows = new HashMap<>();
    }

    public void postTweet(int userId, int tweetId) {
        // 初始化用户推文列表（如果不存在）
        userTweets.putIfAbsent(userId, new ArrayList<>());
        // 添加新推文，时间戳递增
        userTweets.get(userId).add(new Tweet(tweetId, timestamp++));
    }

    public List<Integer> getNewsFeed(int userId) {
        // 初始化用户关注列表（如果不存在）
        userFollows.putIfAbsent(userId, new HashSet<>());
        // 用户默认关注自己
        userFollows.get(userId).add(userId);

        // 使用优先队列（最大堆）来合并多个有序列表
        PriorityQueue<Tweet> pq = new PriorityQueue<>((a, b) -> b.timestamp - a.timestamp);

        // 将用户及其关注者的所有推文加入优先队列
        for (int followeeId : userFollows.get(userId)) {
            List<Tweet> tweets = userTweets.get(followeeId);
            if (tweets != null) {
                for (int i = tweets.size() - 1; i >= 0 && i >= tweets.size() - 10; i--) {
                    pq.offer(tweets.get(i));
                }
            }
        }

        // 取最近的10条推文
        List<Integer> result = new ArrayList<>();
        int count = 0;
        while (!pq.isEmpty() && count < 10) {
            result.add(pq.poll().tweetId);
            count++;
        }

        return result;
    }

    public void follow(int followerId, int followeeId) {
        // 初始化关注列表（如果不存在）
        userFollows.putIfAbsent(followerId, new HashSet<>());
        // 添加关注关系
        userFollows.get(followerId).add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        // 如果关注列表存在，则移除关注关系
        if (userFollows.containsKey(followerId)) {
            userFollows.get(followerId).remove(followeeId);
        }
    }
}
