package uvt.ro.info.moviereservationsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uvt.ro.info.moviereservationsystem.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    // Spring Data JPA will automatically generate the SQL for this!
    Optional<User> findByEmail(String email);
    // Check if an email already exists before registering
    Boolean existsByEmail(String email);
}