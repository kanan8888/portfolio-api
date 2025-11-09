package az.portfolioapi.service.impl;

import az.portfolioapi.enums.UserRole;
import az.portfolioapi.exception.custom.education.EducationNotFoundException;
import az.portfolioapi.exception.custom.portfolio.PortfolioNotFoundException;
import az.portfolioapi.dto.education.EducationRequest;
import az.portfolioapi.dto.education.EducationResponse;
import az.portfolioapi.dao.entity.EducationEntity;
import az.portfolioapi.mapper.EducationMapper;
import az.portfolioapi.dao.repository.EducationRepository;
import az.portfolioapi.dao.repository.PortfolioRepository;
import az.portfolioapi.service.EducationService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EducationServiceImpl implements EducationService {

    private final EducationRepository educationRepository;
    private final PortfolioRepository portfolioRepository;

    @Override
    public EducationResponse createEducation(Long userId, EducationRequest request) {
        var portfolioId = request.getPortfolioId();
        var portfolio = portfolioRepository.findByIdAndUser_Id(portfolioId, userId)
                .orElseThrow(()-> new PortfolioNotFoundException(portfolioId, userId));
        var education = EducationMapper.toEducationEntity(request, portfolio);
        return EducationMapper.toEducationResponse(
                educationRepository.save(education)
        );
    }

    @Override
    public EducationResponse updateEducation(Long educationId, Long userId, EducationRequest request) {
        var education = educationRepository.findByIdAndPortfolio_User_Id(educationId, userId)
                .orElseThrow(()-> new EducationNotFoundException(educationId));
        EducationMapper.updateEducationEntity(request, education);
        return EducationMapper.toEducationResponse(
                educationRepository.save(education)
        );
    }

    @Override
    public EducationResponse getEducationById(Long educationId, Long userId, UserRole role) {
        var education = getEducationByRole(educationId, userId, role);
        return EducationMapper.toEducationResponse(education);
    }

    @Override
    public Page<EducationResponse> getEducationsByPortfolioId(Long portfolioId, Long userId, UserRole role, Pageable pageable) {
        return role == UserRole.ADMIN
                ? educationRepository.findByPortfolio_Id(portfolioId, pageable)
                        .map(EducationMapper::toEducationResponse)
                : educationRepository.findByPortfolio_IdAndPortfolio_User_Id(portfolioId, userId, pageable)
                        .map(EducationMapper::toEducationResponse);
    }

    @Override
    public Page<EducationResponse> getEducationsByUserId(Long userId, Pageable pageable) {
        return educationRepository.findByPortfolio_User_Id(userId, pageable)
                .map(EducationMapper::toEducationResponse);
    }

    @Override
    public Page<EducationResponse> getAllEducations(Pageable pageable) {
        return educationRepository.findAll(pageable)
                .map(EducationMapper::toEducationResponse);
    }

    @Override
    public void deleteEducation(Long educationId, Long userId, UserRole role) {
        var education = getEducationByRole(educationId, userId, role);
        educationRepository.delete(education);
    }


    private EducationEntity getEducationByRole(Long educationId, Long userId, UserRole role) {
        return role == UserRole.ADMIN
                ? educationRepository.findById(educationId)
                        .orElseThrow(() -> new EducationNotFoundException(educationId))
                : educationRepository.findByIdAndPortfolio_User_Id(educationId, userId)
                        .orElseThrow(() -> new EducationNotFoundException(educationId, userId));
    }
}
