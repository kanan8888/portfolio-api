package az.portfolioapi.dto.experience;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ExperienceResponse {

    Long id;
    String company;
    String position;
    LocalDate startDate;
    LocalDate endDate;
    String description;
    Long portfolioId;
}
