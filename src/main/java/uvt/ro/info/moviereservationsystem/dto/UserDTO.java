package uvt.ro.info.moviereservationsystem.dto;

import lombok.Getter;
import lombok.Setter;
import org.antlr.v4.runtime.misc.NotNull;

@Getter
@Setter
public class UserDTO {
    @NotNull
    //@NotBlank
    private String firstName;

    @NotNull
    //@NotEmpty
    private String lastName;

    @NotNull
    //@NotEmpty
    private String password;
    private String matchingPassword;

    @NotNull
    //@NotEmpty
    private String email;

    // standard getters and setters
}