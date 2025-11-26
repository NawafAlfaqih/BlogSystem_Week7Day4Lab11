package org.example.blogsystem_week7day4lab11.Repository;

import org.example.blogsystem_week7day4lab11.Model.Comment;
import org.example.blogsystem_week7day4lab11.Model.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment,Integer> {

    Comment findCommentById(Integer id);

    List<Comment> findCommentsByPostId(Integer postId);

    @Query("SELECT c FROM Comment c where c.userId = ?1 and  c.postId = ?2")
    List<Comment> getCommentsByUserIdAndPostId(Integer userId, Integer postId);

    //Nested Query for finding posts by username
    @Query("SELECT c FROM Comment c WHERE c.userId = (SELECT u.id FROM User u WHERE u.username = ?1) ")
    List<Comment> getCommentsByUsername(String username);



}
