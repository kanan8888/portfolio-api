package az.portfolioapi.dto.user.request;

import az.portfolioapi.enums.DegreeLevel;
import az.portfolioapi.enums.UserRole;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserFilterRequest {
    String username;
    String firstName;
    String lastName;
    String email;
    UserRole role;
    String educationInstitution;
    DegreeLevel educationDegree;
    String experienceCompany;
    String experiencePosition;
    String skillName;
}
