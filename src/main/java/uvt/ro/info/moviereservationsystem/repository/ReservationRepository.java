package uvt.ro.info.moviereservationsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uvt.ro.info.moviereservationsystem.Reservation;

import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    // You can add this now to easily find a user's specific bookings later
    List<Reservation> findByUserEmail(String email);
}
