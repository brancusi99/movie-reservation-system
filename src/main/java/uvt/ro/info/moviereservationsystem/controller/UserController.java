package uvt.ro.info.moviereservationsystem.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import uvt.ro.info.moviereservationsystem.Movie;
import uvt.ro.info.moviereservationsystem.dto.UserDTO;
import uvt.ro.info.moviereservationsystem.service.MovieService;
import uvt.ro.info.moviereservationsystem.service.UserService;

import java.util.List;

@Controller
@RequestMapping("/auth")
public class UserController {

    private final UserService userService;
    private final MovieService movieService;

    public UserController(UserService userService, MovieService movieService) {
        this.userService = userService;
        this.movieService = movieService;
    }

    @GetMapping("/welcome")
    //@ResponseBody
    public String welcome(){
        //return("welcome to a dangerous treacherous terrifying endpoint");
        return "index";
    }

    @GetMapping("/mainpage")
    public String mainpage(Model model){
        List<Movie> movies = movieService.getAllMovies();

        // Pass the list to the Thymeleaf template
        model.addAttribute("movies", movies);
        return "mainpage";
    }

    @GetMapping("/login")
    public String login(){
        return "login";
    }

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new UserDTO());
        return "register";
    }

    @PostMapping("/register")
    public String registerUserAccount(@ModelAttribute("user") UserDTO userDto) {
        try {
            // Call the service logic we implemented earlier
            userService.registerNewUser(userDto);

            // If successful, send them to the login page with a success flag
            return "redirect:/auth/login?success";
        } catch (RuntimeException e) {
            // If email exists or something goes wrong, stay on register page
            return "redirect:/auth/register?error=" + e.getMessage();
        }
    }

    @GetMapping("/user/userProfile")
    @ResponseBody
    @PreAuthorize("hasRole('USER')")
    public String userProfile(){
        return("welcome to USER profile");
    }

    @GetMapping("/admin/adminProfile")
    @ResponseBody
    @PreAuthorize("hasRole('ADMIN')")
    public String adminProfile(){
        return("welcome to ADMIN profile");
    }

}
