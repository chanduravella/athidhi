package com.athidhi.exception;

import lombok.Data;

@Data
public class Error {

    private String message;
    private String cause;
    private String stackTrace;
}
