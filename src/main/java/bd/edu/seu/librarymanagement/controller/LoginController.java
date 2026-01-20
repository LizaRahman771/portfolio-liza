package bd.edu.seu.librarymanagement.controller;

import bd.edu.seu.librarymanagement.model.User;
import bd.edu.seu.librarymanagement.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {
    @Autowired
    private UserService userService;

    @GetMapping("/login")
    public String showLoginPage() {

        return "login";
    }

    @PostMapping("/login")
    public String processLogin(@RequestParam String email,
                               @RequestParam String password,
                               HttpSession session,
                               Model model) {
        User user = userService.authenticateUser(email, password);

        if (user != null) {
            session.setAttribute("user", user);

            // Use exact role strings with ROLE_ prefix
            if (user.getRole().equals("LIBRARIAN")) {
                return "redirect:/librarian-dashboard";
            } else if (user.getRole().equals("MEMBER")) {
                return "redirect:/member-dashboard";
            }
        }

        model.addAttribute("error", "Invalid email or password");
        return "login";
    }
}
