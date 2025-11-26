package org.example.blogsystem_week7day4lab11.Repository;

import org.example.blogsystem_week7day4lab11.Model.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;

public interface PostRepository extends JpaRepository<Post,Integer> {

    Post findPostById(Integer id);
    
    //Nested Query for finding posts by category name
    @Query("SELECT p FROM Post p WHERE p.categoryId = (SELECT c.id FROM Category c WHERE c.name = ?1)")
    List<Post> getPostsByCategoryName(String categoryName);

    //order posts by publish date starting from newest to oldest
    List<Post> findPostsByPublishDateOrderByPublishDateDesc(LocalDateTime publishDate);

    //Nested Query for finding posts by category name
    @Query("SELECT p FROM Post p WHERE p.userId = (SELECT u.id FROM User u WHERE u.username = ?1)")
    List<Post> getPostsByUsername(String username);




}
