package io.github.fadelasideh.funtolearn.content.book.dto;

import io.github.fadelasideh.funtolearn.content.book.domain.Book;
import java.time.Instant;
import java.util.UUID;

public record BookResponse(
        UUID id,
        String title,
        String description,
        Instant createdAt,
        Instant updatedAt) {

    public static BookResponse from(Book book) {
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getDescription(),
                book.getCreatedAt(),
                book.getUpdatedAt());
    }
}
