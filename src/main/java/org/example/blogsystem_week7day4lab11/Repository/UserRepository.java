package org.example.blogsystem_week7day4lab11.Repository;

import org.example.blogsystem_week7day4lab11.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User,Integer> {

    User findUserById(Integer id);

    User findUserByEmailAndPassword(String email, String password);

    // '%' wildcard that makes it possible to search in between letters
    @Query("SELECT u FROM User u WHERE LOWER(u.username) LIKE LOWER(CONCAT('%', :username, '%'))")
    List<User> searchUsersByUsernameKeyword(String username);

    List<User> findUsersByRegistrationDateBefore(LocalDateTime registrationDateBefore);
}
