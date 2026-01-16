package uvt.ro.info.moviereservationsystem.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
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

    @PostMapping("/profile/delete/{id}")
    public String deleteReservation(@PathVariable("id") Long id) {
        reservationService.deleteReservation(id);
        return "redirect:/profile?deleted=true";
    }

}
