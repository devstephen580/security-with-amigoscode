package com.devstephen.security_with_amigoscode.controllers;

import com.devstephen.security_with_amigoscode.dto.LoginRequestDto;
import com.devstephen.security_with_amigoscode.dto.RegisterRequestDto;
import com.devstephen.security_with_amigoscode.dto.RegisterResponse;
import com.devstephen.security_with_amigoscode.service.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/auth")
public class AuthController {

  private final AuthenticationService authService;

//  public AuthController(AuthenticationService authService) {
//    this.authService = authService;
//  }

  @PostMapping("/register")
  public ResponseEntity<RegisterResponse> register(
      @RequestBody RegisterRequestDto registerRequestDto) {
    return ResponseEntity.ok(authService.createUser(registerRequestDto));
  }

  @PostMapping("/authenticate")
  public ResponseEntity<RegisterResponse> authenticate(@RequestBody LoginRequestDto loginRequestDto) {
    return ResponseEntity.ok(authService.authenticate(loginRequestDto));
  }

}
