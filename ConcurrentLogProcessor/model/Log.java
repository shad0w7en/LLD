package model;

import java.time.LocalDateTime;

public class Log {
    private final String message;
    private final LogLevel level;
    private final LogType type;
    private final LocalDateTime timestamp;

    public Log(String message, LogLevel level, LogType type) {
        this.message = message;
        this.level = level;
        this.type = type;
        this.timestamp = LocalDateTime.now();
    }

    public String getMessage() {
        return message;
    }

    public LogLevel getLevel() {
        return level;
    }

    public LogType getType() {
        return type;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
