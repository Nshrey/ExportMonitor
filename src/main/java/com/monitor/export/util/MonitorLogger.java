package com.monitor.export.util;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class MonitorLogger {

    private static final Logger LOGGER = Logger.getLogger("ExportMonitorLogger");

    static {
        try {
            FileHandler fileHandler =
                    new FileHandler("export-monitor.log", true); // append mode
            fileHandler.setFormatter(new SimpleFormatter());
            LOGGER.addHandler(fileHandler);
            LOGGER.setUseParentHandlers(false); // no console spam
        } catch (IOException e) {
            throw new RuntimeException("Failed to initialize logger", e);
        }
    }

    public static void info(String message) {
        LOGGER.log(Level.INFO, message);
    }

    public static void error(String message, Exception e) {
        LOGGER.log(Level.SEVERE, message, e);
    }
}
