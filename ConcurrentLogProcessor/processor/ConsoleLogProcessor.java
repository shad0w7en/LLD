package processor;

public class ConsoleLogProcessor implements LogProcessor {
    @Override
    public void processLog(model.Log log) {
        System.out.println("[CONSOLE] " + log.getTimestamp() + " [" + log.getLevel() + "] " + log.getMessage());
    }

}
