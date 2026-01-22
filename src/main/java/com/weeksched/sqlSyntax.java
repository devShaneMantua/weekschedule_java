
/* ===== Example CRUD syntax ( FOR GUIDE ONLY ) ===== */

package com.weeksched;

import java.sql.*;

public class sqlSyntax {

    Connection conn = DBConnection.getConnection();

    // INSERT example
    public  void insertStudent(String name, String email) {
        String sql = "INSERT INTO students (name, email) VALUES (?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, name);
            stmt.setString(2, email);
            stmt.executeUpdate();
            System.out.println("✅ Inserted student: " + name);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // SELECT ALL
    public void selectAllStudents() {
        String sql = "SELECT id, name, email FROM students";
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String email = rs.getString("email");
                System.out.println(id + " | " + name + " | " + email);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // SELECT ONE (by id)
    public void selectOneStudent(int studentId) {
        String sql = "SELECT id, name, email FROM students WHERE id=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, studentId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt("id");
                    String name = rs.getString("name");
                    String email = rs.getString("email");
                    System.out.println("Found → " + id + " | " + name + " | " + email);
                } else {
                    System.out.println("❌ No student found with id: " + studentId);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // UPDATE example
    public void updateStudentEmail(int studentId, String newEmail) {
        String sql = "UPDATE students SET email=? WHERE id=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, newEmail);
            stmt.setInt(2, studentId);
            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Updated student ID " + studentId);
            } else {
                System.out.println("❌ No student found to update with ID " + studentId);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE example
    public void deleteStudent(int studentId) {
        String sql = "DELETE FROM students WHERE id=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, studentId);
            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("🗑️ Deleted student ID " + studentId);
            } else {
                System.out.println("❌ No student found to delete with ID " + studentId);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

