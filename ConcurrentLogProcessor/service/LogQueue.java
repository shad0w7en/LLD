package service;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

import model.Log;

public class LogQueue {
    private final BlockingQueue<Log> queue;

    public LogQueue(int capacity) {
        this.queue = new LinkedBlockingQueue<>(capacity);
    }

    public void push(Log log) throws InterruptedException {
        queue.put(log);
    }

    public Log pop() throws InterruptedException {
        return queue.take();
    }

}
