package uvt.ro.info.moviereservationsystem.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import uvt.ro.info.moviereservationsystem.User;
import uvt.ro.info.moviereservationsystem.dto.UserDTO;
import uvt.ro.info.moviereservationsystem.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // Constructor injection is the best practice
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User registerNewUser(UserDTO userDto) {
        // 1. Check if user already exists
        if (userRepository.existsByEmail(userDto.getEmail())) {
            throw new RuntimeException("Email already in use!");
        }

        // 2. Create a new User Entity
        User user = new User();
        user.setFirstName(userDto.getFirstName());
        user.setLastName(userDto.getLastName());
        user.setEmail(userDto.getEmail());

        // 3. ENCODE the password before saving
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));

        // 4. Assign a default role
        // Note: Spring Security hasRole('USER') checks for 'ROLE_USER' in the DB
        user.setRole("ROLE_USER");

        // 5. Save to MySQL
        return userRepository.save(user);
    }
}
