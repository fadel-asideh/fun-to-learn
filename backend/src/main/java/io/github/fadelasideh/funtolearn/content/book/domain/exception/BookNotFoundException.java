package io.github.fadelasideh.funtolearn.content.book.domain.exception;

import java.util.UUID;

public class BookNotFoundException extends RuntimeException {

    public BookNotFoundException(UUID id) {
        super("Book " + id + " not found");
    }
}
