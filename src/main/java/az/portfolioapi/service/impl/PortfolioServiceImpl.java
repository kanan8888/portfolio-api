package az.portfolioapi.service.impl;

import az.portfolioapi.dto.portfolio.PortfolioSummaryResponse;
import az.portfolioapi.enums.UserRole;
import az.portfolioapi.exception.custom.portfolio.PortfolioNotFoundException;
import az.portfolioapi.exception.custom.user.UserNotFoundException;
import az.portfolioapi.dto.portfolio.PortfolioRequest;
import az.portfolioapi.dto.portfolio.PortfolioDetailResponse;
import az.portfolioapi.dao.entity.PortfolioEntity;
import az.portfolioapi.mapper.PortfolioMapper;
import az.portfolioapi.dao.repository.PortfolioRepository;
import az.portfolioapi.dao.repository.UserRepository;
import az.portfolioapi.service.PortfolioService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PortfolioServiceImpl implements PortfolioService {

    private final PortfolioRepository portfolioRepository;
    private final UserRepository userRepository;

    @Override
    public PortfolioSummaryResponse createPortfolio(Long userId, PortfolioRequest request) {
        var user = userRepository.findById(userId)
                .orElseThrow(()-> new UserNotFoundException(userId));
        var portfolio = PortfolioMapper.toPortfolioEntity(request, user);
        return PortfolioMapper.toPortfolioSummaryResponse(
                portfolioRepository.save(portfolio)
        );
    }

    @Override
    public PortfolioSummaryResponse updatePortfolio(Long portfolioId, Long userId, PortfolioRequest request) {
        var portfolio = portfolioRepository.findByIdAndUser_Id(portfolioId, userId)
                .orElseThrow(()-> new PortfolioNotFoundException(portfolioId, userId));
        PortfolioMapper.updatePortfolioEntity(request, portfolio);
        return PortfolioMapper.toPortfolioSummaryResponse(
                portfolioRepository.save(portfolio)
        );
    }

    @Override
    public PortfolioDetailResponse getPortfolioById(Long portfolioId, Long userId, UserRole role) {
        var portfolio = getPortfolioByRole(portfolioId, userId, role, true);
        return PortfolioMapper.toPortfolioResponse(portfolio);
    }

    @Override
    public Page<PortfolioSummaryResponse> getPortfoliosByUserId(Long userId, Pageable pageable) {
        return portfolioRepository.findByUser_Id(userId, pageable)
                .map(PortfolioMapper::toPortfolioSummaryResponse);
    }

    @Override
    public Page<PortfolioSummaryResponse> getAllPortfolios(Pageable pageable) {
        return portfolioRepository.findAll(pageable)
                .map(PortfolioMapper::toPortfolioSummaryResponse);
    }

    @Override
    public void deletePortfolio(Long portfolioId, Long userId, UserRole role) {
        var portfolio = getPortfolioByRole(portfolioId, userId, role, false);
        portfolioRepository.delete(portfolio);
    }


    private PortfolioEntity getPortfolioByRole(Long portfolioId, Long userId, UserRole role, boolean includeRelations) {
        if (role == UserRole.ADMIN) {
            return includeRelations
                    ? portfolioRepository.findWithRelationsById(portfolioId)
                        .orElseThrow(() -> new PortfolioNotFoundException(portfolioId))
                    : portfolioRepository.findById(portfolioId)
                        .orElseThrow(() -> new PortfolioNotFoundException(portfolioId));
        } else {
            return includeRelations
                    ? portfolioRepository.findWithRelationsByIdAndUser_Id(portfolioId, userId)
                        .orElseThrow(() -> new PortfolioNotFoundException(portfolioId, userId))
                    : portfolioRepository.findByIdAndUser_Id(portfolioId, userId)
                        .orElseThrow(() -> new PortfolioNotFoundException(portfolioId, userId));
        }
    }
}
