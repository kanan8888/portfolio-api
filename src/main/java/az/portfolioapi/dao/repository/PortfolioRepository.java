package az.portfolioapi.dao.repository;

import az.portfolioapi.dao.entity.PortfolioEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PortfolioRepository extends JpaRepository<PortfolioEntity, Long> {

    @EntityGraph(attributePaths = {"educations", "experiences", "projects", "skills"})
    Optional<PortfolioEntity> findWithRelationsByIdAndUser_Id(Long portfolioId, Long userId);

    @EntityGraph(attributePaths = {"educations", "experiences", "projects", "skills"})
    Optional<PortfolioEntity> findWithRelationsById(Long portfolioId);

    Optional<PortfolioEntity> findByIdAndUser_Id(Long portfolioId, Long userId);

    Page<PortfolioEntity> findByUser_Id(Long userId, Pageable pageable);
}
