package az.portfolioapi.service;

import az.portfolioapi.dto.portfolio.PortfolioRequest;
import az.portfolioapi.dto.portfolio.PortfolioDetailResponse;
import az.portfolioapi.dto.portfolio.PortfolioSummaryResponse;
import az.portfolioapi.enums.UserRole;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PortfolioService {

    PortfolioSummaryResponse createPortfolio(Long userId, PortfolioRequest request);
    PortfolioSummaryResponse updatePortfolio(Long portfolioId, Long userId, PortfolioRequest request);
    PortfolioDetailResponse getPortfolioById(Long portfolioId, Long userId, UserRole role);
    Page<PortfolioSummaryResponse> getPortfoliosByUserId(Long userId, Pageable pageable);
    Page<PortfolioSummaryResponse> getAllPortfolios(Pageable pageable);
    void deletePortfolio(Long portfolioId, Long userId, UserRole role);
}
