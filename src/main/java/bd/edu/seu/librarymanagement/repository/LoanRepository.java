package bd.edu.seu.librarymanagement.repository;

import bd.edu.seu.librarymanagement.model.Loan;
import bd.edu.seu.librarymanagement.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LoanRepository extends JpaRepository<Loan, Integer> {
    List<Loan> findByMember(User member);

    List<Loan> findByReturnDateIsNull();
}
