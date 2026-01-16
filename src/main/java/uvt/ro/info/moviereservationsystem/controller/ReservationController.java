package uvt.ro.info.moviereservationsystem.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import uvt.ro.info.moviereservationsystem.Movie;
import uvt.ro.info.moviereservationsystem.dto.ReservationDTO;
import uvt.ro.info.moviereservationsystem.repository.MovieRepository;
import uvt.ro.info.moviereservationsystem.service.ReservationService;

@Controller
public class ReservationController {

    private final ReservationService reservationService;
    private final MovieRepository movieRepository;

    public ReservationController(ReservationService reservationService, MovieRepository movieRepository) {
        this.reservationService = reservationService;
        this.movieRepository = movieRepository;
    }

    @GetMapping("/reserveticket/{id}")
    public String reserveticket(@PathVariable("id") Long movieId, Model model) {

        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Movie not found"));

    ReservationDTO dto = new ReservationDTO();
    dto.setMovie_id(movieId);

    model.addAttribute("reservation", dto);
    model.addAttribute("movie", movie);

        return "ticketreservation";
    }

    @PostMapping("/reserveticket")
    public String bookTicket(@ModelAttribute("reservation") ReservationDTO reservationDto) {
        reservationService.newReservation(reservationDto);
        return "redirect:/auth/mainpage?reserved=true";
    }

}
