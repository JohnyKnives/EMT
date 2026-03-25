package mk.ukim.finki.libraryapi.repository.specification;

import mk.ukim.finki.libraryapi.model.domain.Book;
import mk.ukim.finki.libraryapi.model.enums.BookCategory;
import mk.ukim.finki.libraryapi.model.enums.BookState;
import org.springframework.data.jpa.domain.Specification;

public final class BookSpecifications {

    private BookSpecifications() {
    }

    public static Specification<Book> idGreaterThanOrEqual(Long fromId) {
        return (root, query, criteriaBuilder) ->
            fromId == null ? null : criteriaBuilder.greaterThanOrEqualTo(root.get("id"), fromId);
    }

    public static Specification<Book> idLessThanOrEqual(Long toId) {
        return (root, query, criteriaBuilder) ->
            toId == null ? null : criteriaBuilder.lessThanOrEqualTo(root.get("id"), toId);
    }

    public static Specification<Book> categoryEquals(BookCategory category) {
        return (root, query, criteriaBuilder) ->
            category == null ? null : criteriaBuilder.equal(root.get("category"), category);
    }

    public static Specification<Book> stateEquals(BookState state) {
        return (root, query, criteriaBuilder) ->
            state == null ? null : criteriaBuilder.equal(root.get("state"), state);
    }

    public static Specification<Book> authorIdEquals(Long authorId) {
        return (root, query, criteriaBuilder) ->
            authorId == null ? null : criteriaBuilder.equal(root.get("author").get("id"), authorId);
    }

    public static Specification<Book> hasAvailableCopies(Boolean hasAvailableCopies) {
        return (root, query, criteriaBuilder) -> {
            if (hasAvailableCopies == null) {
                return null;
            }

            if (Boolean.TRUE.equals(hasAvailableCopies)) {
                return criteriaBuilder.greaterThan(root.get("availableCopies"), 0);
            }

            return criteriaBuilder.lessThanOrEqualTo(root.get("availableCopies"), 0);
        };
    }
}
