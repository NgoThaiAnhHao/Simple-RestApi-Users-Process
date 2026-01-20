package com.springlove.chef_kitchen_app.service;

import com.springlove.chef_kitchen_app.dto.UserProfileCreateDTO;
import com.springlove.chef_kitchen_app.dto.UserProfileResponseDTO;
import com.springlove.chef_kitchen_app.entity.UserProfileEntity;
import com.springlove.chef_kitchen_app.repository.UserProfileRepository;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserProfileServiceImpl implements UserProfileService{
    private final UserProfileRepository userProfileRepository;
    private final UserDetailsManager userDetailsManager;
    private final PasswordEncoder passwordEncoder;

    public UserProfileServiceImpl(UserProfileRepository userProfileRepository, UserDetailsManager userDetailsManager, PasswordEncoder passwordEncoder) {
        this.userProfileRepository = userProfileRepository;
        this.userDetailsManager = userDetailsManager;
        this.passwordEncoder = passwordEncoder;
    }

    // GET "/api/v1/users"
    @Override
    public List<UserProfileResponseDTO> findAllUsers() {
        return userProfileRepository
                .findAll()
                .stream()
                .map(this::convertUserProfileToUserProfileResponse)
                .toList();
    }

    // GET "/api/v1/users/{id}"
    @Override
    public UserProfileResponseDTO findUserByUserId(Integer id) {
        UserProfileEntity userProfileEntity = userProfileRepository.findUserProfileEntitiesById(id);

        if (userProfileEntity == null) {
            throw new RuntimeException("USER NOT FOUND");
        }

        return convertUserProfileToUserProfileResponse(userProfileEntity);
    }

    /**
     * TODO: Fix addNewUser method, connect with authorities and Spring Security's User table
     * @param userProfileCreateDTO
     * @return
     */
    // POST "/api/v1/users"
    @Override
    @Transactional
    public UserProfileResponseDTO addNewUserProfile(UserProfileCreateDTO userProfileCreateDTO) {
        // Create new user for userDetails
        UserDetails userDetails = User.builder()
                .username(userProfileCreateDTO.getUsername())
                .password(passwordEncoder.encode(userProfileCreateDTO.getPassword()))
                .roles(userProfileCreateDTO.getRole())
                .build();

        // Add to userDetail list
        userDetailsManager.createUser(userDetails);
        UserProfileEntity userProfileEntity = new UserProfileEntity();

        userProfileEntity.setUsername(userProfileCreateDTO.getUsername());
        userProfileEntity.setEmail(userProfileCreateDTO.getEmail());

        userProfileRepository.save(userProfileEntity);
        return convertUserProfileToUserProfileResponse(userProfileEntity);
    }

    // Helper method
    private UserProfileResponseDTO convertUserProfileToUserProfileResponse(UserProfileEntity userProfileEntity) {
        // Find userDetails in list by username
        UserDetails userDetails = userDetailsManager.loadUserByUsername(userProfileEntity.getUsername());

        // Get Roles From userDetails
        List<String> roles = userDetails
                .getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .toList();

        return new UserProfileResponseDTO (
                userProfileEntity.getId(),
                userProfileEntity.getUsername(),
                userProfileEntity.getProvider(),
                userProfileEntity.getProviderUserId(),
                userProfileEntity.getEmail(),
                userProfileEntity.getCreatedAt(),
                roles,
                userDetails.isEnabled()
        );
    }
}
