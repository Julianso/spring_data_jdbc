package org.itk.spring_jdbc.service;

import lombok.RequiredArgsConstructor;
import org.itk.spring_jdbc.entity.Role;
import org.itk.spring_jdbc.entity.User;
import org.itk.spring_jdbc.exception.departments.EmployeeNotFoundException;
import org.itk.spring_jdbc.model.AuthenticationRequest;
import org.itk.spring_jdbc.model.AuthenticationResponse;
import org.itk.spring_jdbc.model.RegisterRequest;
import org.itk.spring_jdbc.model.UnlockUserRequest;
import org.itk.spring_jdbc.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

    @Autowired
    private final UserRepository userRepository;

    @Autowired
    private final UserDetailsServiceImpl userDetailsService;

    @Autowired
    private final UserService userService;

    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;


    public AuthenticationResponse register(RegisterRequest registerRequest) {

        User user = User.builder()
                       .firstName(registerRequest.getFirstName())
                       .lastName(registerRequest.getLastName())
                       .email(registerRequest.getEmail())
                       .password(passwordEncoder.encode(registerRequest.getPassword()))
                       .role(Role.ROLE_USER)
                       .build();

        userRepository.save(user);

        String jwtToken = jwtService.generateToken(userDetailsService.loadUserByUsername(user.getEmail()));

        return AuthenticationResponse.builder().token(jwtToken).build();
    }

    public AuthenticationResponse authenticate(AuthenticationRequest authenticationRequest) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authenticationRequest.getEmail(), authenticationRequest.getPassword()));

        User user = userRepository.findByEmail(authenticationRequest.getEmail()).orElseThrow(() -> new UsernameNotFoundException("Email not found"));

        String jwtToken = jwtService.generateToken(userDetailsService.loadUserByUsername(user.getEmail()));

        return AuthenticationResponse.builder().token(jwtToken).build();
    }

    public void unlockUser(UnlockUserRequest unlockUserRequest) {

        User user = userRepository.findByEmail(unlockUserRequest.getEmail()).orElseThrow(EmployeeNotFoundException::new);
        if(!user.isAccountNonLocked()) {
            userService.resetFailedAttempts(user);
        } else {
            throw new EmployeeNotFoundException();
            //already locked
        }
    }
}
