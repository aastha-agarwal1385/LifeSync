package service;

import db.DBConnection;
import model.User;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class UserService {

    public void registerUser(User user) {

        String query =
                "INSERT INTO users (username, email, password) VALUES (?, ?, ?)";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(query);

            preparedStatement.setString(1, user.getUsername());
            preparedStatement.setString(2, user.getEmail());
            preparedStatement.setString(3, user.getPassword());

            preparedStatement.executeUpdate();

            System.out.println("User Registered Successfully!");

        } catch (Exception e) {

            System.out.println("Registration Failed!");
            e.printStackTrace();
        }
    }
    public boolean loginUser(String username, String password) {

        String query =
                "SELECT * FROM users WHERE username = ? AND password = ?";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(query);

            preparedStatement.setString(1, username);
            preparedStatement.setString(2, password);

            ResultSet resultSet = preparedStatement.executeQuery();

            return resultSet.next();

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }
}

