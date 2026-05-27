import model.RateLimitConfig;
import service.RateLimiterService;
import strategy.RateLimiterStrategy;
import strategy.SlidingWindowRateLimiter;

class Main {

    private static void sleep(long milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void main(String[] args) {

        RateLimitConfig config = new RateLimitConfig(3, 10 * 1000);

        RateLimiterStrategy strategy = new SlidingWindowRateLimiter(config);

        RateLimiterService service = new RateLimiterService(strategy);

        Runnable server1 = () -> {
            String userId = "user1";

            for (int i = 0; i < 10; i++) {
                boolean allowed = service.allowRequest(userId);
                System.out.println(Thread.currentThread().getName() + "->Request " + i + ":" + allowed);

                sleep(1000);
            }
        };

        Runnable server2 = () -> {
            String userId = "user2";

            for (int i = 0; i < 10; i++) {
                boolean allowed = service.allowRequest(userId);
                System.out.println(Thread.currentThread().getName() + "->Request " + i + ":" + allowed);

                sleep(1000);
            }
        };

        Thread thread1 = new Thread(server1, "server-1");
        Thread thread2 = new Thread(server2, "server-2");

        thread1.start();
        thread2.start();

    }
}