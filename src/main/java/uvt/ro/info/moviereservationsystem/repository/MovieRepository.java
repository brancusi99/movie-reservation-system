package uvt.ro.info.moviereservationsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uvt.ro.info.moviereservationsystem.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}
