package com.easyapps.easydues.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.easyapps.easydues.logging.enums.ErrorType;

@Component
public class ErrorLogger {

    private static final Logger logger = LoggerFactory.getLogger("ERROR_LOGGER");

 
    public void log(ErrorType type, String context, String msg, Throwable ex) {
        logger.error("Type: [{}] - Context: [{}] - Message: [{}] >>  ", type, context, msg, ex);
    }
    
    
    
}
