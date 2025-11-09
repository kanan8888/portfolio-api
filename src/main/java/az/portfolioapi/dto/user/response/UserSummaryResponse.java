package az.portfolioapi.dto.user.response;

import az.portfolioapi.enums.UserRole;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserSummaryResponse {
    Long id;
    String username;
    String firstName;
    String lastName;
    String email;
    UserRole role;
}
