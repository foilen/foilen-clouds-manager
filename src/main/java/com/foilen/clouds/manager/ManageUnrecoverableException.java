package com.foilen.clouds.manager;

public class ManageUnrecoverableException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public ManageUnrecoverableException() {
        super();
    }

    public ManageUnrecoverableException(String message) {
        super(message);
    }

    public ManageUnrecoverableException(String message, Throwable cause) {
        super(message, cause);
    }

}
