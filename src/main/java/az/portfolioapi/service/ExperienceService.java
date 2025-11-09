package az.portfolioapi.service;

import az.portfolioapi.dto.experience.ExperienceRequest;
import az.portfolioapi.dto.experience.ExperienceResponse;
import az.portfolioapi.enums.UserRole;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ExperienceService {

    ExperienceResponse createExperience(Long userId, ExperienceRequest request);
    ExperienceResponse updateExperience(Long experienceId, Long userId, ExperienceRequest request);
    ExperienceResponse getExperienceById(Long experienceId, Long userId, UserRole role);
    Page<ExperienceResponse> getExperiencesByPortfolioId(Long portfolioId, Long userId, UserRole role, Pageable pageable);
    Page<ExperienceResponse> getExperiencesByUserId(Long userId, Pageable pageable);
    Page<ExperienceResponse> getAllExperiences(Pageable pageable);
    void deleteExperience(Long experienceId, Long userId, UserRole role);
}
