package az.portfolioapi.mapper;

import az.portfolioapi.dto.skill.SkillRequest;
import az.portfolioapi.dto.skill.SkillResponse;
import az.portfolioapi.dao.entity.PortfolioEntity;
import az.portfolioapi.dao.entity.SkillEntity;
import lombok.experimental.UtilityClass;

@UtilityClass
public class SkillMapper {

    public static SkillResponse toSkillResponse(SkillEntity skill){
        return SkillResponse.builder()
                .id(skill.getId())
                .name(skill.getName())
                .skillLevel(skill.getSkillLevel())
                .portfolioId(skill.getPortfolioId())
                .build();
    }

    public static SkillEntity toSkillEntity(SkillRequest request, PortfolioEntity portfolio){
        return SkillEntity.builder()
                .name(request.getName())
                .skillLevel(request.getSkillLevel())
                .portfolio(portfolio)
                .build();
    }

    public static void updateSkillEntity(SkillRequest request, SkillEntity skill){
        skill.setName(request.getName());
        skill.setSkillLevel(request.getSkillLevel());
    }
}
