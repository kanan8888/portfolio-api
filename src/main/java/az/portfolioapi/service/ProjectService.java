package az.portfolioapi.service;

import az.portfolioapi.dto.project.ProjectRequest;
import az.portfolioapi.dto.project.ProjectResponse;
import az.portfolioapi.enums.UserRole;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProjectService {

    ProjectResponse createProject(Long userId, ProjectRequest request);
    ProjectResponse updateProject(Long projectId, Long userId, ProjectRequest request);
    ProjectResponse getProjectById(Long projectId, Long userId, UserRole role);
    Page<ProjectResponse> getProjectsByPortfolioId(Long portfolioId, Long userId, UserRole role, Pageable pageable);
    Page<ProjectResponse> getProjectsByUserId(Long userId, Pageable pageable);
    Page<ProjectResponse> getAllProjects(Pageable pageable);
    void deleteProject(Long projectId, Long userId, UserRole role);
}
