package az.portfolioapi.service.impl;

import az.portfolioapi.enums.UserRole;
import az.portfolioapi.exception.custom.experience.ExperienceNotFoundException;
import az.portfolioapi.exception.custom.portfolio.PortfolioNotFoundException;
import az.portfolioapi.dto.experience.ExperienceRequest;
import az.portfolioapi.dto.experience.ExperienceResponse;
import az.portfolioapi.dao.entity.ExperienceEntity;
import az.portfolioapi.mapper.ExperienceMapper;
import az.portfolioapi.dao.repository.ExperienceRepository;
import az.portfolioapi.dao.repository.PortfolioRepository;
import az.portfolioapi.service.ExperienceService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ExperienceServiceImpl implements ExperienceService {

    private final ExperienceRepository experienceRepository;
    private final PortfolioRepository portfolioRepository;

    @Override
    public ExperienceResponse createExperience(Long userId, ExperienceRequest request) {
        var portfolioId = request.getPortfolioId();
        var portfolio = portfolioRepository.findByIdAndUser_Id(portfolioId, userId)
                .orElseThrow(()-> new PortfolioNotFoundException(portfolioId, userId));
        var experience = ExperienceMapper.toExperienceEntity(request, portfolio);
        return ExperienceMapper.toExperienceResponse(
            experienceRepository.save(experience)
        );
    }

    @Override
    public ExperienceResponse updateExperience(Long experienceId, Long userId, ExperienceRequest request) {
        var experience = experienceRepository.findByIdAndPortfolio_User_Id(experienceId, userId)
                .orElseThrow(()-> new ExperienceNotFoundException(experienceId, userId));
        ExperienceMapper.updateExperienceEntity(request, experience);
        return ExperienceMapper.toExperienceResponse(
                experienceRepository.save(experience)
        );
    }

    @Override
    public ExperienceResponse getExperienceById(Long experienceId, Long userId, UserRole role) {
        var experience = getExperienceByRole(experienceId, userId, role);
        return ExperienceMapper.toExperienceResponse(experience);
    }

    @Override/**/
    public Page<ExperienceResponse> getExperiencesByPortfolioId(Long portfolioId, Long userId, UserRole role, Pageable pageable) {
        return role == UserRole.ADMIN
                ? experienceRepository.findByPortfolio_Id(portfolioId, pageable)
                        .map(ExperienceMapper::toExperienceResponse)
                : experienceRepository.findByPortfolio_IdAndPortfolio_User_Id(portfolioId, userId, pageable)
                        .map(ExperienceMapper::toExperienceResponse);
    }

    @Override
    public Page<ExperienceResponse> getExperiencesByUserId(Long userId, Pageable pageable) {
        return experienceRepository.findByPortfolio_User_Id(userId, pageable)
                .map(ExperienceMapper::toExperienceResponse);
    }

    @Override
    public Page<ExperienceResponse> getAllExperiences(Pageable pageable) {
        return experienceRepository.findAll(pageable)
                .map(ExperienceMapper::toExperienceResponse);
    }

    @Override
    public void deleteExperience(Long experienceId, Long userId, UserRole role) {
        var experience = getExperienceByRole(experienceId, userId, role);
        experienceRepository.delete(experience);
    }


    private ExperienceEntity getExperienceByRole(Long experienceId, Long userId, UserRole role) {
        return role == UserRole.ADMIN
                ? experienceRepository.findById(experienceId)
                        .orElseThrow(() -> new ExperienceNotFoundException(experienceId))
                : experienceRepository.findByIdAndPortfolio_User_Id(experienceId, userId)
                        .orElseThrow(() -> new ExperienceNotFoundException(experienceId, userId));
    }
}
