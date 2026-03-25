package mk.ukim.finki.libraryapi.model.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import mk.ukim.finki.libraryapi.model.enums.BookCategory;
import mk.ukim.finki.libraryapi.model.enums.BookState;
import org.hibernate.annotations.Immutable;

@Entity
@Immutable
@Table(name = "vw_book_overview")
public class BookOverviewView {

    @Id
    private Long id;

    private String name;

    @Enumerated(EnumType.STRING)
    private BookCategory category;

    @Enumerated(EnumType.STRING)
    private BookState state;

    @Column(name = "available_copies")
    private Integer availableCopies;

    @Column(name = "author_full_name")
    private String authorFullName;

    @Column(name = "country_name")
    private String countryName;

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BookCategory getCategory() {
        return category;
    }

    public BookState getState() {
        return state;
    }

    public Integer getAvailableCopies() {
        return availableCopies;
    }

    public String getAuthorFullName() {
        return authorFullName;
    }

    public String getCountryName() {
        return countryName;
    }
}
