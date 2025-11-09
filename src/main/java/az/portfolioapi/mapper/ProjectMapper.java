package az.portfolioapi.mapper;

import az.portfolioapi.dto.project.ProjectRequest;
import az.portfolioapi.dto.project.ProjectResponse;
import az.portfolioapi.dao.entity.PortfolioEntity;
import az.portfolioapi.dao.entity.ProjectEntity;
import lombok.experimental.UtilityClass;

@UtilityClass
public class ProjectMapper {

    public static ProjectResponse toProjectResponse(ProjectEntity project){
        return ProjectResponse.builder()
                .id(project.getId())
                .title(project.getTitle())
                .description(project.getDescription())
                .url(project.getUrl())
                .portfolioId(project.getPortfolioId())
                .build();
    }

    public static ProjectEntity toProjectEntity(ProjectRequest request, PortfolioEntity portfolio){
        return ProjectEntity.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .url(request.getUrl())
                .portfolio(portfolio)
                .build();
    }

    public static void updateProjectEntity(ProjectRequest request, ProjectEntity project){
        project.setTitle(request.getTitle());
        project.setDescription(request.getDescription());
        project.setUrl(request.getUrl());
    }
}
