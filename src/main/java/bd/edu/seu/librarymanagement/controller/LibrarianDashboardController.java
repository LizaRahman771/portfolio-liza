package bd.edu.seu.librarymanagement.controller;

import bd.edu.seu.librarymanagement.model.Book;
import bd.edu.seu.librarymanagement.service.BookService;
import bd.edu.seu.librarymanagement.service.LoanService;
import bd.edu.seu.librarymanagement.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
//@RequestMapping("/librarian-dashboard")
public class LibrarianDashboardController {
    private final BookService bookService;
    private final UserService userService;
    private final LoanService loanService;

    public LibrarianDashboardController(BookService bookService,
                                        UserService userService,
                                        LoanService loanService) {
        this.bookService = bookService;
        this.userService = userService;
        this.loanService = loanService;
    }

    @GetMapping("/librarian-dashboard")
    public String dashboard(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        model.addAttribute("members", userService.getAllMembers());
        model.addAttribute("loans", loanService.getAllActiveLoans());
        return "librarian-dashboard";
    }


}
