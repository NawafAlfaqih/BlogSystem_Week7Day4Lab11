package org.example.blogsystem_week7day4lab11.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.blogsystem_week7day4lab11.Api.ApiResponse;
import org.example.blogsystem_week7day4lab11.Model.Comment;
import org.example.blogsystem_week7day4lab11.Service.CommentService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/comment")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @GetMapping("/get/post/{postId}")
    public ResponseEntity<?> getAllComments(@PathVariable Integer postId) {
        return ResponseEntity.status(200).body(commentService.getAllComments(postId));
    }

    @PostMapping("/add/userid/{userId}")
    public ResponseEntity<?> addComment(@PathVariable Integer userId, @RequestBody @Valid Comment comment, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        if (commentService.addComment(userId, comment)) {
            return ResponseEntity.status(201).body(new ApiResponse("Comment added successfully."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("The user performing the action is not authorized."));

    }

    @PutMapping("/update/id/{id}/userid/{userId}")
    public ResponseEntity<?> updateComment(@PathVariable Integer userId, @PathVariable Integer id,
                                        @RequestBody @Valid Comment comment, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        return switch (commentService.updateComment(userId, id, comment)) {
            case -1 -> ResponseEntity.status(400).body(new ApiResponse("The user performing the action is not authorized."));
            case -2 -> ResponseEntity.status(400).body(new ApiResponse("Comment was not found."));
            default -> ResponseEntity.status(200).body(new ApiResponse("Comment updated successfully."));
        };
    }

    @DeleteMapping("/delete/id/{id}/userId/{userId}")
    public ResponseEntity<?> deleteComment(@PathVariable Integer userId, @PathVariable Integer id) {
        return switch (commentService.deleteComment(userId, id)) {
            case -1 -> ResponseEntity.status(400).body(new ApiResponse("The user performing the action is not authorized."));
            case -2 -> ResponseEntity.status(400).body(new ApiResponse("Comment was not found."));
            default -> ResponseEntity.status(200).body(new ApiResponse("Comment deleted successfully."));
        };
    }

    @GetMapping("/get/userid/{userId}/postid/{postId}")
    public ResponseEntity<?> getCommentsByUserIdAndPostId(@PathVariable Integer userId, @PathVariable Integer postId) {
        if (commentService.getCommentsByUserIdAndPostId(userId, postId).isEmpty()) {
            return ResponseEntity.status(404).body(new ApiResponse("Comment was not found."));
        }
        return ResponseEntity.status(200).body(commentService.getCommentsByUserIdAndPostId(userId, postId));
    }

    @GetMapping("/get/username/{username}")
    public ResponseEntity<?> getCommentsByUsername(@PathVariable String username) {
        if (commentService.getCommentsByUsername(username).isEmpty()) {
            return ResponseEntity.status(404).body(new ApiResponse("Comment was not found."));
        }
        return ResponseEntity.status(200).body(commentService.getCommentsByUsername(username));
    }

}
