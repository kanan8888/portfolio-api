package az.portfolioapi.dao.entity;

import az.portfolioapi.dao.entity.common.BaseAuditableEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "projects")
@Getter
@Setter
@ToString(callSuper = true, exclude = "portfolio")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProjectEntity extends BaseAuditableEntity {

    @Column(nullable = false, length = 200)
    private String title;

    @Column(length = 2000)
    private String description;

    @Column(length = 2000)
    private String url;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "portfolio_id", nullable = false)
    private PortfolioEntity portfolio;

    @Column(name = "portfolio_id", insertable = false, updatable = false)
    private Long portfolioId;
}
