package az.portfolioapi.dto.portfolio;

import az.portfolioapi.dto.education.EducationResponse;
import az.portfolioapi.dto.experience.ExperienceResponse;
import az.portfolioapi.dto.project.ProjectResponse;
import az.portfolioapi.dto.skill.SkillResponse;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PortfolioDetailResponse {

    Long id;
    Long userId;
    String title;
    String description;
    List<EducationResponse> educations;
    List<ExperienceResponse> experiences;
    List<ProjectResponse> projects;
    List<SkillResponse> skills;
}
