package model;
public class Student {

    private int id;
    private String name;
    private String email;
    private String course;
    private double percentage;
    private String password;

    // Constructor
    public Student(int id, String name, String email, String course, double percentage, String password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
        this.percentage = percentage;
        this.password = password;
    }

    // Default Constructor
    public Student() {}

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getCourse() {
        return course;
    }

    public double getPercentage() {
        return percentage;
    }

    public String getPassword() {
        return password;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public void setPercentage(double percentage) {
        this.percentage = percentage;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}