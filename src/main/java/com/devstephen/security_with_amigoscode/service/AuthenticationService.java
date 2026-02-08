package com.devstephen.security_with_amigoscode.service;

import com.devstephen.security_with_amigoscode.dto.LoginRequestDto;
import com.devstephen.security_with_amigoscode.dto.RegisterRequestDto;
import com.devstephen.security_with_amigoscode.dto.RegisterResponse;
import com.devstephen.security_with_amigoscode.repository.UserRepo;
import com.devstephen.security_with_amigoscode.role.Role;
import com.devstephen.security_with_amigoscode.user.User;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

  private final PasswordEncoder passwordEncoder;
  private final UserRepo userRepo;
  private final JwtService jwtService;
  private final AuthenticationManager authenticationManager;

  public RegisterResponse createUser(RegisterRequestDto registerRequestDto) {

    //Use var when type is known
//    var user = new User();
//    User user = new User();
//    user.setEmail(registerRequestDto.getEmail());
//    user.setFirstname(registerRequestDto.getFirstname());
//    user.setPassword(passwordEncoder.encode(registerRequestDto.getPassword()));
//    user.setRole(Role.USER);
//    user.setLastname(registerRequestDto.getLastname());
//    userRepo.save(user);

    if (userRepo.existsByEmail(registerRequestDto.getEmail())) {
      throw new IllegalStateException("Email already in use");
    }


    var user = User.builder()

        .firstname(registerRequestDto.getFirstname())
        .lastname(registerRequestDto.getLastname())
        .email(registerRequestDto.getEmail())
        .password(passwordEncoder.encode(registerRequestDto.getPassword()))
        .role(Role.USER)
        .build();
    userRepo.save(user);

    var jwt = jwtService.generateToken(user);
    return RegisterResponse
        .builder()
        .token(jwt)
        .build();

  }

  public RegisterResponse authenticate(LoginRequestDto loginResponseDto) {
    authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
        loginResponseDto.getEmail(),
        loginResponseDto.getPassword()
    ));

    var user = userRepo.findByEmail(loginResponseDto.getEmail())
        .orElseThrow(() -> new UsernameNotFoundException("User not found."));
    var jwt = jwtService.generateToken(user);
    return RegisterResponse
        .builder()
        .token(jwt)
        .build();
  }
}
