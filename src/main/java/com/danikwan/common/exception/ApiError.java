package com.danikwan.common.exception;

import java.time.Instant;
import java.util.List;


// format d'une erreur retournée par l'API
public record ApiError(
    Instant timestamp,
    int status,
    String error,
    String message,
    String path,            
    List<String> details
) {

}
