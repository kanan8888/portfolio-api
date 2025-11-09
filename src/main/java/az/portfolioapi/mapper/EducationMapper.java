package az.portfolioapi.mapper;

import az.portfolioapi.dto.education.EducationRequest;
import az.portfolioapi.dto.education.EducationResponse;
import az.portfolioapi.dao.entity.EducationEntity;
import az.portfolioapi.dao.entity.PortfolioEntity;
import lombok.experimental.UtilityClass;

@UtilityClass
public class EducationMapper {

    public static EducationResponse toEducationResponse(EducationEntity education){
        return EducationResponse.builder()
                .id(education.getId())
                .institution(education.getInstitution())
                .degree(education.getDegree())
                .description(education.getDescription())
                .startDate(education.getStartDate())
                .endDate(education.getEndDate())
                .portfolioId(education.getPortfolioId())
                .build();
    }

    public static EducationEntity toEducationEntity(EducationRequest request, PortfolioEntity portfolio){
        return EducationEntity.builder()
                .institution(request.getInstitution())
                .degree(request.getDegree())
                .description(request.getDescription())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .portfolio(portfolio)
                .build();
    }

    public static void updateEducationEntity(EducationRequest request, EducationEntity education){
        education.setInstitution(request.getInstitution());
        education.setDegree(request.getDegree());
        education.setDescription(request.getDescription());
        education.setStartDate(request.getStartDate());
        education.setEndDate(request.getEndDate());
    }
}
