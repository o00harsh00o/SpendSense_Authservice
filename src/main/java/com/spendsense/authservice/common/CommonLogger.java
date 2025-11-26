package com.spendsense.authservice.common;

public class CommonLogger {

    public static void info(String msg) {
        LoggerFactory.getLogger(LoggerFactory.LogType.INFO).log(msg);
    }

    public static void debug(String msg) {
        LoggerFactory.getLogger(LoggerFactory.LogType.DEBUG).log(msg);
    }

    public static void error(String msg) {
        LoggerFactory.getLogger(LoggerFactory.LogType.ERROR).log(msg);
    }

    public static void request(String msg) {
        LoggerFactory.getLogger(LoggerFactory.LogType.REQUEST).log(msg);
    }

    public static void custom(String name, String msg) {
        LoggerFactory.getLogger(name).log(msg);
    }
}
