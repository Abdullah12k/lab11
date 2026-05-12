package com.example.lab11.Service;

import com.example.lab11.Api.ApiException;
import com.example.lab11.Model.User;
import com.example.lab11.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public List<User> getUsers() {
        return userRepository.findAll();
    }

    public void addUser(User user){
        if (userRepository.findUserByUsername(user.getUsername()) != null ){
            throw  new ApiException("username is used");
        }
        if (userRepository.findUserByEmail(user.getEmail()) != null ){
            throw  new ApiException("email is used");
        }
        userRepository.save(user);
    }

    public void updateUser(Integer id, User user){
        User oldUser = userRepository.findUserById(id);
        if (oldUser == null){
            throw new ApiException("user not found");
        }
        oldUser.setUsername(user.getUsername());
        oldUser.setPassword(user.getPassword());
        oldUser.setEmail(user.getEmail());
        userRepository.save(oldUser);
    }

    public void deleteUser(Integer id){
        User delete = userRepository.findUserById(id);
        if (delete == null){
            throw new ApiException("user not found");
        }
        userRepository.delete(delete);
    }
    public User getUserByUsername(String username) {
        User user = userRepository.findUserByUsername(username);
        if (user == null){
            throw new ApiException("user not found");
        }
        return user;
    }

    public List<User> getUsersByRegistrationDateBetween(LocalDate start, LocalDate end) {
        List<User> users = userRepository.findUsersByRegistrationDateBetween(start, end);
        if (users.isEmpty()){
            throw new ApiException("no users found in this date range");
        }
        return users;
    }

    public List<User> getUsersWithNoPosts() {
        List<User> users = userRepository.findUsersWithNoPosts();
        if (users.isEmpty()){
            throw new ApiException("no user found with no posts");
        }
        return users;
    }
}
