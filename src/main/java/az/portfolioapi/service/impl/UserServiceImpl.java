package az.portfolioapi.service.impl;

import az.portfolioapi.dto.user.request.UserFilterRequest;
import az.portfolioapi.dto.email.EmailMessageRequest;
import az.portfolioapi.dto.user.response.UserSummaryResponse;
import az.portfolioapi.enums.UserRole;
import az.portfolioapi.exception.custom.user.*;
import az.portfolioapi.dto.user.request.UserRequest;
import az.portfolioapi.dto.user.response.UserDetailResponse;
import az.portfolioapi.dao.entity.UserEntity;
import az.portfolioapi.mapper.UserMapper;
import az.portfolioapi.dao.repository.UserRepository;
import az.portfolioapi.service.EmailService;
import az.portfolioapi.service.UserService;
import az.portfolioapi.specification.UserSpecification;
import az.portfolioapi.util.SecurePasswordGeneratorUtil;
import jakarta.annotation.Nullable;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final EmailService emailService;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserSummaryResponse createUser(UserRequest request) {
        validateUsernameAndEmailUniqueness(request.getUsername(), request.getEmail(), null);

        var isAdmin = UserRole.ADMIN==request.getRole();
        var rawPassword = determinePassword(request, isAdmin);
        var newUser = UserMapper.toUserEntity(request);
        newUser.setPassword(passwordEncoder.encode(rawPassword));
        newUser = userRepository.save(newUser);

        if(isAdmin) {
            notifyAdminAccountCreated(newUser, rawPassword);
        }

        return UserMapper.toUserSummaryResponse(newUser);
    } // transaction ?

    @Override
    public UserSummaryResponse updateUser(Long userId, UserRequest request) {
        var user = userRepository.findById(userId)
                .orElseThrow(()-> new UserNotFoundException(userId));

        validateUsernameAndEmailUniqueness(request.getUsername(), request.getEmail(), userId);

        UserMapper.updateUserEntity(request,user);
        return UserMapper.toUserSummaryResponse(
                userRepository.save(user)
        );
    }

    @Override
    public void resetPassword(String username, String currentPassword, String newPassword) {
        var user = userRepository.findByUsername(username)
                .orElseThrow(()-> new UserNotFoundException(username));

        if (!passwordEncoder.matches(currentPassword, user.getPassword())) {
            throw new IncorrectPasswordException(username);
        }

        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }

    @Override
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    @Override
    public boolean existsByUsername(String username) {
        return userRepository.existsByUsername(username);
    }

    @Override
    public Page<UserSummaryResponse> getAllUsers(Pageable pageable) {
        return userRepository.findAll(pageable)
                .map(UserMapper::toUserSummaryResponse);
    }

    @Override
    public Page<UserSummaryResponse> filterUsers(UserFilterRequest request, Pageable pageable) {
        var specification = UserSpecification.filter(request);
        return userRepository.findAll(specification, pageable)
                .map(UserMapper::toUserSummaryResponse);
    }

    @Override
    public UserDetailResponse getUserById(Long userId) {
        return userRepository.findWithRelationsById(userId)
                .map(UserMapper::toUserDetailResponse)
                .orElseThrow(()-> new UserNotFoundException(userId));
    }

    @Override
    public void deleteUser(Long userId) {
        var user = userRepository.findById(userId)
                .orElseThrow(()-> new UserNotFoundException(userId));
        if(user.getRole() == UserRole.ADMIN) {
            throw new AdminUserDeleteForbiddenException(userId);
        }
        userRepository.delete(user);
    }


    private void validateUsernameAndEmailUniqueness(String username, String email, @Nullable Long currentUserId) {
        var users = userRepository.findAllByUsernameOrEmail(username, email);

        for (UserEntity user : users) {
            if (!user.getId().equals(currentUserId)) {
                if (user.getUsername().equals(username)) {
                    throw new UsernameAlreadyTakenException(username);
                }
                if (user.getEmail().equals(email)) {
                    throw new EmailAlreadyTakenException(email);
                }
            }
        }
    }

    private String determinePassword(UserRequest request, boolean isAdmin) {
        return isAdmin
                ? SecurePasswordGeneratorUtil.generatePassword(20)
                : request.getPassword();
    }

    private void notifyAdminAccountCreated(UserEntity user, String rawPassword) {
        var message = new EmailMessageRequest(
                List.of(user.getEmail()),
                "Your admin account has been created",
                "Dear " + user.getFirstName() + ",\n\n" +
                        "Your admin account has been successfully created.\n\n" +
                        "Username: " + user.getUsername() + "\n" +
                        "Password: " + rawPassword + "\n\n" +
                        "Please change your password after login.",
                false
        );
        emailService.sendMessage(message);
    }
}
