package cn;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
public class LogInfo {
    private static final Logger logger = LogManager.getLogger(LogInfo.class);

    public void setLogger(){
        logger.debug("This is a debug message");
        logger.info("This is an info message");
        logger.error("This is an error message");
    }

}
