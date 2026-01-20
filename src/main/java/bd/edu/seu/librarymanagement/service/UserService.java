package bd.edu.seu.librarymanagement.service;

import bd.edu.seu.librarymanagement.model.User;
import bd.edu.seu.librarymanagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // 🔐 Authenticate user by email and password
    public User authenticateUser(String email, String password) {
        User user = userRepository.findByEmail(email);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    // ✅ Save user during registration
    public void saveUser(User user) {
        userRepository.save(user);
    }

    // Get all members (ROLE_MEMBER)
    public List<User> getAllMembers() {
        return userRepository.findByRole("MEMBER");
    }

    // Check if email exists
    public boolean isEmailAlreadyRegistered(String email) {
        return userRepository.findByEmail(email) != null;
    }

    // Get user by ID
    public User getUserById(int id) {
        return userRepository.findById(id).orElse(null);
    }

    // Count active members (ROLE_MEMBER)
    public long getActiveMembersCount() {
        return userRepository.countByRole("MEMBER");
    }

    // Get all librarians (ROLE_LIBRARIAN)
    public List<User> getAllLibrarians() {
        return userRepository.findByRole("LIBRARIAN");
    }
}