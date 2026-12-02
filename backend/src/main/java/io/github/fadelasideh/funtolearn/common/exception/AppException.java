package io.github.fadelasideh.funtolearn.common.exception;

public abstract class AppException extends RuntimeException {
    private final String code;

    protected AppException(ExceptionCode code, String message) {
        super(message);
        this.code = code.getCode();
    }

    protected AppException(ExceptionCode code, String message, Throwable cause) {
        super(message, cause);
        this.code = code.getCode();
    }

    public String getCode() {
        return this.code;
    }

}
