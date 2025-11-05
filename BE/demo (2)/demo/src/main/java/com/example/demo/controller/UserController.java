package com.example.demo.controller;

import com.example.demo.components.apis.CoreApiResponse;
import com.example.demo.components.configurations.TokenProperties;
import com.example.demo.requests.LoginRequest;
import com.example.demo.requests.RegisterRequest;
import com.example.demo.responses.LoginResponse;
import com.example.demo.services.IUserService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("${app.api.version.v1}/users")
@RequiredArgsConstructor
public class UserController {
    private final IUserService userService;

    @Autowired
    private TokenProperties tokenProperties;

    @PostMapping("/create")
    public CoreApiResponse<?> createAccountManager(
            @Valid @RequestBody RegisterRequest registerRequest
    ){
        userService.signUp(registerRequest);
        return CoreApiResponse.success("Register account successfully");
    }

    @GetMapping("/verify")
    public CoreApiResponse<?> verify(
            @RequestParam Long userId,
            @RequestParam String token
    ) {
        userService.verify(userId,token);
        return CoreApiResponse.success("User verified successfully");
    }
    @PostMapping("/signin")
    public CoreApiResponse<LoginResponse> signin(@Valid @RequestBody LoginRequest request, HttpServletResponse response) {
        LoginResponse signIn = userService.signIn(request);
        Cookie cookie = new Cookie("refreshToken", signIn.getRefreshToken());

        cookie.setMaxAge(tokenProperties.getAuth().getRefreshTokenExpirationMsec());
        cookie.setHttpOnly(true);
        cookie.setPath("/");
        response.addCookie(cookie);

        return CoreApiResponse.success(signIn, "Login successfully!!!");
    }

}
