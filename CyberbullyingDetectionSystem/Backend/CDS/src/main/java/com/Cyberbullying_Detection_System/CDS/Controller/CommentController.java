package com.Cyberbullying_Detection_System.CDS.Controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.Cyberbullying_Detection_System.CDS.Model.User;
import com.Cyberbullying_Detection_System.CDS.Service.BullyingDetectionService;
import com.Cyberbullying_Detection_System.CDS.Service.UserService;
import com.Cyberbullying_Detection_System.CDS.dto.ApiResponse;
import com.Cyberbullying_Detection_System.CDS.dto.CommentRequest;

@RestController
@RequestMapping("/api/comments")
@CrossOrigin(origins = "*")
public class CommentController {

    @Autowired
    private UserService userService;

    @Autowired
    private BullyingDetectionService bullyingDetectionService;

    @PostMapping("/check")
    public ApiResponse checkComment(@RequestBody CommentRequest request) {

        Optional<User> optionalUser = userService.getByEmail(request.getEmail());

        if (optionalUser.isEmpty()) {
            return new ApiResponse(false, "User not found", null);
        }

        User user = optionalUser.get();

        if (user.isBlocked()) {
            return new ApiResponse(false, "User is blocked", user);
        }

        boolean bullying = bullyingDetectionService.isBullying(request.getComment());

        if (bullying) {
            user.setBullyingCount(user.getBullyingCount() + 1);

            if (user.getBullyingCount() >= 5) {
                user.setBlocked(true);
            }

            userService.saveUser(user);

            if (user.isBlocked()) {
                return new ApiResponse(true, "Bullying detected. User blocked.", user);
            }

            return new ApiResponse(true, "Bullying Comment Detected", user);
        } else {
            userService.saveUser(user);
            return new ApiResponse(true, "Safe Comment", user);
        }
    }
}