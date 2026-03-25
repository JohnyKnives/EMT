package mk.ukim.finki.libraryapi.model.dto;

import java.time.LocalDateTime;
import mk.ukim.finki.libraryapi.model.domain.Book;
import mk.ukim.finki.libraryapi.model.enums.BookCategory;
import mk.ukim.finki.libraryapi.model.enums.BookState;

public record BookDto(
    Long id,
    LocalDateTime createdAt,
    LocalDateTime updatedAt,
    String name,
    BookCategory category,
    AuthorDto author,
    BookState state,
    Integer availableCopies
) {
    public static BookDto from(Book book) {
        return new BookDto(
            book.getId(),
            book.getCreatedAt(),
            book.getUpdatedAt(),
            book.getName(),
            book.getCategory(),
            AuthorDto.from(book.getAuthor()),
            book.getState(),
            book.getAvailableCopies()
        );
    }
}
