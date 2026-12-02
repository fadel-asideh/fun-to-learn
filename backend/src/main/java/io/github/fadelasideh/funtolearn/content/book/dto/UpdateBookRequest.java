package io.github.fadelasideh.funtolearn.content.book.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateBookRequest(
        @NotBlank(message = "Title is required.")
        @Size(max = 250, message = "Title must be at most 250 characters.")
        String title,

        @Size(max = 2000, message = "Description must be at most 2000 characters.")
        String description) {
}
