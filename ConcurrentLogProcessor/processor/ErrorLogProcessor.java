package processor;

public class ErrorLogProcessor implements LogProcessor {
    @Override
    public void processLog(model.Log log) {
        System.err.println("[ERROR] " + log.getTimestamp() + " [" + log.getLevel() + "] " + log.getMessage());
    }
    
}
