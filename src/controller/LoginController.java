package controller;

import service.AuthService;
import model.Student;
import dao.StudentDAO;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

import java.io.*;
import java.net.InetSocketAddress;
import java.net.URI;
import java.util.List;

public class LoginController {

    public static void main(String[] args) throws Exception {

        HttpServer server = HttpServer.create(new InetSocketAddress(9090), 0);

        server.createContext("/login", new LoginHandler());
        server.createContext("/addStudent", new AddStudentHandler());
        server.createContext("/getStudents", new GetStudentsHandler());
        server.createContext("/deleteStudent", new DeleteStudentHandler());
        server.createContext("/updateStudent", new UpdateStudentHandler());
        server.createContext("/getStudent", new GetStudentHandler()); // NEW

        server.setExecutor(null);
        server.start();

        System.out.println("Server started at http://localhost:9090");
    }

    // ================= LOGIN =================
    static class LoginHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {

            addCors(exchange);

            if (exchange.getRequestMethod().equalsIgnoreCase("OPTIONS")) {
                exchange.sendResponseHeaders(200, -1);
                return;
            }

            if (exchange.getRequestMethod().equalsIgnoreCase("POST")) {

                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(exchange.getRequestBody()));

                String body = reader.readLine();

                String username = "";
                String password = "";

                if (body != null) {
                    String[] params = body.split("&");
                    username = params[0].split("=")[1];
                    password = params[1].split("=")[1];
                }

                AuthService auth = new AuthService();
                String result = auth.login(username, password);

                String response = result;

                // send student id also
                if (result.equals("student")) {
                    response = "student:" + username;
                }

                sendResponse(exchange, response);
            }
        }
    }

    // ================= ADD STUDENT =================
    static class AddStudentHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {

            addCors(exchange);

            if (exchange.getRequestMethod().equalsIgnoreCase("OPTIONS")) {
                exchange.sendResponseHeaders(200, -1);
                return;
            }

            if (exchange.getRequestMethod().equalsIgnoreCase("POST")) {

                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(exchange.getRequestBody()));

                String body = reader.readLine();

                int id = 0;
                String name = "", email = "", course = "", password = "";
                double percentage = 0;

                if (body != null) {
                    String[] params = body.split("&");

                    id = Integer.parseInt(params[0].split("=")[1]);
                    name = params[1].split("=")[1];
                    email = params[2].split("=")[1];
                    course = params[3].split("=")[1];
                    percentage = Double.parseDouble(params[4].split("=")[1]);
                    password = params[5].split("=")[1];
                }

                Student s = new Student(id, name, email, course, percentage, password);

                StudentDAO dao = new StudentDAO();
                boolean result = dao.addStudent(s);

                sendResponse(exchange, result ? "success" : "fail");
            }
        }
    }

    // ================= GET ALL STUDENTS =================
    static class GetStudentsHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {

            addCors(exchange);

            if (exchange.getRequestMethod().equalsIgnoreCase("OPTIONS")) {
                exchange.sendResponseHeaders(200, -1);
                return;
            }

            if (exchange.getRequestMethod().equalsIgnoreCase("GET")) {

                StudentDAO dao = new StudentDAO();
                List<Student> list = dao.getAllStudents();

                StringBuilder json = new StringBuilder("[");
                for (int i = 0; i < list.size(); i++) {
                    Student s = list.get(i);

                    json.append("{")
                        .append("\"id\":").append(s.getId()).append(",")
                        .append("\"name\":\"").append(s.getName()).append("\",")
                        .append("\"email\":\"").append(s.getEmail()).append("\",")
                        .append("\"course\":\"").append(s.getCourse()).append("\",")
                        .append("\"percentage\":").append(s.getPercentage()).append(",")
                        .append("\"password\":\"").append(s.getPassword()).append("\"")
                        .append("}");

                    if (i != list.size() - 1) json.append(",");
                }
                json.append("]");

                sendResponse(exchange, json.toString());
            }
        }
    }

    // ================= GET SINGLE STUDENT =================
    static class GetStudentHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {

            addCors(exchange);

            if (exchange.getRequestMethod().equalsIgnoreCase("OPTIONS")) {
                exchange.sendResponseHeaders(200, -1);
                return;
            }

            if (exchange.getRequestMethod().equalsIgnoreCase("GET")) {

                URI uri = exchange.getRequestURI();
                String query = uri.getQuery(); // id=101

                int id = Integer.parseInt(query.split("=")[1]);

                StudentDAO dao = new StudentDAO();
                Student s = dao.getStudentById(id);

                String json = "{"
                        + "\"id\":" + s.getId() + ","
                        + "\"name\":\"" + s.getName() + "\","
                        + "\"email\":\"" + s.getEmail() + "\","
                        + "\"course\":\"" + s.getCourse() + "\","
                        + "\"percentage\":" + s.getPercentage()
                        + "}";

                sendResponse(exchange, json);
            }
        }
    }

    // ================= DELETE =================
    static class DeleteStudentHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {

            addCors(exchange);

            if (exchange.getRequestMethod().equalsIgnoreCase("OPTIONS")) {
                exchange.sendResponseHeaders(200, -1);
                return;
            }

            if (exchange.getRequestMethod().equalsIgnoreCase("POST")) {

                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(exchange.getRequestBody()));

                String body = reader.readLine();

                int id = Integer.parseInt(body.split("=")[1]);

                StudentDAO dao = new StudentDAO();
                boolean result = dao.deleteStudent(id);

                sendResponse(exchange, result ? "deleted" : "fail");
            }
        }
    }

    // ================= UPDATE =================
    static class UpdateStudentHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {

            addCors(exchange);

            if (exchange.getRequestMethod().equalsIgnoreCase("OPTIONS")) {
                exchange.sendResponseHeaders(200, -1);
                return;
            }

            if (exchange.getRequestMethod().equalsIgnoreCase("POST")) {

                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(exchange.getRequestBody()));

                String body = reader.readLine();
                String[] p = body.split("&");

                int id = Integer.parseInt(p[0].split("=")[1]);
                String name = p[1].split("=")[1];
                String email = p[2].split("=")[1];
                String course = p[3].split("=")[1];
                double percentage = Double.parseDouble(p[4].split("=")[1]);
                String password = p[5].split("=")[1];

                Student s = new Student(id, name, email, course, percentage, password);

                StudentDAO dao = new StudentDAO();
                boolean result = dao.updateStudent(s);

                sendResponse(exchange, result ? "updated" : "fail");
            }
        }
    }

    // ================= COMMON =================
    private static void addCors(HttpExchange exchange) {
        exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "POST, GET, OPTIONS");
        exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");
    }

    private static void sendResponse(HttpExchange exchange, String response) throws IOException {
        exchange.sendResponseHeaders(200, response.length());
        OutputStream os = exchange.getResponseBody();
        os.write(response.getBytes());
        os.close();
    }
}