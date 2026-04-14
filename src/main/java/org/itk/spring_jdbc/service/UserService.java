package org.itk.spring_jdbc.service;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.itk.spring_jdbc.entity.Role;
import org.itk.spring_jdbc.entity.User;
import org.itk.spring_jdbc.exception.departments.EmployeeNotFoundException;
import org.itk.spring_jdbc.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
@Transactional
public class UserService {

    @Autowired
    private final UserRepository userRepository;

    public static final int MAX_FAILED_ATTEMPTS = 5;

    public User createUser(OAuth2User oAuth2User) {
        User user = new User();
        user.setName(oAuth2User.getAttribute("name"));
        user.setEmail(oAuth2User.getAttribute("email"));
        user.setRole(Role.ROLE_USER);
        return user;
    }

    public User findByEmail(String email) {
        return userRepository.findByEmail(email).orElseThrow((EmployeeNotFoundException::new));
    }

    public void increaseFailedAttempts(User user) {
        int newFailAttempts = user.getFailedAttempt() + 1;
        userRepository.updateFailedAttempts(newFailAttempts, user.getEmail());
    }

    public void resetFailedAttempts(User user) {
        userRepository.updateFailedAttempts(0, user.getEmail());

        user.setAccountNonLocked(true);
        userRepository.save(user);
    }

    public void lock(User user) {
        user.setAccountNonLocked(false);
        userRepository.save(user);
    }

}
