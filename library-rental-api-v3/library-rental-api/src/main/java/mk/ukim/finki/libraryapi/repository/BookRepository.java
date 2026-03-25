package mk.ukim.finki.libraryapi.repository;

import java.util.List;
import java.util.Optional;
import mk.ukim.finki.libraryapi.model.domain.Book;
import mk.ukim.finki.libraryapi.model.projection.BookDetailedProjection;
import mk.ukim.finki.libraryapi.model.projection.BookShortProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, Long>, JpaSpecificationExecutor<Book> {

    @Override
    @EntityGraph(attributePaths = {"author", "author.country"})
    List<Book> findAll();

    @Override
    @EntityGraph(attributePaths = {"author", "author.country"})
    Optional<Book> findById(Long id);

    @EntityGraph(attributePaths = {"author", "author.country"})
    List<Book> findByIdBetweenOrderByIdAsc(Long fromId, Long toId);

    @Override
    @EntityGraph(attributePaths = {"author", "author.country"})
    Page<Book> findAll(@Nullable Specification<Book> spec, Pageable pageable);

    Page<BookShortProjection> findAllBy(Pageable pageable);

    Page<BookDetailedProjection> findAllProjectedBy(Pageable pageable);

    boolean existsByAuthor_Id(Long authorId);
}
