package az.portfolioapi.dao.repository;

import az.portfolioapi.dao.entity.RefreshTokenEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshTokenEntity, Long> {

    Optional<RefreshTokenEntity> findByToken(String token);

    @Query("SELECT rt FROM RefreshTokenEntity rt JOIN FETCH rt.user WHERE rt.token = :token")
    Optional<RefreshTokenEntity> findByTokenWithUser(String token);

    //Optional<RefreshTokenEntity> findByUser(UserEntity user);
    //int deleteByUser(UserEntity user);
}
