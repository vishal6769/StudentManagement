package com.student;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/searchStudent")
public class SearchStudent extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/studentdb";
    private static final String JDBC_USER = "studentuser";
    private static final String JDBC_PASSWORD = "1234";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idStr = request.getParameter("id");
        int id;
        try {
            id = Integer.parseInt(idStr);
        } catch (NumberFormatException e) {
            request.setAttribute("message", "Invalid ID value.");
            request.getRequestDispatcher("result.jsp").forward(request, response);
            return;
        }

        String sql = "SELECT id, name, age, grade FROM students WHERE id = ?";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new ServletException("MySQL driver not found", e);
        }

        try (Connection conn = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    request.setAttribute("studentId", rs.getInt("id"));
                    request.setAttribute("studentName", rs.getString("name"));
                    request.setAttribute("studentAge", rs.getInt("age"));
                    request.setAttribute("studentGrade", rs.getString("grade"));
                } else {
                    request.setAttribute("message", "Student not found.");
                }
            }
        } catch (SQLException e) {
            request.setAttribute("message", "Database error: " + e.getMessage());
        }

        request.getRequestDispatcher("result.jsp").forward(request, response);
    }
}
