package com.devstephen.security_with_amigoscode.controllers;

import com.devstephen.security_with_amigoscode.dto.RegisterRequestDto;
import com.devstephen.security_with_amigoscode.service.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/demo")
public class AuthController2 {

  private AuthenticationService authService;

  @GetMapping
  public ResponseEntity<String> register() {
    return ResponseEntity.ok("Response from demo controller");
  }


}
