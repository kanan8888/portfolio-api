package az.portfolioapi.mapper;

import az.portfolioapi.dto.experience.ExperienceRequest;
import az.portfolioapi.dto.experience.ExperienceResponse;
import az.portfolioapi.dao.entity.ExperienceEntity;
import az.portfolioapi.dao.entity.PortfolioEntity;
import lombok.experimental.UtilityClass;

@UtilityClass
public class ExperienceMapper {

    public static ExperienceResponse toExperienceResponse(ExperienceEntity experience){
        return ExperienceResponse.builder()
                .id(experience.getId())
                .company(experience.getCompany())
                .position(experience.getPosition())
                .startDate(experience.getStartDate())
                .endDate(experience.getEndDate())
                .description(experience.getDescription())
                .portfolioId(experience.getPortfolioId())
                .build();
    }

    public static ExperienceEntity toExperienceEntity(ExperienceRequest request, PortfolioEntity portfolio){
        return ExperienceEntity.builder()
                .company(request.getCompany())
                .position(request.getPosition())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .description(request.getDescription())
                .portfolio(portfolio)
                .build();
    }

    public static void updateExperienceEntity(ExperienceRequest request, ExperienceEntity experience){
        experience.setCompany(request.getCompany());
        experience.setPosition(request.getPosition());
        experience.setStartDate(request.getStartDate());
        experience.setEndDate(request.getEndDate());
        experience.setDescription(request.getDescription());
    }
}
