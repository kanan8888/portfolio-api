package az.portfolioapi.mapper;

import az.portfolioapi.dto.portfolio.PortfolioRequest;
import az.portfolioapi.dto.portfolio.PortfolioDetailResponse;
import az.portfolioapi.dao.entity.PortfolioEntity;
import az.portfolioapi.dao.entity.UserEntity;
import az.portfolioapi.dto.portfolio.PortfolioSummaryResponse;
import lombok.experimental.UtilityClass;

@UtilityClass
public class PortfolioMapper {

    public static PortfolioDetailResponse toPortfolioResponse(PortfolioEntity portfolio){
        return PortfolioDetailResponse.builder()
                .id(portfolio.getId())
                .userId(portfolio.getUserId())
                .title(portfolio.getTitle())
                .description(portfolio.getDescription())
                .educations(portfolio.getEducations().stream().map(EducationMapper::toEducationResponse).toList())
                .experiences(portfolio.getExperiences().stream().map(ExperienceMapper::toExperienceResponse).toList())
                .projects(portfolio.getProjects().stream().map(ProjectMapper::toProjectResponse).toList())
                .skills(portfolio.getSkills().stream().map(SkillMapper::toSkillResponse).toList())
                .build();
    }

    public static PortfolioSummaryResponse toPortfolioSummaryResponse(PortfolioEntity portfolio){
        return PortfolioSummaryResponse.builder()
                .id(portfolio.getId())
                .userId(portfolio.getUserId())
                .title(portfolio.getTitle())
                .description(portfolio.getDescription())
                .build();
    }
    
    public static PortfolioEntity toPortfolioEntity(PortfolioRequest request, UserEntity user){
        return PortfolioEntity.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .user(user)
                .build();
    }

    public static void updatePortfolioEntity(PortfolioRequest request, PortfolioEntity portfolio){
        portfolio.setTitle(request.getTitle());
        portfolio.setDescription(request.getDescription());
    }
}
