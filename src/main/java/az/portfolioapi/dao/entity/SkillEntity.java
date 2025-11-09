package az.portfolioapi.dao.entity;

import az.portfolioapi.dao.entity.common.BaseAuditableEntity;
import az.portfolioapi.enums.SkillLevel;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldNameConstants;

@Entity
@Table(name = "skills")
@Getter
@Setter
@ToString(callSuper = true, exclude = "portfolio")
@FieldNameConstants
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SkillEntity extends BaseAuditableEntity {

    @Column(nullable = false, length = 100)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SkillLevel skillLevel;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "portfolio_id", nullable = false)
    private PortfolioEntity portfolio;

    @Column(name = "portfolio_id", insertable = false, updatable = false)
    private Long portfolioId;
}
