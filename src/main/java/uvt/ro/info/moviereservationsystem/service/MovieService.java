package uvt.ro.info.moviereservationsystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uvt.ro.info.moviereservationsystem.Movie;
import uvt.ro.info.moviereservationsystem.dto.MovieDTO;
import uvt.ro.info.moviereservationsystem.repository.MovieRepository;
import uvt.ro.info.moviereservationsystem.repository.UserRepository;

import java.util.List;

@Service
public class MovieService {

    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public Movie newMovie(MovieDTO movieDto) {

        Movie movie = new Movie();
        movie.setTitle(movieDto.getTitle());
        movie.setDescription(movieDto.getDescription());
        movie.setGenre(movieDto.getGenre());
        movie.setRating(movieDto.getRating());
        movie.setDuration(movieDto.getDuration());
        movie.setTicketPrice(movieDto.getTicketPrice());

        return movieRepository.save(movie);

    }

    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

}
