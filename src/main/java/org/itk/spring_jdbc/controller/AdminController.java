package org.itk.spring_jdbc.controller;

import lombok.RequiredArgsConstructor;
import org.itk.spring_jdbc.model.UnlockUserRequest;
import org.itk.spring_jdbc.service.AuthenticationService;
import org.itk.spring_jdbc.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AuthenticationService authenticationService;

    @Autowired
    private final UserService userService;

    @PostMapping("/unlock_user")
    @PreAuthorize("hasRole('ROLE_SUPER_ADMIN')")
    public ResponseEntity<String> unlockUser(@RequestBody UnlockUserRequest unlockUserRequest) {
        authenticationService.unlockUser(unlockUserRequest);
        return ResponseEntity.ok("User unlocked");
    }

}
