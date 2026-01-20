package bd.edu.seu.librarymanagement.repository;

import bd.edu.seu.librarymanagement.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Integer> {
    List<Book> findByAvailableTrue();

    List<Book> findByTitleContainingIgnoreCase(String query);


    Optional<Book> findByIsbn(String isbn);
}
