package bd.edu.seu.librarymanagement.controller;

import bd.edu.seu.librarymanagement.model.Book;
import bd.edu.seu.librarymanagement.model.User;
import bd.edu.seu.librarymanagement.service.BookService;
import bd.edu.seu.librarymanagement.service.LoanService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
//@RequestMapping("/member-dashboard")
public class MemberDashboardController {
    private final BookService bookService;
    private final LoanService loanService;

    public MemberDashboardController(BookService bookService,
                                     LoanService loanService) {
        this.bookService = bookService;
        this.loanService = loanService;
    }

    @GetMapping("/member-dashboard")
    public String dashboard(Model model, HttpSession session) {
        User member = (User) session.getAttribute("user");
        if (member == null) {
            return "redirect:/login";
        }
        // Debug logs
        System.out.println("Available books count: " + bookService.getAvailableBooks().size());
        System.out.println("User loans count: " + loanService.getLoansByMember(member).size());
        model.addAttribute("user", member);
        model.addAttribute("books", bookService.getAvailableBooks());
        model.addAttribute("loans", loanService.getLoansByMember(member));
        return "member-dashboard";
    }

    @PostMapping("/borrow/{bookId}")
    public String borrowBook(@PathVariable int bookId,
                             HttpSession session) {
        User member = (User) session.getAttribute("user");
        if (member == null) {
            return "redirect:/login";
        }

        Book book = bookService.getBookById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid book ID: " + bookId));

        loanService.borrowBook(book, member);
        return "redirect:/member-dashboard";
    }

    @PostMapping("/return/{loanId}")
    public String returnBook(@PathVariable int loanId,
                             HttpSession session) {
        User member = (User) session.getAttribute("user");
        loanService.returnBook(loanId);
        return "redirect:/member-dashboard";
    }
}