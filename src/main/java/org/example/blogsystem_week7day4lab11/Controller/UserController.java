package org.example.blogsystem_week7day4lab11.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.blogsystem_week7day4lab11.Api.ApiResponse;
import org.example.blogsystem_week7day4lab11.Model.User;
import org.example.blogsystem_week7day4lab11.Service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllUsers() {
        return ResponseEntity.status(200).body(userService.getAllUsers());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@RequestBody @Valid User user, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        userService.addUser(user);
        return ResponseEntity.status(201).body(new ApiResponse("User added successfully."));
    }

    @PutMapping("/update/id/{id}/userid/{userId}")
    public ResponseEntity<?> updateUser(@PathVariable Integer userId, @PathVariable Integer id,
                                        @RequestBody @Valid User user, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        return switch (userService.updateUser(userId, id, user)) {
            case -1 -> ResponseEntity.status(400).body(new ApiResponse("The user performing the action is not authorized."));
            case -2 -> ResponseEntity.status(400).body(new ApiResponse("User was not found."));
            default -> ResponseEntity.status(201).body(new ApiResponse("User updated successfully."));
        };
    }

    @DeleteMapping("/delete/id/{id}/userId/{userId}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer userId, @PathVariable Integer id) {
        return switch (userService.deleteUser(userId, id)) {
            case -1 -> ResponseEntity.status(400).body(new ApiResponse("The user performing the action is not authorized."));
            case -2 -> ResponseEntity.status(400).body(new ApiResponse("User was not found."));
            default -> ResponseEntity.status(201).body(new ApiResponse("User deleted successfully."));
        };
    }

    @GetMapping("/get/email/{email}/password/{password}")
    public ResponseEntity<?> findUserByEmailAndPassword(@PathVariable String email, @PathVariable String password) {
        if (userService.findUserByEmailAndPassword(email, password) == null) {
            return ResponseEntity.status(404).body(new ApiResponse("User was not found."));
        }
        return ResponseEntity.status(200).body(userService.findUserByEmailAndPassword(email, password));
    }

    @GetMapping("/get/keyword/{keyword}")
    public ResponseEntity<?> searchUsersByUsernameKeyword(@PathVariable String keyword) {
        if (userService.searchUsersByUsernameKeyword(keyword).isEmpty()) {
            return ResponseEntity.status(404).body(new ApiResponse("No Users found."));
        }
        return ResponseEntity.status(200).body(userService.searchUsersByUsernameKeyword(keyword));
    }

    @GetMapping("/get/before/{date}")
    public ResponseEntity<?> getUsersBeforeDate(@PathVariable LocalDateTime date) {
        if (userService.findUsersByRegistrationDateBefore(date).isEmpty()) {
            return ResponseEntity.status(404).body(new ApiResponse("No Users found."));
        }
        return ResponseEntity.status(200).body(userService.findUsersByRegistrationDateBefore(date));
    }



}
