package az.portfolioapi.dto.portfolio;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PortfolioSummaryResponse {
    Long id;
    Long userId;
    String title;
    String description;
}
