package mk.ukim.finki.libraryapi.service;

import java.util.List;
import mk.ukim.finki.libraryapi.model.domain.Author;
import mk.ukim.finki.libraryapi.model.dto.AuthorUpsertDto;

public interface AuthorService {
    List<Author> findAll();
    Author findById(Long id);
    Author create(AuthorUpsertDto dto);
    Author update(Long id, AuthorUpsertDto dto);
    void delete(Long id);
}
