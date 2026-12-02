package io.github.fadelasideh.funtolearn.content.book.domain.exception;

import io.github.fadelasideh.funtolearn.common.exception.ConflictException;

public class DuplicateBookTitleException extends ConflictException {

    public DuplicateBookTitleException(String title) {
        super(BookExceptionCode.DUPLICATE_BOOK_TITLE, "A book with the title '" + title + "' already exists");
    }
}
