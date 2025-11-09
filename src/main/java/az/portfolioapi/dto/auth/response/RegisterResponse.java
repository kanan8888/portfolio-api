package az.portfolioapi.dto.auth.response;

import az.portfolioapi.enums.UserRole;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
public class RegisterResponse {

    Long id;
    String firstName;
    String lastName;
    String username;
    String email;
    UserRole role;
}
