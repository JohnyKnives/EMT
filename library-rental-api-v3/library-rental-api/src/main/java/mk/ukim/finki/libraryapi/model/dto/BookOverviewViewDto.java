package mk.ukim.finki.libraryapi.model.dto;

import mk.ukim.finki.libraryapi.model.domain.BookOverviewView;
import mk.ukim.finki.libraryapi.model.enums.BookCategory;
import mk.ukim.finki.libraryapi.model.enums.BookState;

public record BookOverviewViewDto(
    Long id,
    String name,
    BookCategory category,
    BookState state,
    Integer availableCopies,
    String authorFullName,
    String countryName
) {
    public static BookOverviewViewDto from(BookOverviewView view) {
        return new BookOverviewViewDto(
            view.getId(),
            view.getName(),
            view.getCategory(),
            view.getState(),
            view.getAvailableCopies(),
            view.getAuthorFullName(),
            view.getCountryName()
        );
    }
}
