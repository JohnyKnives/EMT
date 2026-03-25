package mk.ukim.finki.libraryapi.model.dto;

import mk.ukim.finki.libraryapi.model.domain.Author;

public record AuthorDto(
    Long id,
    String name,
    String surname,
    CountryDto country
) {
    public static AuthorDto from(Author author) {
        return new AuthorDto(
            author.getId(),
            author.getName(),
            author.getSurname(),
            CountryDto.from(author.getCountry())
        );
    }
}
