package mk.ukim.finki.libraryapi.model.projection;

import mk.ukim.finki.libraryapi.model.enums.BookCategory;
import mk.ukim.finki.libraryapi.model.enums.BookState;
import org.springframework.beans.factory.annotation.Value;

public interface BookDetailedProjection {
    Long getId();
    String getName();
    BookCategory getCategory();
    BookState getState();
    Integer getAvailableCopies();

    @Value("#{target.author.name}")
    String getAuthorName();

    @Value("#{target.author.surname}")
    String getAuthorSurname();

    @Value("#{target.author.country.name}")
    String getAuthorCountry();
}
