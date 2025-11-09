package az.portfolioapi.service.impl;

import az.portfolioapi.enums.UserRole;
import az.portfolioapi.exception.custom.portfolio.PortfolioNotFoundException;
import az.portfolioapi.exception.custom.project.ProjectNotFoundException;
import az.portfolioapi.dto.project.ProjectRequest;
import az.portfolioapi.dto.project.ProjectResponse;
import az.portfolioapi.dao.entity.ProjectEntity;
import az.portfolioapi.mapper.ProjectMapper;
import az.portfolioapi.dao.repository.PortfolioRepository;
import az.portfolioapi.dao.repository.ProjectRepository;
import az.portfolioapi.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final PortfolioRepository portfolioRepository;

    @Override
    public ProjectResponse createProject(Long userId, ProjectRequest request) {
        var portfolioId = request.getPortfolioId();
        var portfolio = portfolioRepository.findByIdAndUser_Id(portfolioId, userId)
                .orElseThrow(()-> new PortfolioNotFoundException(portfolioId, userId));
        var project = ProjectMapper.toProjectEntity(request, portfolio);
        return ProjectMapper.toProjectResponse(
                projectRepository.save(project)
        );
    }

    @Override
    public ProjectResponse updateProject(Long projectId, Long userId, ProjectRequest request) {
        var project = projectRepository.findByIdAndPortfolio_User_Id(projectId, userId)
                .orElseThrow(()-> new ProjectNotFoundException(projectId, userId));
        ProjectMapper.updateProjectEntity(request, project);
        return ProjectMapper.toProjectResponse(
                projectRepository.save(project)
        );
    }

    @Override
    public ProjectResponse getProjectById(Long projectId, Long userId, UserRole role) {
        var project = getProjectByRole(projectId, userId, role);
        return ProjectMapper.toProjectResponse(project);
    }

    @Override
    public Page<ProjectResponse> getProjectsByPortfolioId(Long portfolioId, Long userId, UserRole role, Pageable pageable) {
        return role == UserRole.ADMIN
                ? projectRepository.findByPortfolio_Id(portfolioId, pageable)
                        .map(ProjectMapper::toProjectResponse)
                : projectRepository.findByPortfolio_IdAndPortfolio_User_Id(portfolioId, userId, pageable)
                        .map(ProjectMapper::toProjectResponse);
    }

    @Override
    public Page<ProjectResponse> getProjectsByUserId(Long userId, Pageable pageable) {
        return projectRepository.findByPortfolio_User_Id(userId, pageable)
                .map(ProjectMapper::toProjectResponse);
    }

    @Override
    public Page<ProjectResponse> getAllProjects(Pageable pageable) {
        return projectRepository.findAll(pageable)
                .map(ProjectMapper::toProjectResponse);
    }

    @Override
    public void deleteProject(Long projectId, Long userId, UserRole role) {
        var project = getProjectByRole(projectId, userId, role);
        projectRepository.delete(project);
    }


    private ProjectEntity getProjectByRole(Long projectId, Long userId, UserRole role) {
        return role == UserRole.ADMIN
                ? projectRepository.findById(projectId)
                        .orElseThrow(() -> new ProjectNotFoundException(projectId))
                : projectRepository.findByIdAndPortfolio_User_Id(projectId, userId)
                        .orElseThrow(() -> new ProjectNotFoundException(projectId, userId));
    }
}
