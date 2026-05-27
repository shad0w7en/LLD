package model;


public class RateLimitConfig {
    private final int maxRequest;
    private final int windowSizeInMillis;

    public RateLimitConfig(int maxRequest , int windowSizeInMillis){
        this.maxRequest = maxRequest;
        this.windowSizeInMillis = windowSizeInMillis;
    }


    public int getMaxRequest(){
        return maxRequest;
    }

    public int getWindowSize(){
        return windowSizeInMillis;
    }
}
