package az.portfolioapi.specification;

import az.portfolioapi.dao.entity.*;
import az.portfolioapi.dto.user.request.UserFilterRequest;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

public class UserSpecification {

    public static Specification<UserEntity> filter(UserFilterRequest request) {
        return (root, query, cb) -> {

            query.distinct(true);


            List<Predicate> predicates = new ArrayList<>();


            if (StringUtils.hasText(request.getUsername())) {
                predicates.add(
                        cb.like(cb.lower(root.get(UserEntity.Fields.username)), "%" + request.getUsername().toLowerCase() + "%"));
            }

            if (StringUtils.hasText(request.getFirstName())) {
                predicates.add(cb.like(cb.lower(root.get(UserEntity.Fields.firstName)), "%" + request.getFirstName().toLowerCase() + "%"));
            }

            if (StringUtils.hasText(request.getLastName())) {
                predicates.add(cb.like(cb.lower(root.get(UserEntity.Fields.lastName)), "%" + request.getLastName().toLowerCase() + "%"));
            }

            if (StringUtils.hasText(request.getEmail())) {
                predicates.add(cb.like(cb.lower(root.get(UserEntity.Fields.email)), "%" + request.getEmail().toLowerCase() + "%"));
            }

            if (request.getRole() != null) {
                predicates.add(cb.equal(root.get(UserEntity.Fields.role), request.getRole()));
            }


            // Portfolio JOIN
            Join<UserEntity, PortfolioEntity> portfolioJoin = root.join(UserEntity.Fields.portfolios, JoinType.LEFT);


            // Education
            if (StringUtils.hasText(request.getEducationInstitution()) || request.getEducationDegree() != null) {
                Join<PortfolioEntity, EducationEntity> educationJoin = portfolioJoin.join(PortfolioEntity.Fields.educations, JoinType.LEFT);

                if (StringUtils.hasText(request.getEducationInstitution())) {
                    predicates.add(cb.like(cb.lower(educationJoin.get(EducationEntity.Fields.institution)),
                            "%" + request.getEducationInstitution().toLowerCase() + "%"));
                }

                if (request.getEducationDegree() != null) {
                    predicates.add(cb.equal(educationJoin.get(EducationEntity.Fields.degree), request.getEducationDegree()));
                }
            }

            // Experience
            if (StringUtils.hasText(request.getExperienceCompany()) || StringUtils.hasText(request.getExperiencePosition())) {
                Join<PortfolioEntity, ExperienceEntity> experienceJoin = portfolioJoin.join(PortfolioEntity.Fields.experiences, JoinType.LEFT);

                if (StringUtils.hasText(request.getExperienceCompany())) {
                    predicates.add(cb.like(cb.lower(experienceJoin.get(ExperienceEntity.Fields.company)),
                            "%" + request.getExperienceCompany().toLowerCase() + "%"));
                }

                if (StringUtils.hasText(request.getExperiencePosition())) {
                    predicates.add(cb.like(cb.lower(experienceJoin.get(ExperienceEntity.Fields.position)),
                            "%" + request.getExperiencePosition().toLowerCase() + "%"));
                }
            }

            // Skill
            if (StringUtils.hasText(request.getSkillName())) {
                Join<PortfolioEntity, SkillEntity> skillJoin = portfolioJoin.join(PortfolioEntity.Fields.skills, JoinType.LEFT);
                predicates.add(cb.like(cb.lower(skillJoin.get(SkillEntity.Fields.name)), "%" + request.getSkillName().toLowerCase() + "%"));
            }


            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
