package az.portfolioapi.service;

import az.portfolioapi.dto.user.request.UserFilterRequest;
import az.portfolioapi.dto.user.request.UserRequest;
import az.portfolioapi.dto.user.response.UserDetailResponse;
import az.portfolioapi.dto.user.response.UserSummaryResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {

    UserSummaryResponse createUser(UserRequest request);
    UserSummaryResponse updateUser(Long userId, UserRequest request);
    void resetPassword(String username,  String currentPassword, String newPassword);
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);
    Page<UserSummaryResponse> getAllUsers(Pageable pageable);
    Page<UserSummaryResponse>filterUsers(UserFilterRequest request, Pageable pageable);
    UserDetailResponse getUserById(Long userId);
    void deleteUser(Long userId);
}
