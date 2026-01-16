package uvt.ro.info.moviereservationsystem.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import uvt.ro.info.moviereservationsystem.service.ReservationService;

@Controller
public class ProfileController {

    private final ReservationService reservationService;

    public ProfileController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping("/profile")
    public String showProfile(Model model) {
        model.addAttribute("reservations", reservationService.getLoggedInUserReservations());
        return "profile";
    }

}
