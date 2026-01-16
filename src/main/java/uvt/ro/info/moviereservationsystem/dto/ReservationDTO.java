package uvt.ro.info.moviereservationsystem.dto;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.antlr.v4.runtime.misc.NotNull;
import uvt.ro.info.moviereservationsystem.Movie;
import uvt.ro.info.moviereservationsystem.User;

import java.time.LocalDateTime;

@Getter
@Setter
public class ReservationDTO {

    @NotNull
    private long movie_id;

    @NotNull
    private int numberOfSeats;

}
