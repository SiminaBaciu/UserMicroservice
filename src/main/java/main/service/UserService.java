package main.service;

import main.model.User;

import java.util.List;

public interface UserService {
    public User insertUser(User user);
    public User getUserById(Long id);
    public User getByUsername(String username);
    public void deleteUser(Long id);
    public User updateUser(User user);
    public List<User> getAllUsers();
    public void deleteAll(List<User> users);
    public List<User> getUsersByRole(Long roleId);
    Long getUserIdByUsername(String username);
}
