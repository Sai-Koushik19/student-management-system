package dao;

import model.Student;
import java.util.List;

public class TestStudentDAO {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        // 🔹 ADD STUDENT
        Student s = new Student(105, "Koushik", "koushik@gmail.com", "CSE", 91.2, "koushik123");

        boolean addResult = dao.addStudent(s);

        System.out.println(addResult ? "Student Added ✅" : "Add Failed ❌");


        // 🔹 GET ALL STUDENTS
        System.out.println("\n--- Student List ---");

        List<Student> students = dao.getAllStudents();

        for (Student st : students) {
            System.out.println(
                st.getId() + " | " +
                st.getName() + " | " +
                st.getEmail() + " | " +
                st.getCourse() + " | " +
                st.getPercentage()
            );
        }


        // 🔹 UPDATE STUDENT
        Student updated = new Student(105, "Koushik Updated", "koushik@gmail.com", "CSE", 95.0, "koushik123");

        boolean updateResult = dao.updateStudent(updated);

        System.out.println(updateResult ? "\nUpdated Successfully ✅" : "\nUpdate Failed ❌");


        // 🔹 DELETE STUDENT
        boolean deleteResult = dao.deleteStudent(105);

        System.out.println(deleteResult ? "Deleted Successfully ✅" : "Delete Failed ❌");
    }
}