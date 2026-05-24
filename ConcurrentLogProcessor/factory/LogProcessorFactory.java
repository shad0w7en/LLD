package factory;

import model.LogType;
import processor.ConsoleLogProcessor;
import processor.ErrorLogProcessor;
import processor.LogProcessor;

public class LogProcessorFactory {
    private LogProcessorFactory() {
    }

    public static LogProcessor getLogProcessor(LogType logType) {
        switch (logType) {
            case CONSOLE:
                return new ConsoleLogProcessor();
            case ERROR:
                return new ErrorLogProcessor();
            default:
                throw new IllegalArgumentException("Unsupported log type: " + logType);
        }
    }
}
