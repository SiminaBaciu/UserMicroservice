package main.service;

import main.exception.RoleNotFoundException;
import main.model.User;
import main.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;

    public User insertUser(User user) {
        return userRepository.save(user);
    }

    public User getUserById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("ID must not be null");
        }
        return userRepository.findById(id).orElse(null);
    }


    public User getByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new RoleNotFoundException("User not found with id" + id);
        }
        userRepository.deleteById(id);
    }


    public User updateUser(User user) {
        if (!userRepository.existsById(user.getId())) {
            throw new RoleNotFoundException("User not found with id" + user.getId());
        }
        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public void deleteAll(List<User> users) {
        userRepository.deleteAll(users);
    }

    public List<User> getUsersByRole(Long roleId) {
        List<User> empty = new ArrayList<>();
        List<User> users = userRepository.getUsersByRole(roleId);
        if (users.size() == 0) {
            return empty;
        }
        return users;
    }

    public Long getUserIdByUsername(String username){
        return userRepository.getUserIdByUsername(username);
    }
}
