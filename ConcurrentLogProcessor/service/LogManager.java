package service;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import model.Log;
import model.LogLevel;
import model.LogType;

public class LogManager {
    private final LogQueue logQueue;
    private final ExecutorService consumerPool;

    public LogManager(int queueCapacity, int numConsumers) {
        this.logQueue = new LogQueue(queueCapacity);
        this.consumerPool = Executors.newFixedThreadPool(numConsumers);

        startConsumers(numConsumers);
    }

    private void startConsumers(int numConsumers) {
        for (int i = 0; i < numConsumers; i++) {
            consumerPool.submit(new LogConsumer(logQueue));
        }
    }

    public void log(String message, LogLevel level, LogType type) throws InterruptedException {
        try {
            Log log = new Log(message, level, type);
            logQueue.push(log);
        } catch (IllegalArgumentException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void shutdown() {
        consumerPool.shutdownNow();
    }
}
