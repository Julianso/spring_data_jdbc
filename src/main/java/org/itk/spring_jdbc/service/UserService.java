package org.itk.spring_jdbc.service;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.itk.spring_jdbc.entity.Role;
import org.itk.spring_jdbc.entity.User;
import org.itk.spring_jdbc.exception.departments.EmployeeNotFoundException;
import org.itk.spring_jdbc.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
@Transactional
public class UserService extends DefaultOAuth2UserService {

    @Autowired
    private final UserRepository userRepository;

    public static final int MAX_FAILED_ATTEMPTS = 5;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
        OAuth2User oAuth2User = super.loadUser(userRequest);

        String email = oAuth2User.getAttribute("email");
        String name = oAuth2User.getAttribute("name");

        userRepository.findByEmail(email).orElseGet(() -> {
            User newUser = new User();

            newUser.setName(name);
            newUser.setEmail(email);
            newUser.setRole(Role.ROLE_USER);
            newUser.setAccountNonLocked(true);

            return userRepository.save(newUser);
        });

        return oAuth2User;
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
