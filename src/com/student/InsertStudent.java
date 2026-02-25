package com.student;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

@WebServlet("/insertStudent")
@MultipartConfig
public class InsertStudent extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/studentdb";
    private static final String JDBC_USER = "studentuser";
    private static final String JDBC_PASSWORD = "1234";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idStr = request.getParameter("id");
        String name = request.getParameter("name");
        String ageStr = request.getParameter("age");
        String grade = request.getParameter("grade");

        int id;
        int age;
        try {
            id = Integer.parseInt(idStr);
            age = Integer.parseInt(ageStr);
        } catch (NumberFormatException e) {
            request.setAttribute("message", "Invalid numeric values for ID or Age.");
            request.getRequestDispatcher("result.jsp").forward(request, response);
            return;
        }

        Part photoPart = request.getPart("photo");
        InputStream photoStream = null;
        if (photoPart != null && photoPart.getSize() > 0) {
            photoStream = photoPart.getInputStream();
        }

        String sql = "INSERT INTO students (id, name, age, grade, photo) VALUES (?, ?, ?, ?, ?)";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new ServletException("MySQL driver not found", e);
        }

        try (Connection conn = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.setString(2, name);
            stmt.setInt(3, age);
            stmt.setString(4, grade);
            if (photoStream != null) {
                stmt.setBlob(5, photoStream);
            } else {
                stmt.setNull(5, java.sql.Types.BLOB);
            }

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                request.setAttribute("message", "Student inserted successfully.");
            } else {
                request.setAttribute("message", "Failed to insert student.");
            }
        } catch (SQLException e) {
            request.setAttribute("message", "Database error: " + e.getMessage());
        }

        request.getRequestDispatcher("result.jsp").forward(request, response);
    }
}
