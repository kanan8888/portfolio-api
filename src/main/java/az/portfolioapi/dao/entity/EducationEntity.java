package az.portfolioapi.dao.entity;

import az.portfolioapi.dao.entity.common.BaseAuditableEntity;
import az.portfolioapi.enums.DegreeLevel;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldNameConstants;

import java.time.LocalDate;

@Entity
@Table(name = "educations")
@Getter
@Setter
@ToString(callSuper = true, exclude = "portfolio")
@FieldNameConstants
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EducationEntity extends BaseAuditableEntity {

    @Column(nullable = false, length = 200)
    private String institution;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DegreeLevel degree;

    @Column(length = 2000)
    private String description;

    @Column(nullable = false)
    private LocalDate startDate;

    private LocalDate endDate;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "portfolio_id", nullable = false)
    private PortfolioEntity portfolio;

    @Column(name = "portfolio_id", insertable = false, updatable = false)
    private Long portfolioId;
}
