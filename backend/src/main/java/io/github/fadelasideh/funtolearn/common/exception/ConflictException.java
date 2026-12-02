package io.github.fadelasideh.funtolearn.common.exception;

public abstract class ConflictException extends AppException {
    protected ConflictException(ExceptionCode code, String message) {
        super(code, message);
    }

    protected ConflictException(ExceptionCode code, String message, Throwable cause) {
        super(code, message, cause);
    }
}
