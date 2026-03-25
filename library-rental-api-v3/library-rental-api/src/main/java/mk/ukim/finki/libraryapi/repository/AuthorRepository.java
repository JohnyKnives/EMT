package mk.ukim.finki.libraryapi.repository;

import mk.ukim.finki.libraryapi.model.domain.Author;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {

    @Override
    @EntityGraph(attributePaths = "country")
    List<Author> findAll();

    @Override
    @EntityGraph(attributePaths = "country")
    Optional<Author> findById(Long id);
}
