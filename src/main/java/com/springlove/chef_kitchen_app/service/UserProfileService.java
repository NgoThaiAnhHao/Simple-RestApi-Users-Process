package com.springlove.chef_kitchen_app.service;

import com.springlove.chef_kitchen_app.dto.UserProfileCreateDTO;
import com.springlove.chef_kitchen_app.dto.UserProfileResponseDTO;

import java.util.List;

public interface UserProfileService {
    List<UserProfileResponseDTO> findAllUsers();

    UserProfileResponseDTO findUserByUserId(Integer id);

    UserProfileResponseDTO addNewUserProfile(UserProfileCreateDTO userProfileCreateDTO);
}
