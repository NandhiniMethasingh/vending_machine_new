package com.gateway.server.exception;

import org.springframework.boot.web.error.ErrorAttributeOptions;
import org.springframework.boot.web.reactive.error.DefaultErrorAttributes;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@Component
public class GlobalExceptionHandler extends DefaultErrorAttributes {

    @Override
    public Map<String, Object> getErrorAttributes(ServerRequest request, ErrorAttributeOptions options) {
        Map<String, Object> errorAttributes = super.getErrorAttributes(request, options);
        
        // Add timestamp
        errorAttributes.put("timestamp", LocalDateTime.now());
        
        // Customize error messages based on exception type
        Throwable throwable = getError(request);
        if (throwable instanceof RouteNotFoundException) {
            errorAttributes.put("status", 404);
            errorAttributes.put("error", "Not Found");
            errorAttributes.put("message", throwable.getMessage());
        } else if (throwable instanceof RouteAlreadyExistsException) {
            errorAttributes.put("status", 409);
            errorAttributes.put("error", "Conflict");
            errorAttributes.put("message", throwable.getMessage());
        } else if (throwable instanceof IllegalArgumentException) {
            errorAttributes.put("status", 400);
            errorAttributes.put("error", "Bad Request");
            errorAttributes.put("message", throwable.getMessage());
        }
        
        return errorAttributes;
    }
}
