package io.github.fadelasideh.funtolearn.content.book.domain.exception;

public class DuplicateBookTitleException extends RuntimeException {

    public DuplicateBookTitleException(String title) {
        super("A book with the title '" + title + "' already exists");
    }
}
