package az.portfolioapi.mapper;

import az.portfolioapi.dto.auth.request.RegisterRequest;
import az.portfolioapi.dto.auth.response.RegisterResponse;
import az.portfolioapi.dto.user.request.UserRequest;
import az.portfolioapi.dto.user.response.UserSummaryResponse;
import lombok.experimental.UtilityClass;

@UtilityClass
public class AuthMapper {

    public static UserRequest registerRequestToUserRequest(RegisterRequest request){
        return UserRequest.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .username(request.getUsername())
                .email(request.getEmail())
                .password(request.getPassword())
                .role(request.getRole())
                .build();
    }

    public static RegisterResponse userResponseToRegisterResponse(UserSummaryResponse response){
        return RegisterResponse.builder()
                .id(response.getId())
                .firstName(response.getFirstName())
                .lastName(response.getLastName())
                .username(response.getUsername())
                .email(response.getEmail())
                .role(response.getRole())
                .build();
    }
}
