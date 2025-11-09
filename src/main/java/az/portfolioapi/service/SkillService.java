package az.portfolioapi.service;

import az.portfolioapi.dto.skill.SkillRequest;
import az.portfolioapi.dto.skill.SkillResponse;
import az.portfolioapi.enums.UserRole;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface SkillService {

    SkillResponse createSkill(Long userId, SkillRequest request);
    SkillResponse updateSkill(Long skillId, Long userId, SkillRequest request);
    SkillResponse getSkillById(Long skillId, Long userId, UserRole role);
    Page<SkillResponse> getSkillsByPortfolioId(Long portfolioId, Long userId, UserRole role, Pageable pageable);
    Page<SkillResponse> getSkillsByUserId(Long userId, Pageable pageable);
    Page<SkillResponse> getAllSkills(Pageable pageable);
    void deleteSkill(Long skillId, Long userId, UserRole role);
}
