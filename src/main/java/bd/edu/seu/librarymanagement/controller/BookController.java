package bd.edu.seu.librarymanagement.controller;

import bd.edu.seu.librarymanagement.model.Book;
import bd.edu.seu.librarymanagement.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.PrivateKey;

@Controller
//@RequestMapping("/books")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }


    @GetMapping("/books")
    public String showAddForm(Model model) {
        model.addAttribute("book", new Book());
        return "books";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model) {
        model.addAttribute("book", bookService.getBookById(id).orElseThrow());
        model.addAttribute("editingBook", true);
        return "books";
    }

    @PostMapping("books")
    public String saveBook(@ModelAttribute Book book) {
        bookService.saveBook(book);
        return "redirect:/librarian-dashboard";
    }

    @PostMapping("/delete/{id}")
    public String deleteBook(@PathVariable int id) {
        bookService.deleteBook(id);
        return "redirect:/librarian-dashboard";
    }


}
