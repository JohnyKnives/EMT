package mk.ukim.finki.libraryapi.service.impl;

import java.util.List;
import mk.ukim.finki.libraryapi.model.domain.Author;
import mk.ukim.finki.libraryapi.model.domain.Country;
import mk.ukim.finki.libraryapi.model.dto.AuthorUpsertDto;
import mk.ukim.finki.libraryapi.model.exception.InvalidRequestException;
import mk.ukim.finki.libraryapi.model.exception.ResourceNotFoundException;
import mk.ukim.finki.libraryapi.repository.AuthorRepository;
import mk.ukim.finki.libraryapi.repository.BookRepository;
import mk.ukim.finki.libraryapi.service.AuthorService;
import mk.ukim.finki.libraryapi.service.CountryService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;
    private final CountryService countryService;
    private final BookRepository bookRepository;

    public AuthorServiceImpl(
        AuthorRepository authorRepository,
        CountryService countryService,
        BookRepository bookRepository
    ) {
        this.authorRepository = authorRepository;
        this.countryService = countryService;
        this.bookRepository = bookRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Author> findAll() {
        return authorRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Author findById(Long id) {
        return authorRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Author with id " + id + " was not found"));
    }

    @Override
    public Author create(AuthorUpsertDto dto) {
        Country country = countryService.findById(dto.countryId());

        Author author = new Author();
        author.setName(dto.name());
        author.setSurname(dto.surname());
        author.setCountry(country);

        return authorRepository.save(author);
    }

    @Override
    public Author update(Long id, AuthorUpsertDto dto) {
        Author author = findById(id);
        Country country = countryService.findById(dto.countryId());

        author.setName(dto.name());
        author.setSurname(dto.surname());
        author.setCountry(country);

        return authorRepository.save(author);
    }

    @Override
    public void delete(Long id) {
        Author author = findById(id);

        if (bookRepository.existsByAuthor_Id(id)) {
            throw new InvalidRequestException(
                "Author with id " + id + " cannot be deleted because there are books linked to this author"
            );
        }

        authorRepository.delete(author);
    }
}
