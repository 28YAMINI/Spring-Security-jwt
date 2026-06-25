package com.stschool.ecommerce.springsecurityjwt.controller;

import com.stschool.ecommerce.springsecurityjwt.dto.AuthResponseDto;
import com.stschool.ecommerce.springsecurityjwt.dto.LoginRequestDto;
import com.stschool.ecommerce.springsecurityjwt.dto.SignupRequestDto;
import com.stschool.ecommerce.springsecurityjwt.dto.UserResponseDto;
import com.stschool.ecommerce.springsecurityjwt.exception.InvalidCredentialsException;
import com.stschool.ecommerce.springsecurityjwt.exception.UserExistsException;
import com.stschool.ecommerce.springsecurityjwt.exception.UserNotFoundException;
import com.stschool.ecommerce.springsecurityjwt.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    @PostMapping
    public ResponseEntity<AuthResponseDto>
    login(@RequestBody LoginRequestDto loginRequestDto) throws UserNotFoundException, InvalidCredentialsException {
        return ResponseEntity.ok(authService.login loginRequestDto);

    }
    @PostMapping("/signup")
    public ResponseEntity<UserResponseDto>
    signup(@Valid @RequestBody SignupRequestDto signupRequestDto) throws UserExistsException{
        AuthController authServices;
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.signup(signupRequestDto));
    }
}
