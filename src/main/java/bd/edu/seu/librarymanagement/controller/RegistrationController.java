package bd.edu.seu.librarymanagement.controller;

import bd.edu.seu.librarymanagement.model.User;
import bd.edu.seu.librarymanagement.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class RegistrationController {

    private final UserService userService;

    public RegistrationController(UserService userService) {
        this.userService = userService;
    }


    @GetMapping("/")
    public String showRegisterForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String processRegister(@ModelAttribute User user, Model model) {
        userService.saveUser(user);
        return "register";


//        if (userRepository.findByEmail(email) != null) {
//            model.addAttribute("error", "Email already registered!");
//            return "register";
//        }
//
//        User user = new User();
//        user.setName(name);
//        user.setEmail(email);
//        user.setPassword(password);
//        user.setMobile(mobile);
//        user.setAddress(address);
//        user.setRole(role.toUpperCase());
//
//        userService.saveUser(user);
//
//        model.addAttribute("success", "User registered successfully!");
//        return "register";
    }
}

