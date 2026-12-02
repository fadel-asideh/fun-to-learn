package io.github.fadelasideh.funtolearn.content.book.domain.exception;

import io.github.fadelasideh.funtolearn.common.exception.NotFoundException;

import java.util.UUID;

public class BookNotFoundException extends NotFoundException {

    public BookNotFoundException(UUID id) {
        super(BookExceptionCode.BOOK_NOT_FOUND, "Book " + id + " not found");
    }
}