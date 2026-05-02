package service;

import db.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AuthService {

    public String login(String username, String password) {

        try {
            Connection con = DBConnection.getConnection();

            // 🔹 Check Admin
            String adminQuery = "SELECT * FROM admin WHERE username=? AND password=?";
            PreparedStatement ps1 = con.prepareStatement(adminQuery);

            ps1.setString(1, username);
            ps1.setString(2, password);

            ResultSet rs1 = ps1.executeQuery();

            if (rs1.next()) {
                return "admin";
            }

            // 🔹 Check Student ONLY if numeric
            if (username.matches("\\d+")) {

                String studentQuery = "SELECT * FROM students WHERE id=? AND password=?";
                PreparedStatement ps2 = con.prepareStatement(studentQuery);

                ps2.setInt(1, Integer.parseInt(username));
                ps2.setString(2, password);

                ResultSet rs2 = ps2.executeQuery();

                if (rs2.next()) {
                    return "student";
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return "invalid";
    }
}