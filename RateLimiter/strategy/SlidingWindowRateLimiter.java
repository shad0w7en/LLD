package strategy;

import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

import model.RateLimitConfig;

public class SlidingWindowRateLimiter implements RateLimiterStrategy {

    private final ConcurrentHashMap<String, Queue<Long>> userRequestMap;

    private final RateLimitConfig rateLimitConfig;

    public SlidingWindowRateLimiter(RateLimitConfig rateLimitConfig) {
        this.rateLimitConfig = rateLimitConfig;
        this.userRequestMap = new ConcurrentHashMap<>();
    }

    @Override
    public boolean allowRequest(String userId) {
        long currentTime = System.currentTimeMillis();

        Queue<Long> requestQueue = userRequestMap.computeIfAbsent(userId, key -> new ConcurrentLinkedQueue<>());

        synchronized (requestQueue) {
            removeExpiredRequest(requestQueue, currentTime);

            if (requestQueue.size() < rateLimitConfig.getMaxRequest()) {
                requestQueue.offer(currentTime);
                return true;
            }
            return false;
        }
    }

    private void removeExpiredRequest(Queue<Long> requestQueue, long currentTime) {
        while (!requestQueue.isEmpty() && currentTime - requestQueue.peek() >= rateLimitConfig.getWindowSize()) {
            requestQueue.poll();
        }
    }

}
