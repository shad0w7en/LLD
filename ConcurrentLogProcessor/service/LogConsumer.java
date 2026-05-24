package service;

import factory.LogProcessorFactory;
import model.Log;
import processor.LogProcessor;

public class LogConsumer implements Runnable{
    private final LogQueue logQueue;

    public LogConsumer(LogQueue logQueue) {
        this.logQueue = logQueue;
    }

    @Override
    public void run() {
        while(true){
            try{
                Log log = logQueue.pop();
                LogProcessor processor = LogProcessorFactory.getLogProcessor(log.getType());
                processor.processLog(log);
            }catch(InterruptedException e){
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
}
