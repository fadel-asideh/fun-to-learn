package io.github.fadelasideh.funtolearn.content.book.domain.exception;

import io.github.fadelasideh.funtolearn.common.exception.ExceptionCode;

public enum BookExceptionCode implements ExceptionCode {
    BOOK_NOT_FOUND,
    DUPLICATE_BOOK_TITLE;

    @Override
    public String getCode() {
        return name();
    }
}
