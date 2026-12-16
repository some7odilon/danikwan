package com.danikwan.common.exception;


/**
 * Exception métier personnalisée pour gérer les erreurs spécifiques à l'application.
 */

public class BusinessException extends RuntimeException {
    
    public BusinessException(String message) {
        super(message);
    }
    
}
