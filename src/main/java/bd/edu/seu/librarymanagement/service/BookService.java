package bd.edu.seu.librarymanagement.service;

import bd.edu.seu.librarymanagement.model.Book;
import bd.edu.seu.librarymanagement.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public void saveBook(Book book) {
        if (book.getId() == 0) { // New book
            book.setAvailableCopies(book.getTotalCopies());
        } else { // Existing book
            Book existingBook = bookRepository.findById(book.getId())
                    .orElseThrow(() -> new RuntimeException("Book not found"));
            int copyDifference = book.getTotalCopies() - existingBook.getTotalCopies();
            book.setAvailableCopies(existingBook.getAvailableCopies() + copyDifference);
        }
        bookRepository.save(book);
    }

    public void deleteBook(int id) {
        bookRepository.deleteById(id);
    }

    public Optional<Book> getBookById(int id) {
        return bookRepository.findById(id);
    }

    public List<Book> getAvailableBooks() {
        return bookRepository.findByAvailableTrue();
    }
}