package com.spendsense.authservice.common;

public class LoggerFactory {

    public enum LogType {
        INFO, DEBUG, ERROR, REQUEST, CUSTOM
    }

    public static AppLogger getLogger(LogType type) {
        switch(type) {
            case DEBUG: return new JsonFileLogger("debug");
            case ERROR: return new JsonFileLogger("error");
            case REQUEST: return new JsonFileLogger("request");
            case CUSTOM: default: return new JsonFileLogger("custom");
            case INFO: return new JsonFileLogger("info");
        }
    }

    public static AppLogger getLogger(String name) {
        return new JsonFileLogger(name);
    }
}
