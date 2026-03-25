package mk.ukim.finki.libraryapi.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import java.util.List;
import mk.ukim.finki.libraryapi.model.dto.AuthorDto;
import mk.ukim.finki.libraryapi.model.dto.AuthorUpsertDto;
import mk.ukim.finki.libraryapi.service.AuthorService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {

    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    @GetMapping
    public List<AuthorDto> findAll() {
        return authorService.findAll().stream()
            .map(AuthorDto::from)
            .toList();
    }

    @GetMapping("/{id}")
    public AuthorDto findById(@PathVariable Long id) {
        return AuthorDto.from(authorService.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a new author")
    public AuthorDto create(@Valid @RequestBody AuthorUpsertDto dto) {
        return AuthorDto.from(authorService.create(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing author")
    public AuthorDto update(@PathVariable Long id, @Valid @RequestBody AuthorUpsertDto dto) {
        return AuthorDto.from(authorService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete an author")
    public void delete(@PathVariable Long id) {
        authorService.delete(id);
    }
}
