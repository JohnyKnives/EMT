package mk.ukim.finki.libraryapi.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import mk.ukim.finki.libraryapi.model.enums.BookCategory;
import mk.ukim.finki.libraryapi.model.enums.BookState;

public record BookUpsertDto(
    @NotBlank(message = "Book name is required")
    String name,

    @NotNull(message = "Category is required")
    BookCategory category,

    @NotNull(message = "Author ID is required")
    Long authorId,

    @NotNull(message = "State is required")
    BookState state,

    @NotNull(message = "Available copies are required")
    @Min(value = 0, message = "Available copies cannot be negative")
    Integer availableCopies
) {
}
