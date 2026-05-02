package controller;

import service.AuthService;

public class TestLogin {

    public static void main(String[] args) {

        AuthService auth = new AuthService();

        // 🔹 TEST ADMIN
        String result1 = auth.login("admin", "admin123");
        System.out.println("Admin Login: " + result1);

        // 🔹 TEST STUDENT
        String result2 = auth.login("101", "rahul123");
        System.out.println("Student Login: " + result2);

        // 🔹 INVALID
        String result3 = auth.login("xyz", "wrong");
        System.out.println("Invalid Login: " + result3);
    }
}