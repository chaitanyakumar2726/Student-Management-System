package com.sms.dao;

import com.sms.model.Student;
import com.sms.util.DBUtil;

import javax.servlet.ServletContext;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public static void addStudent(ServletContext ctx, Student s) throws Exception {
        try (Connection conn = DBUtil.getConnection(ctx)) {
            String sql = "INSERT INTO students(name,email,course) VALUES(?,?,?)";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, s.getName());
                ps.setString(2, s.getEmail());
                ps.setString(3, s.getCourse());
                ps.executeUpdate();
            }
        }
    }

    public static List<Student> getAllStudents(ServletContext ctx) throws Exception {
        List<Student> list = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection(ctx)) {
            String sql = "SELECT id,name,email,course FROM students ORDER BY id DESC";
            try (Statement st = conn.createStatement();
                 ResultSet rs = st.executeQuery(sql)) {
                while (rs.next()) {
                    Student s = new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("course")
                    );
                    list.add(s);
                }
            }
        }
        return list;
    }

    public static Student getStudentById(ServletContext ctx, int id) throws Exception {
        try (Connection conn = DBUtil.getConnection(ctx)) {
            String sql = "SELECT id,name,email,course FROM students WHERE id = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return new Student(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("course")
                        );
                    } else return null;
                }
            }
        }
    }

    public static void updateStudent(ServletContext ctx, Student s) throws Exception {
        try (Connection conn = DBUtil.getConnection(ctx)) {
            String sql = "UPDATE students SET name=?, email=?, course=? WHERE id=?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, s.getName());
                ps.setString(2, s.getEmail());
                ps.setString(3, s.getCourse());
                ps.setInt(4, s.getId());
                ps.executeUpdate();
            }
        }
    }

    public static void deleteStudent(ServletContext ctx, int id) throws Exception {
        try (Connection conn = DBUtil.getConnection(ctx)) {
            String sql = "DELETE FROM students WHERE id = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                ps.executeUpdate();
            }
        }
    }
}
