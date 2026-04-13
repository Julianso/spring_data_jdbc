package org.itk.spring_jdbc.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/v1/test-access-check")
public class RoleAccessCheckController {

    @GetMapping("/admin")
    @PreAuthorize("hasRole('ROLE_SUPER_ADMIN')")
    public ResponseEntity<String> checkAccessForAdmin() {
        return new ResponseEntity<>("Access granted for admin resource", HttpStatus.OK);
    }

    @GetMapping("/user")
    @PreAuthorize("hasRole('ROLE_USER')")
    public ResponseEntity<String> checkAccessForUser() {
        return new ResponseEntity<>("Access granted for user resource", HttpStatus.OK);
    }

    @GetMapping("/moderator")
    @PreAuthorize("hasRole('ROLE_MODERATOR')")
    public ResponseEntity<String> checkAccessForModerator() {
        return new ResponseEntity<>("Access granted for moderator resource", HttpStatus.OK);
    }
}
