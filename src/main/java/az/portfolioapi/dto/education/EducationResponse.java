package az.portfolioapi.dto.education;

import az.portfolioapi.enums.DegreeLevel;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
public class EducationResponse {

    Long id;
    String institution;
    DegreeLevel degree;
    String description;
    LocalDate startDate;
    LocalDate endDate;
    Long portfolioId;
}
