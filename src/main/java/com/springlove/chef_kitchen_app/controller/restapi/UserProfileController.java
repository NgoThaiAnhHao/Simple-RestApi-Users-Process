package com.springlove.chef_kitchen_app.controller.restapi;

import com.springlove.chef_kitchen_app.dto.UserProfileCreateDTO;
import com.springlove.chef_kitchen_app.dto.UserProfileResponseDTO;
import com.springlove.chef_kitchen_app.service.UserProfileService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class UserProfileController {

    private final UserProfileService userProfileService;

    public UserProfileController(UserProfileService userProfileService) {
        this.userProfileService = userProfileService;
    }

    // GET "/api/v1/users"
    @GetMapping("/users")
    public List<UserProfileResponseDTO> findAllUsers() {
        return userProfileService.findAllUsers();
    }

    // GET "/api/v1/users/{id}"
    @GetMapping("/users/{id}")
    public UserProfileResponseDTO findUserByUserId(@PathVariable Integer id) {
        return userProfileService.findUserByUserId(id);
    }

    // POST "/api/v1/users"
    @PostMapping("/users")
    public UserProfileResponseDTO addNewUserProfile(@RequestBody UserProfileCreateDTO userProfileCreateDTO) {
        return userProfileService.addNewUserProfile(userProfileCreateDTO);
    }}
