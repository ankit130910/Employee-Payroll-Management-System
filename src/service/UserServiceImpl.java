package service;

import dao.UserDAO;
import dao.UserDAOImpl;
import model.User;

public class UserServiceImpl implements UserService{
    private UserDAO userDAO = new UserDAOImpl();

    @Override
    public User login(String username, String password) {
        if (username == null || username.isEmpty() || password == null || password.isEmpty()){
            System.out.println("Username or Password cannot be empty");
            return null;
        }
        return userDAO.login(username,password);
    }

    private boolean validateusername(String username){
        if (username.length() < 4 || username.length() > 20) {
            System.out.println("Length of username should not be less than 4");
            return false;
        }
        if (!username.matches("^[A-Za-z][A-Za-z0-9_]*$")) {
            System.out.println("Username must start with a letter and contain only letters, numbers, underscore");
            return false;
        }
        return true;
    }
    private boolean validatePassword(String password){
        if (password.length() < 8) {
            System.out.println("Password must be at least 8 characters long");
            return false;
        }

        if (!password.matches(".*[A-Z].*")) {
            System.out.println("Password must contain at least one uppercase letter");
            return false;
        }

        if (!password.matches(".*[a-z].*")) {
            System.out.println("Password must contain at least one lowercase letter");
            return false;
        }

        if (!password.matches(".*\\d.*")) {
            System.out.println("Password must contain at least one digit");
            return false;
        }

        if (!password.matches(".*[@#$%^&+=!].*")) {
            System.out.println("Password must contain at least one special character");
            return false;
        }

        if (password.contains(" ")) {
            System.out.println("Password cannot contain spaces");
            return false;
        }
        return true;
    }
    @Override
    public void createUser(String username, String password, String role) {
        if (username == null || username.trim().isEmpty()) {
            System.out.println("Username cannot be empty");
            return;
        }

        if (password == null || password.trim().isEmpty()) {
            System.out.println("Password cannot be empty");
            return;
        }

        if (role == null || role.trim().isEmpty()) {
            System.out.println("Role cannot be empty");
            return;
        } else if (!role.trim().equalsIgnoreCase("admin")) {
            System.out.println("This Role is not supported");
            return;
        }

        if (!(validateusername(username) && validatePassword(password))) {
            return;
        }

        try {
            User user = new User();
            user.setUsername(username.trim());
            user.setPassword(password.trim());
            user.setRole(role.trim().toUpperCase());

            userDAO.createUser(user);

            System.out.println("User created successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
