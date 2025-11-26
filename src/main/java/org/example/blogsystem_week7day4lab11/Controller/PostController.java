package org.example.blogsystem_week7day4lab11.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.blogsystem_week7day4lab11.Api.ApiResponse;
import org.example.blogsystem_week7day4lab11.Model.Post;
import org.example.blogsystem_week7day4lab11.Service.PostService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/post")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllPosts() {
        return ResponseEntity.status(200).body(postService.getAllPosts());
    }

    @PostMapping("/add/userid/{userId}")
    public ResponseEntity<?> addPost(@PathVariable Integer userId, @RequestBody @Valid Post post, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        if (postService.addPost(userId, post)) {
            return ResponseEntity.status(201).body(new ApiResponse("Post added successfully."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("The user performing the action is not authorized."));

    }

    @PutMapping("/update/id/{id}/userid/{userId}")
    public ResponseEntity<?> updatePost(@PathVariable Integer userId, @PathVariable Integer id,
                                        @RequestBody @Valid Post post, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        return switch (postService.updatePost(userId, id, post)) {
            case -1 -> ResponseEntity.status(400).body(new ApiResponse("The user performing the action is not authorized."));
            case -2 -> ResponseEntity.status(400).body(new ApiResponse("Post was not found."));
            default -> ResponseEntity.status(200).body(new ApiResponse("Post updated successfully."));
        };
    }

    @DeleteMapping("/delete/id/{id}/userId/{userId}")
    public ResponseEntity<?> deletePost(@PathVariable Integer userId, @PathVariable Integer id) {
        return switch (postService.deletePost(userId, id)) {
            case -1 -> ResponseEntity.status(400).body(new ApiResponse("The user performing the action is not authorized."));
            case -2 -> ResponseEntity.status(400).body(new ApiResponse("Post was not found."));
            default -> ResponseEntity.status(200).body(new ApiResponse("Post deleted successfully."));
        };
    }

    @GetMapping("/get/category/{categoryName}")
    public ResponseEntity<?> getPostsByCategoryName(@PathVariable String categoryName) {
        if (postService.getPostsByCategoryName(categoryName).isEmpty()) {
            return ResponseEntity.status(404).body(new ApiResponse("No Posts found."));
        }
        return ResponseEntity.status(200).body(postService.getPostsByCategoryName(categoryName));
    }

    @GetMapping("/get/username/{username}")
    public ResponseEntity<?> getPostsByUsername(@PathVariable String username) {
        if (postService.getPostsByUsername(username).isEmpty()) {
            return ResponseEntity.status(404).body(new ApiResponse("No Posts found."));
        }
        return ResponseEntity.status(200).body(postService.getPostsByUsername(username));
    }

    @GetMapping("/get/date/{date}")
    public ResponseEntity<?> getPostsByDateFromNewest(@PathVariable LocalDateTime date) {
        if (postService.getPostsByDateFromNewest(date).isEmpty()) {
            return ResponseEntity.status(404).body(new ApiResponse("No Posts found."));
        }
        return ResponseEntity.status(200).body(postService.getPostsByDateFromNewest(date));
    }


}
