package az.portfolioapi.dao.entity;

import az.portfolioapi.dao.entity.common.BaseAuditableEntity;
import az.portfolioapi.enums.UserRole;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldNameConstants;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
@Getter
@Setter
@ToString(callSuper = true, exclude = {"password","portfolios"})
@FieldNameConstants
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserEntity extends BaseAuditableEntity {

    @Column(nullable = false, length = 100)
    String firstName;

    @Column(nullable = false, length = 100)
    String lastName;

    @Column(nullable = false, unique = true, length = 50)
    private String username;

    @Column(nullable = false, unique = true, length = 254)
    private String email;

    @Column(nullable = false, length = 60) /**/
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserRole role = UserRole.MEMBER;


    @JsonIgnore
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<PortfolioEntity> portfolios = new ArrayList<>();
}


/*
        public class UserEntity {

            @Column(nullable = false)
            private boolean enabled = true;   ?
        }

     @CreatedBy      ?
     @LastModifiedBy ?
*/
