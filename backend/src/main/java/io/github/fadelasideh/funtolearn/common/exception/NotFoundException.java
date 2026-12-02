package io.github.fadelasideh.funtolearn.common.exception;

public abstract class NotFoundException extends AppException {

    protected NotFoundException(ExceptionCode code, String message) {
        super(code, message);
    }

    protected NotFoundException(ExceptionCode code, String message, Throwable cause) {
        super(code, message, cause);
    }
}
