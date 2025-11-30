package com.example.SocialNetwork.controller.profile;

import com.example.SocialNetwork.dto.ApiResponse;
import com.example.SocialNetwork.dto.user.ProfileUpdateRequest;
import com.example.SocialNetwork.dto.user.UserDTO;
import com.example.SocialNetwork.service.user.ProfileService;
import com.example.SocialNetwork.service.user.UserService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequestMapping("/api/profile")
public class ProfileController {
    ProfileService profileService;
    UserService userService;
    @GetMapping("/{id}")
    public ApiResponse<UserDTO> getProfile(@PathVariable Long id){
        return ApiResponse.<UserDTO>builder()
                .result(profileService.getProfileById(id))
                .build();
    }

    @PutMapping
    public ApiResponse<Boolean> updateProfile(@RequestBody ProfileUpdateRequest request){
        return ApiResponse.<Boolean>builder()
                .result(userService.updateUser(request))
                .build();
    }


}
