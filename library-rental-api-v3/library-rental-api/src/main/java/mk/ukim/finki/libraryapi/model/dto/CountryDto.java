package mk.ukim.finki.libraryapi.model.dto;

import mk.ukim.finki.libraryapi.model.domain.Country;

public record CountryDto(
    Long id,
    String name,
    String continent
) {
    public static CountryDto from(Country country) {
        return new CountryDto(country.getId(), country.getName(), country.getContinent());
    }
}
