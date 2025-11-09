package az.portfolioapi.dto.project;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProjectResponse {

    Long id;
    String title;
    String description;
    String url;
//    LocalDateTime createdAt;
//    LocalDateTime updatedAt;
    Long portfolioId;
}
