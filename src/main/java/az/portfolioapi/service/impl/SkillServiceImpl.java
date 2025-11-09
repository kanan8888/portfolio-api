package az.portfolioapi.service.impl;

import az.portfolioapi.enums.UserRole;
import az.portfolioapi.exception.custom.portfolio.PortfolioNotFoundException;
import az.portfolioapi.exception.custom.skill.SkillNotFoundException;
import az.portfolioapi.dto.skill.SkillRequest;
import az.portfolioapi.dto.skill.SkillResponse;
import az.portfolioapi.dao.entity.SkillEntity;
import az.portfolioapi.mapper.SkillMapper;
import az.portfolioapi.dao.repository.PortfolioRepository;
import az.portfolioapi.dao.repository.SkillRepository;
import az.portfolioapi.service.SkillService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SkillServiceImpl implements SkillService {

    private final SkillRepository skillRepository;
    private final PortfolioRepository portfolioRepository;

    @Override
    public SkillResponse createSkill(Long userId, SkillRequest request) {
        var portfolioId = request.getPortfolioId();
        var portfolio = portfolioRepository.findByIdAndUser_Id(portfolioId, userId)
                .orElseThrow(()-> new PortfolioNotFoundException(portfolioId, userId));
        var skill = SkillMapper.toSkillEntity(request, portfolio);
        return SkillMapper.toSkillResponse(
                skillRepository.save(skill)
        );
    }

    @Override
    public SkillResponse updateSkill(Long skillId, Long userId, SkillRequest request) {
        var skill = skillRepository.findByIdAndPortfolio_User_Id(skillId, userId)
                .orElseThrow(()-> new SkillNotFoundException(skillId, userId));
        SkillMapper.updateSkillEntity(request, skill);
        return SkillMapper.toSkillResponse(
                skillRepository.save(skill)
        );
    }

    @Override
    public SkillResponse getSkillById(Long skillId, Long userId, UserRole role) {
        var skill = getSkillByRole(skillId, userId, role);
        return SkillMapper.toSkillResponse(skill);
    }

    @Override
    public Page<SkillResponse> getSkillsByPortfolioId(Long portfolioId, Long userId, UserRole role, Pageable pageable) {
        return role == UserRole.ADMIN
                ? skillRepository.findByPortfolio_Id(portfolioId, pageable)
                        .map(SkillMapper::toSkillResponse)
                : skillRepository.findByPortfolio_IdAndPortfolio_User_Id(portfolioId, userId, pageable)
                        .map(SkillMapper::toSkillResponse);
    }

    @Override
    public Page<SkillResponse> getSkillsByUserId(Long userId, Pageable pageable) {
        return skillRepository.findByPortfolio_User_Id(userId, pageable)
                .map(SkillMapper::toSkillResponse);
    }

    @Override
    public Page<SkillResponse> getAllSkills(Pageable pageable) {
        return skillRepository.findAll(pageable)
                .map(SkillMapper::toSkillResponse);
    }

    @Override
    public void deleteSkill(Long skillId, Long userId, UserRole role) {
        var skill = getSkillByRole(skillId, userId, role);
        skillRepository.delete(skill);
    }


    private SkillEntity getSkillByRole(Long skillId, Long userId, UserRole role) {
        return role == UserRole.ADMIN
                ? skillRepository.findById(skillId)
                        .orElseThrow(() -> new SkillNotFoundException(skillId))
                : skillRepository.findByIdAndPortfolio_User_Id(skillId, userId)
                        .orElseThrow(() -> new SkillNotFoundException(skillId, userId));
    }
}
