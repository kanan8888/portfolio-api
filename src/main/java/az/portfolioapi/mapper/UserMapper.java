package az.portfolioapi.mapper;

import az.portfolioapi.dto.user.request.UserRequest;
import az.portfolioapi.dto.user.response.UserDetailResponse;
import az.portfolioapi.dao.entity.PortfolioEntity;
import az.portfolioapi.dao.entity.UserEntity;
import az.portfolioapi.dto.user.response.UserSummaryResponse;
import lombok.experimental.UtilityClass;

import java.util.List;
import java.util.stream.Collectors;

@UtilityClass
public class UserMapper {

    public static UserDetailResponse toUserDetailResponse(UserEntity user){
        return UserDetailResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .role(user.getRole())
                .portfolios(user.getPortfolios().stream().map(PortfolioMapper::toPortfolioSummaryResponse).toList())
                .build();
    }

    public static UserSummaryResponse toUserSummaryResponse(UserEntity user){
        return UserSummaryResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .role(user.getRole())
                .build();
    }

    public static UserEntity toUserEntity(UserRequest request){
        return UserEntity.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .username(request.getUsername())
                .email(request.getEmail())
                .role(request.getRole())
                .build();
    }

    public static void updateUserEntity(UserRequest request, UserEntity user){
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
    }


    private List<Long> mapPortfoliosToPortfolioIds(List<PortfolioEntity> portfolios) {
        if (portfolios == null) return null;

        return portfolios.stream()
                .map(PortfolioEntity::getId)
                .collect(Collectors.toList());
    }
}
