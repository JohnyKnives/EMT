package mk.ukim.finki.libraryapi.repository;

import mk.ukim.finki.libraryapi.model.domain.BookOverviewView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookOverviewViewRepository extends JpaRepository<BookOverviewView, Long> {
}
