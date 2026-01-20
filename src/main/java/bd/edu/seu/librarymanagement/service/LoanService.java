package bd.edu.seu.librarymanagement.service;

import bd.edu.seu.librarymanagement.model.Book;
import bd.edu.seu.librarymanagement.model.Loan;
import bd.edu.seu.librarymanagement.model.User;
import bd.edu.seu.librarymanagement.repository.LoanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class LoanService {

    private static final double DAILY_FINE = 50.0;
    private final LoanRepository loanRepository;
    private final BookService bookService;

    @Autowired
    public LoanService(LoanRepository loanRepository, BookService bookService) {
        this.loanRepository = loanRepository;
        this.bookService = bookService;
    }

    public List<Loan> getLoansByMember(User member) {
        return loanRepository.findByMember(member);
    }

    public List<Loan> getAllActiveLoans() {
        return loanRepository.findByReturnDateIsNull();
    }

    public void borrowBook(Book book, User member) {
        // Update book availability
        book.setAvailableCopies(book.getAvailableCopies() - 1);
        if (book.getAvailableCopies() <= 0) {
            book.setAvailable(false);
        }
        bookService.saveBook(book);

        // Create new loan
        Loan loan = new Loan();
        loan.setBook(book);
        loan.setMember(member);
        loan.setBorrowDate(LocalDate.now());
        loan.setDueDate(LocalDate.now().plusDays(7));

        loanRepository.save(loan);
    }


    public void returnBook(int loanId) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Loan not found with id: " + loanId));

        loan.setReturnDate(LocalDate.now());

        // Calculate fine if overdue
        if (loan.getReturnDate().isAfter(loan.getDueDate())) {
            long daysLate = ChronoUnit.DAYS.between(loan.getDueDate(), loan.getReturnDate());
            loan.setFine(daysLate * DAILY_FINE);
        }

        // Update book availability
        Book book = loan.getBook();
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        if (book.getAvailableCopies() > 0) {
            book.setAvailable(true);
        }
        bookService.saveBook(book);

        loanRepository.save(loan);
    }
}