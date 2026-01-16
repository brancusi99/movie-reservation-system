package uvt.ro.info.moviereservationsystem.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import uvt.ro.info.moviereservationsystem.Movie;
import uvt.ro.info.moviereservationsystem.dto.MovieDTO;
import uvt.ro.info.moviereservationsystem.service.MovieService;

@Controller
@RequestMapping("/admin")
public class AdminController {
    private final MovieService movieService;
    public AdminController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping("/addmovie")
    public String addMovieForm(Model model){
        model.addAttribute("movie", new MovieDTO());
        return "addmovie";
    }

    @PostMapping("/addmovie")
    public String addMovie(@ModelAttribute("movie") MovieDTO movieDto){
        movieService.newMovie(movieDto);
        return "redirect:/auth/mainpage?movieAdded";
    }

}
