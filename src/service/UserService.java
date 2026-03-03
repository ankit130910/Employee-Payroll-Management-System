package service;

import model.User;

public interface UserService {
    User login(String username, String password);
    void createUser(String username, String password, String role);
}
