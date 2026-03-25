package mk.ukim.finki.libraryapi.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import mk.ukim.finki.libraryapi.event.BookRentedEvent;
import mk.ukim.finki.libraryapi.event.BookUnavailableEvent;
import mk.ukim.finki.libraryapi.model.domain.Author;
import mk.ukim.finki.libraryapi.model.domain.Book;
import mk.ukim.finki.libraryapi.model.dto.BookUpsertDto;
import mk.ukim.finki.libraryapi.model.enums.BookCategory;
import mk.ukim.finki.libraryapi.model.enums.BookState;
import mk.ukim.finki.libraryapi.model.exception.InvalidBookOperationException;
import mk.ukim.finki.libraryapi.model.exception.InvalidRequestException;
import mk.ukim.finki.libraryapi.model.exception.ResourceNotFoundException;
import mk.ukim.finki.libraryapi.model.projection.BookDetailedProjection;
import mk.ukim.finki.libraryapi.model.projection.BookShortProjection;
import mk.ukim.finki.libraryapi.repository.BookRepository;
import mk.ukim.finki.libraryapi.repository.specification.BookSpecifications;
import mk.ukim.finki.libraryapi.service.AuthorService;
import mk.ukim.finki.libraryapi.service.BookService;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final AuthorService authorService;
    private final ApplicationEventPublisher eventPublisher;

    public BookServiceImpl(
        BookRepository bookRepository,
        AuthorService authorService,
        ApplicationEventPublisher eventPublisher
    ) {
        this.bookRepository = bookRepository;
        this.authorService = authorService;
        this.eventPublisher = eventPublisher;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Book> findAllByIdRange(Long fromId, Long toId) {
        return bookRepository.findByIdBetweenOrderByIdAsc(fromId, toId);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Book> search(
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
    ) {
        validateIdRange(fromId, toId);
        Sort sort = buildSort(sortBy, sortDirection);

        Specification<Book> specification = Specification.where(BookSpecifications.idGreaterThanOrEqual(fromId))
            .and(BookSpecifications.idLessThanOrEqual(toId))
            .and(BookSpecifications.categoryEquals(category))
            .and(BookSpecifications.stateEquals(state))
            .and(BookSpecifications.authorIdEquals(authorId))
            .and(BookSpecifications.hasAvailableCopies(hasAvailableCopies));

        return bookRepository.findAll(specification, PageRequest.of(page, size, sort));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BookShortProjection> findShortProjectionPage(int page, int size) {
        return bookRepository.findAllBy(PageRequest.of(page, size, Sort.by("id").ascending()));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BookDetailedProjection> findDetailedProjectionPage(int page, int size) {
        return bookRepository.findAllProjectedBy(PageRequest.of(page, size, Sort.by("id").ascending()));
    }

    @Override
    @Transactional(readOnly = true)
    public Book findById(Long id) {
        return bookRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Book with id " + id + " was not found"));
    }

    @Override
    public Book create(BookUpsertDto dto) {
        Author author = authorService.findById(dto.authorId());

        Book book = new Book();
        book.setName(dto.name());
        book.setCategory(dto.category());
        book.setAuthor(author);
        book.setState(dto.state());
        book.setAvailableCopies(dto.availableCopies());

        return bookRepository.save(book);
    }

    @Override
    public Book update(Long id, BookUpsertDto dto) {
        Book book = findById(id);
        Author author = authorService.findById(dto.authorId());

        book.setName(dto.name());
        book.setCategory(dto.category());
        book.setAuthor(author);
        book.setState(dto.state());
        book.setAvailableCopies(dto.availableCopies());

        return bookRepository.save(book);
    }

    @Override
    public void delete(Long id) {
        Book book = findById(id);
        bookRepository.delete(book);
    }

    @Override
    public Book rent(Long id) {
        Book book = findById(id);

        if (book.getState() == BookState.BAD) {
            throw new InvalidBookOperationException("Book with id " + id + " is in BAD condition and cannot be rented");
        }

        if (book.getAvailableCopies() == null || book.getAvailableCopies() <= 0) {
            throw new InvalidBookOperationException("Book with id " + id + " has no available copies");
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        Book savedBook = bookRepository.save(book);

        LocalDateTime eventTime = LocalDateTime.now();
        eventPublisher.publishEvent(new BookRentedEvent(
            savedBook.getId(),
            savedBook.getName(),
            savedBook.getAvailableCopies(),
            eventTime
        ));

        if (savedBook.getAvailableCopies() == 0) {
            eventPublisher.publishEvent(new BookUnavailableEvent(
                savedBook.getId(),
                savedBook.getName(),
                eventTime
            ));
        }

        return savedBook;
    }

    private void validateIdRange(Long fromId, Long toId) {
        if (fromId == null && toId == null) {
            return;
        }

        if (fromId == null || toId == null) {
            throw new InvalidRequestException("For filtering books by id, both query parameters a and b are required");
        }

        if (fromId > toId) {
            throw new InvalidRequestException("Parameter a must be less than or equal to parameter b");
        }
    }

    private Sort buildSort(String sortBy, String sortDirection) {
        String resolvedSortBy = sortBy == null || sortBy.isBlank() ? "createdAt" : sortBy;
        String resolvedSortDirection = sortDirection == null || sortDirection.isBlank() ? "desc" : sortDirection;

        if (!resolvedSortBy.equals("name") && !resolvedSortBy.equals("createdAt")) {
            throw new InvalidRequestException("sortBy must be either 'name' or 'createdAt'");
        }

        Sort.Direction direction;
        try {
            direction = Sort.Direction.fromString(resolvedSortDirection);
        } catch (IllegalArgumentException exception) {
            throw new InvalidRequestException("sortDirection must be either 'asc' or 'desc'");
        }

        return Sort.by(direction, resolvedSortBy);
    }
}
