package mk.ukim.finki.libraryapi.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import mk.ukim.finki.libraryapi.model.dto.BookDto;
import mk.ukim.finki.libraryapi.model.dto.BookListDto;
import mk.ukim.finki.libraryapi.model.dto.BookUpsertDto;
import mk.ukim.finki.libraryapi.model.enums.BookCategory;
import mk.ukim.finki.libraryapi.model.enums.BookState;
import mk.ukim.finki.libraryapi.model.projection.BookDetailedProjection;
import mk.ukim.finki.libraryapi.model.projection.BookShortProjection;
import mk.ukim.finki.libraryapi.service.BookService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    @Operation(summary = "List and search books with pagination, sorting and filters")
    public Page<BookListDto> findAll(
        @RequestParam(name = "page", defaultValue = "0") int page,
        @RequestParam(name = "size", defaultValue = "10") int size,
        @RequestParam(name = "sortBy", defaultValue = "createdAt") String sortBy,
        @RequestParam(name = "sortDirection", defaultValue = "desc") String sortDirection,
        @RequestParam(name = "a", required = false) Long fromId,
        @RequestParam(name = "b", required = false) Long toId,
        @RequestParam(name = "category", required = false) BookCategory category,
        @RequestParam(name = "state", required = false) BookState state,
        @RequestParam(name = "authorId", required = false) Long authorId,
        @RequestParam(name = "hasAvailableCopies", required = false) Boolean hasAvailableCopies
    ) {
        return bookService.search(
                page,
                size,
                sortBy,
                sortDirection,
                fromId,
                toId,
                category,
                state,
                authorId,
                hasAvailableCopies
            )
            .map(BookListDto::from);
    }

    @GetMapping("/projections/short")
    @Operation(summary = "List books through a short projection")
    public Page<BookShortProjection> findShortProjectionPage(
        @RequestParam(name = "page", defaultValue = "0") int page,
        @RequestParam(name = "size", defaultValue = "10") int size
    ) {
        return bookService.findShortProjectionPage(page, size);
    }

    @GetMapping("/projections/detailed")
    @Operation(summary = "List books through a detailed projection")
    public Page<BookDetailedProjection> findDetailedProjectionPage(
        @RequestParam(name = "page", defaultValue = "0") int page,
        @RequestParam(name = "size", defaultValue = "10") int size
    ) {
        return bookService.findDetailedProjectionPage(page, size);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get one book by id with author and country loaded through EntityGraph")
    public BookDto findById(@PathVariable Long id) {
        return BookDto.from(bookService.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a new book")
    public BookDto create(@Valid @RequestBody BookUpsertDto dto) {
        return BookDto.from(bookService.create(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing book")
    public BookDto update(@PathVariable Long id, @Valid @RequestBody BookUpsertDto dto) {
        return BookDto.from(bookService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete a book")
    public void delete(@PathVariable Long id) {
        bookService.delete(id);
    }

    @PatchMapping("/{id}/rent")
    @Operation(summary = "Mark a book as rented and trigger events/listeners")
    public BookDto rent(@PathVariable Long id) {
        return BookDto.from(bookService.rent(id));
    }
}
