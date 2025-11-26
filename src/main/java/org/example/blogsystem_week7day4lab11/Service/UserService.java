package org.example.blogsystem_week7day4lab11.Service;

import lombok.RequiredArgsConstructor;
import org.example.blogsystem_week7day4lab11.Model.User;
import org.example.blogsystem_week7day4lab11.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public void addUser(User user) {
        userRepository.save(user);
    }

    public Integer updateUser(Integer userId, Integer id, User user) {
        if (!userId.equals(id)) {
            return -1;
        }

        User oldUser = userRepository.findUserById(id);
        if (oldUser == null) {
            return -2;
        }

        oldUser.setUsername(user.getUsername());
        oldUser.setPassword(user.getPassword());
        oldUser.setEmail(user.getEmail());
        oldUser.setRegistrationDate(user.getRegistrationDate());

        userRepository.save(oldUser);
        return 1;
    }

    public Integer deleteUser(Integer userId, Integer id) {
        if (!userId.equals(id)) {
            return -1;
        }

        User user = userRepository.findUserById(id);
        if (user == null) {
            return -2;
        }

        userRepository.delete(user);
        return 1;
    }

    public User findUserByEmailAndPassword(String email, String password) {
        return userRepository.findUserByEmailAndPassword(email, password);
    }

    public List<User> searchUsersByUsernameKeyword(String username) {
        return userRepository.searchUsersByUsernameKeyword(username);
    }

    public List<User> findUsersByRegistrationDateBefore(LocalDateTime registrationDate) {
        return userRepository.findUsersByRegistrationDateBefore(registrationDate);
    }
}
