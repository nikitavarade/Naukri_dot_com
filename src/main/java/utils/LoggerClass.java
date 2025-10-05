package utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoggerClass {
    private static final Logger logger = LogManager.getLogger(LoggerClass.class);

    public static Logger getLogger() {
        return logger;
    }
}
