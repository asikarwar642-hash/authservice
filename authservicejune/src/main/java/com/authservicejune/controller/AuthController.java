package com.authservicejune.controller;

import com.authservicejune.dto.APIResponse;
import com.authservicejune.dto.LoginDto;
import com.authservicejune.dto.UserDto;
import com.authservicejune.entity.User;
import com.authservicejune.service.AuthService;
import com.authservicejune.service.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthController(AuthService authService,
                          AuthenticationManager authenticationManager, JwtService jwtService) {
        this.authService = authService;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    // http://localhost:8080/api/v1/auth/register
    @PostMapping("/register")
    public ResponseEntity<APIResponse<String>> register(@RequestBody UserDto userDto) {
        APIResponse<String> response = authService.register(userDto);
        return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));
    }
    // http://localhost:8080/api/v1/auth/login
    @PostMapping("/login")
    public ResponseEntity<APIResponse<String>> loginCheck(@RequestBody LoginDto loginDto) {

        APIResponse<String> response = new APIResponse<>();

        try {

            UsernamePasswordAuthenticationToken token =
                    new UsernamePasswordAuthenticationToken(loginDto.getUsername(), loginDto.getPassword());

            Authentication authenticated = authenticationManager.authenticate(token);

            SecurityContextHolder.getContext().setAuthentication(authenticated);

            if (authenticated.isAuthenticated()) {
               String jwtToken = jwtService.generateToken(loginDto.getUsername(),
                        authenticated.getAuthorities().iterator().next().getAuthority());
                response.setMessage("Login Successful");
                response.setStatus(200);
                response.setData(jwtToken);//returns the jwtToken
                return new ResponseEntity<>(response, HttpStatus.OK);
            }

        } catch (AuthenticationException e) {
            e.printStackTrace();
        }

        response.setMessage("Failed");
        response.setStatus(401);
        response.setData("Un-Authorized access");
        return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
    }

}















