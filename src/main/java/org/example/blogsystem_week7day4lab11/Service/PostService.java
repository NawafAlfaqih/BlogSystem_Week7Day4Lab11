package org.example.blogsystem_week7day4lab11.Service;

import lombok.RequiredArgsConstructor;
import org.example.blogsystem_week7day4lab11.Model.Post;
import org.example.blogsystem_week7day4lab11.Model.User;
import org.example.blogsystem_week7day4lab11.Repository.PostRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;

    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }

    public Boolean addPost(Integer userId, Post post) {
        if (!userId.equals(post.getUserId())) {
            return false;
        }

        postRepository.save(post);
        return true;
    }

    public Integer updatePost(Integer userId, Integer id, Post post) {
        if (!userId.equals(id)) {
            return -1;
        }

        Post oldPost = postRepository.findPostById(id);
        if (oldPost == null) {
            return -2;
        }

        oldPost.setCategoryId(post.getCategoryId());
        oldPost.setUserId(post.getUserId());
        oldPost.setTitle(post.getTitle());
        oldPost.setContent(post.getContent());
        oldPost.setPublishDate(post.getPublishDate());

        postRepository.save(oldPost);
        return 1;
    }

    public Integer deletePost(Integer userId, Integer id) {
        if (!userId.equals(id)) {
            return -1;
        }

        Post post = postRepository.findPostById(id);
        if (post == null) {
            return -2;
        }

        postRepository.delete(post);
        return 1;
    }

    public List<Post> getPostsByCategoryName(String categoryName) {
        return postRepository.getPostsByCategoryName(categoryName);
    }

    public List<Post> getPostsByDateFromNewest(LocalDateTime dateTime) {
        return postRepository.findPostsByPublishDateOrderByPublishDateDesc(dateTime);
    }

    public List<Post> getPostsByUsername(String username) {
        return postRepository.getPostsByUsername(username);
    }

}
