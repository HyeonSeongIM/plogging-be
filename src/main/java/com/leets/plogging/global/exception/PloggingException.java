package com.leets.plogging.global.exception;

import lombok.Getter;

@Getter
public class PloggingException extends RuntimeException {

    private final ErrorCode errorCode;

    public PloggingException(ErrorCode errorCode) {
        super(errorCode.getMessage());
        this.errorCode = errorCode;
    }
}
