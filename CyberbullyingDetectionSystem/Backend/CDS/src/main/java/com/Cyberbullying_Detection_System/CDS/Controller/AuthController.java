package com.Cyberbullying_Detection_System.CDS.Controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.Cyberbullying_Detection_System.CDS.Model.User;
import com.Cyberbullying_Detection_System.CDS.Service.UserService;
import com.Cyberbullying_Detection_System.CDS.dto.ApiResponse;
import com.Cyberbullying_Detection_System.CDS.dto.LoginRequest;
import com.Cyberbullying_Detection_System.CDS.dto.PasswordRequest;
import com.Cyberbullying_Detection_System.CDS.dto.SignupRequest;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = {"http://localhost:5500", "http://127.0.0.1:5500"})
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/signup")
    public ApiResponse signup(@RequestBody SignupRequest request) {
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setGender(request.getGender());
        user.setBullyingCount(0);
        user.setBlocked(false);

        userService.saveUser(user);

        return new ApiResponse(true, "Signup successful", user);
    }

    @PostMapping("/set-password")
    public ApiResponse setPassword(@RequestBody PasswordRequest request) {
        Optional<User> optionalUser = userService.getByEmail(request.getEmail());

        if (optionalUser.isEmpty()) {
            return new ApiResponse(false, "User not found", null);
        }

        if (!request.getPassword().equals(request.getConfirmPassword())) {
            return new ApiResponse(false, "Passwords do not match", null);
        }

        User user = optionalUser.get();
        user.setPassword(request.getPassword());
        userService.saveUser(user);

        return new ApiResponse(true, "Password saved successfully", user);
    }

    @PostMapping("/login")
    public ApiResponse login(@RequestBody LoginRequest request) {
        Optional<User> optionalUser = userService.login(
                request.getName(),
                request.getEmail(),
                request.getPassword()
        );

        if (optionalUser.isEmpty()) {
            return new ApiResponse(false, "Invalid credentials", null);
        }

        User user = optionalUser.get();

        if (user.isBlocked()) {
            return new ApiResponse(false, "User is blocked", user);
        }

        return new ApiResponse(true, "Login successful", user);
    }

    @PostMapping("/forgot-password")
    public ApiResponse forgotPassword(@RequestBody PasswordRequest request) {
        Optional<User> optionalUser = userService.getByEmail(request.getEmail());

        if (optionalUser.isEmpty()) {
            return new ApiResponse(false, "User not found", null);
        }

        if (!request.getPassword().equals(request.getConfirmPassword())) {
            return new ApiResponse(false, "Passwords do not match", null);
        }

        User user = optionalUser.get();
        user.setPassword(request.getPassword());
        userService.saveUser(user);

        return new ApiResponse(true, "Password reset successful", user);
    }
}