package org.example.blogsystem_week7day4lab11.Service;

import lombok.RequiredArgsConstructor;
import org.example.blogsystem_week7day4lab11.Model.Comment;
import org.example.blogsystem_week7day4lab11.Model.Post;
import org.example.blogsystem_week7day4lab11.Repository.CommentRepository;
import org.example.blogsystem_week7day4lab11.Repository.PostRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;

    public List<Comment> getAllComments(Integer postId) {
        return commentRepository.findCommentsByPostId(postId);
    }

    public Boolean addComment(Integer userId, Comment comment) {
        if (!userId.equals(comment.getUserId())) {
            return false;
        }

        commentRepository.save(comment);
        return true;
    }

    public Integer updateComment(Integer userId, Integer id, Comment comment) {
        if (!userId.equals(id)) {
            return -1;
        }

        Comment oldComment = commentRepository.findCommentById(id);
        if (oldComment == null) {
            return -2;
        }

        oldComment.setUserId(comment.getUserId());
        oldComment.setPostId(comment.getPostId());
        oldComment.setContent(comment.getContent());
        oldComment.setCommentDate(comment.getCommentDate());

        commentRepository.save(oldComment);
        return 1;
    }

    public Integer deleteComment(Integer userId, Integer id) {
        if (!userId.equals(id)) {
            return -1;
        }

        Comment comment = commentRepository.findCommentById(id);
        if (comment == null) {
            return -2;
        }

        commentRepository.delete(comment);
        return 1;
    }

    public List<Comment> getCommentsByUserIdAndPostId(Integer userId, Integer postId) {
        return commentRepository.getCommentsByUserIdAndPostId(userId, postId);
    }

    public List<Comment> getCommentsByUsername(String username) {
        return commentRepository.getCommentsByUsername(username);
    }
}
