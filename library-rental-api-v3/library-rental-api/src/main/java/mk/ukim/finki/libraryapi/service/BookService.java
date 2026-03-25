package mk.ukim.finki.libraryapi.service;

import java.util.List;
import mk.ukim.finki.libraryapi.model.domain.Book;
import mk.ukim.finki.libraryapi.model.dto.BookUpsertDto;
import mk.ukim.finki.libraryapi.model.enums.BookCategory;
import mk.ukim.finki.libraryapi.model.enums.BookState;
import mk.ukim.finki.libraryapi.model.projection.BookDetailedProjection;
import mk.ukim.finki.libraryapi.model.projection.BookShortProjection;
import org.springframework.data.domain.Page;

public interface BookService {

    List<Book> findAll();

    List<Book> findAllByIdRange(Long fromId, Long toId);

    Page<Book> search(
        int page,
        int size,
        String sortBy,
        String sortDirection,
        Long fromId,
        Long toId,
        BookCategory category,
        BookState state,
        Long authorId,
        Boolean hasAvailableCopies
    );

    Page<BookShortProjection> findShortProjectionPage(int page, int size);

    Page<BookDetailedProjection> findDetailedProjectionPage(int page, int size);

    Book findById(Long id);

    Book create(BookUpsertDto dto);

    Book update(Long id, BookUpsertDto dto);

    void delete(Long id);

    Book rent(Long id);
}
