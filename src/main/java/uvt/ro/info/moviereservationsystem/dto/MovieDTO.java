package uvt.ro.info.moviereservationsystem.dto;

import lombok.Getter;
import lombok.Setter;
import org.antlr.v4.runtime.misc.NotNull;

@Getter
@Setter
public class MovieDTO {

    @NotNull
    private String title;

    @NotNull
    private String description;

    @NotNull
    private String genre;

    @NotNull
    private float duration;

    @NotNull
    private float rating;

    @NotNull
    private double ticketPrice;

}
