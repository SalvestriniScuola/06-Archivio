package dev.lieno;


public enum StatusCode {
    OK,
    BAD_REQUEST,
    NOT_FOUND,
    NOT_IMPLEMENTED,
    INTERNAL;

    public int getCode() {
        switch (this) {
            case OK: return 200;
            case BAD_REQUEST: return 400;
            case NOT_FOUND: return 404;
            case NOT_IMPLEMENTED: return 501;
            default: return 500;
        }
    }
}


