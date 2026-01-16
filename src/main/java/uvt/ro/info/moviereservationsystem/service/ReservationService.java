package uvt.ro.info.moviereservationsystem.service;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import uvt.ro.info.moviereservationsystem.Movie;
import uvt.ro.info.moviereservationsystem.Reservation;
import uvt.ro.info.moviereservationsystem.User;
import uvt.ro.info.moviereservationsystem.dto.ReservationDTO;
import uvt.ro.info.moviereservationsystem.repository.MovieRepository;
import uvt.ro.info.moviereservationsystem.repository.ReservationRepository;
import uvt.ro.info.moviereservationsystem.repository.UserRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReservationService {

    private final ReservationRepository reservationrepository;
    private final UserRepository userrepository;
    private final MovieRepository movierepository;

    public ReservationService(ReservationRepository reservationrepository, UserRepository userrepository, MovieRepository movierepository) {
        this.reservationrepository = reservationrepository;
        this.userrepository = userrepository;
        this.movierepository = movierepository;
    }

    public Reservation newReservation(ReservationDTO reservationDTO) {

        //gets logged in user's email from spring security
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String email = ((UserDetails) principal).getUsername();

// 2. Find the User and Movie entities
        User user = userrepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Movie movie = movierepository.findById(reservationDTO.getMovie_id())
                .orElseThrow(() -> new RuntimeException("Movie not found"));

        // 3. Create and save the Reservation
        Reservation reservation = new Reservation();
        reservation.setUser(user);
        reservation.setMovie(movie);
        reservation.setNumberOfSeats(reservationDTO.getNumberOfSeats());
        reservation.setReservationTime(LocalDateTime.now());

        return reservationrepository.save(reservation);
    }

    public List<Reservation> getLoggedInUserReservations() {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String email = ((UserDetails)principal).getUsername();
        return reservationrepository.findByUserEmail(email);
    }

    public void deleteReservation(Long id) {
        reservationrepository.deleteById(id);
    }

}
