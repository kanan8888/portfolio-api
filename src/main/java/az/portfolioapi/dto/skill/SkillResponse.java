package az.portfolioapi.dto.skill;

import az.portfolioapi.enums.SkillLevel;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class SkillResponse {

    Long id;
    String name;
    SkillLevel skillLevel;
    Long portfolioId;
}
