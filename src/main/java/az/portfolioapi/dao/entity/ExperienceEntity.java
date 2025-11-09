package az.portfolioapi.dao.entity;

import az.portfolioapi.dao.entity.common.BaseAuditableEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldNameConstants;

import java.time.LocalDate;

@Entity
@Table(name = "experiences")
@Getter
@Setter
@ToString(callSuper = true, exclude = "portfolio")
@FieldNameConstants
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExperienceEntity extends BaseAuditableEntity {

    @Column(nullable = false, length = 200)
    private String company;

    @Column(nullable = false, length = 200)
    private String position;

    @Column(nullable = false)
    private LocalDate startDate;

    private LocalDate endDate;

    @Column(length = 2000)
    private String description;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "portfolio_id", nullable = false)
    private PortfolioEntity portfolio;

    @Column(name = "portfolio_id", insertable = false, updatable = false)
    private Long portfolioId;
}
