package az.portfolioapi.dto.user.response;

import az.portfolioapi.dto.portfolio.PortfolioSummaryResponse;
import az.portfolioapi.enums.UserRole;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserDetailResponse {
    Long id;
    String username;
    String firstName;
    String lastName;
    String email;
    UserRole role;
    List<PortfolioSummaryResponse> portfolios;
}

