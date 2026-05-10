package com.mycompany.education;

import javax.swing.table.DefaultTableModel;

public class DatabaseHelper {
    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=education_db;encrypt=false";
    private static final String USER = "sa";
    private static final String PASSWORD = "123456"; 

    public static String[] loginUser(String username, String password) {
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD)) {
            String query = "SELECT role, name FROM Users WHERE username=? AND password=?";
            try (java.sql.PreparedStatement pstmt = conn.prepareStatement(query)) {
                pstmt.setString(1, username);
                pstmt.setString(2, password);
                java.sql.ResultSet rs = pstmt.executeQuery();
                if (rs.next()) {
                    return new String[]{rs.getString("role"), rs.getString("name")};
                }
            }
        } catch (Exception e) {}
        return null;
    }

    public static boolean registerUser(String username, String password, String role, String name) {
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD)) {
            String query = "INSERT INTO Users (user_id, username, password, role, name) VALUES (?, ?, ?, ?, ?)";
            try (java.sql.PreparedStatement pstmt = conn.prepareStatement(query)) {
                pstmt.setString(1, "U-" + java.util.UUID.randomUUID().toString().substring(0, 6));
                pstmt.setString(2, username);
                pstmt.setString(3, password);
                pstmt.setString(4, role);
                pstmt.setString(5, name);
                return pstmt.executeUpdate() > 0;
            }
        } catch (Exception e) {}
        return false;
    }

    public static boolean addCourse(String courseName, String courseCode, int maxStudents, String doctorName) {
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD)) {
            String checkQuery = "SELECT COUNT(*) FROM Courses WHERE course_code = ?";
            try (java.sql.PreparedStatement checkStmt = conn.prepareStatement(checkQuery)) {
                checkStmt.setString(1, courseCode);
                java.sql.ResultSet rsCheck = checkStmt.executeQuery();
                if (rsCheck.next() && rsCheck.getInt(1) > 0) return false;
            }

            String query = "INSERT INTO Courses (course_name, course_code, max_students, doctor_name) VALUES (?, ?, ?, ?)";
            try (java.sql.PreparedStatement pstmt = conn.prepareStatement(query)) {
                pstmt.setString(1, courseName);
                pstmt.setString(2, courseCode);
                pstmt.setInt(3, maxStudents);
                pstmt.setString(4, doctorName);
                return pstmt.executeUpdate() > 0;
            }
        } catch (Exception e) {}
        return false;
    }

    
    public static boolean deleteCourse(String courseCode, String doctorName) {
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD)) {
            int cId = -1;
            String q1 = "SELECT course_id FROM Courses WHERE course_code = ? AND doctor_name = ?";
            try(java.sql.PreparedStatement p1 = conn.prepareStatement(q1)) {
                p1.setString(1, courseCode);
                p1.setString(2, doctorName);
                java.sql.ResultSet rs = p1.executeQuery();
                if(rs.next()) cId = rs.getInt(1);
            }
            if(cId == -1) return false;

            String q2 = "DELETE FROM Enrollments WHERE course_id = ?";
            try(java.sql.PreparedStatement p2 = conn.prepareStatement(q2)) {
                p2.setInt(1, cId);
                p2.executeUpdate();
            }

            String q3 = "DELETE FROM Courses WHERE course_id = ?";
            try(java.sql.PreparedStatement p3 = conn.prepareStatement(q3)) {
                p3.setInt(1, cId);
                return p3.executeUpdate() > 0;
            }
        } catch (Exception e) {}
        return false;
    }

    
    public static boolean dropCourse(String studentName, String courseName) {
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD)) {
            String q = "DELETE FROM Enrollments WHERE student_name = ? AND course_id = (SELECT course_id FROM Courses WHERE course_name = ?)";
            try (java.sql.PreparedStatement pstmt = conn.prepareStatement(q)) {
                pstmt.setString(1, studentName);
                pstmt.setString(2, courseName);
                return pstmt.executeUpdate() > 0;
            }
        } catch (Exception e) {}
        return false;
    }

    public static boolean enrollStudent(String studentName, String courseCode) {
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD)) {
            String findQuery = "SELECT course_id FROM Courses WHERE course_code = ?";
            int courseId = -1;
            try (java.sql.PreparedStatement pstmt1 = conn.prepareStatement(findQuery)) {
                pstmt1.setString(1, courseCode);
                java.sql.ResultSet rs = pstmt1.executeQuery();
                if (rs.next()) courseId = rs.getInt("course_id");
            }
            if (courseId == -1) return false;

            String checkQuery = "SELECT COUNT(*) FROM Enrollments WHERE student_name = ? AND course_id = ?";
            try (java.sql.PreparedStatement checkStmt = conn.prepareStatement(checkQuery)) {
                checkStmt.setString(1, studentName);
                checkStmt.setInt(2, courseId);
                java.sql.ResultSet rsCheck = checkStmt.executeQuery();
                if (rsCheck.next() && rsCheck.getInt(1) > 0) return false;
            }

            String enrollQuery = "INSERT INTO Enrollments (student_name, course_id) VALUES (?, ?)";
            try (java.sql.PreparedStatement pstmt2 = conn.prepareStatement(enrollQuery)) {
                pstmt2.setString(1, studentName);
                pstmt2.setInt(2, courseId);
                return pstmt2.executeUpdate() > 0;
            }
        } catch (Exception e) {}
        return false;
    }

    public static boolean updateStudentGrade(String studentName, String courseName, String newGrade) {
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD)) {
            String updateQuery = "UPDATE Enrollments SET grade = ?, status = ? WHERE student_name = ? AND course_id = (SELECT course_id FROM Courses WHERE course_name = ?)";
            try (java.sql.PreparedStatement pstmt = conn.prepareStatement(updateQuery)) {
                pstmt.setString(1, newGrade);
                pstmt.setString(2, newGrade.equals("-") ? "In Progress" : "Completed");
                pstmt.setString(3, studentName);
                pstmt.setString(4, courseName);
                return pstmt.executeUpdate() > 0;
            }
        } catch (Exception e) {}
        return false;
    }

    public static DefaultTableModel getAvailableCourses() {
        String[] cols = {"Course Code", "Course Name", "Professor", "Max Seats"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
             java.sql.Statement stmt = conn.createStatement();
             java.sql.ResultSet rs = stmt.executeQuery("SELECT course_code, course_name, doctor_name, max_students FROM Courses")) {
            while (rs.next()) {
                model.addRow(new Object[]{rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4)});
            }
        } catch (Exception e) {}
        return model;
    }

    
    public static DefaultTableModel getDoctorCourses(String doctorName) {
        String[] cols = {"Course Code", "Course Name", "Max Seats"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD)) {
            String q = "SELECT course_code, course_name, max_students FROM Courses WHERE doctor_name = ?";
            try (java.sql.PreparedStatement pstmt = conn.prepareStatement(q)) {
                pstmt.setString(1, doctorName);
                java.sql.ResultSet rs = pstmt.executeQuery();
                while(rs.next()) {
                    model.addRow(new Object[]{rs.getString(1), rs.getString(2), rs.getString(3)});
                }
            }
        } catch (Exception e) {}
        return model;
    }

    public static DefaultTableModel getStudentGrades(String studentName) {
        String[] cols = {"Course", "Professor", "Status", "Grade"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD)) {
            String q = "SELECT c.course_name, c.doctor_name, e.status, e.grade FROM Enrollments e JOIN Courses c ON e.course_id = c.course_id WHERE e.student_name = ?";
            try (java.sql.PreparedStatement pstmt = conn.prepareStatement(q)) {
                pstmt.setString(1, studentName);
                java.sql.ResultSet rs = pstmt.executeQuery();
                while(rs.next()) {
                    model.addRow(new Object[]{rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4)});
                }
            }
        } catch (Exception e) {}
        return model;
    }

    public static DefaultTableModel getDoctorStudents(String doctorName) {
        String[] cols = {"Student Name", "Course", "Status", "Grade"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD)) {
            String q = "SELECT e.student_name, c.course_name, e.status, e.grade FROM Enrollments e JOIN Courses c ON e.course_id = c.course_id WHERE c.doctor_name = ?";
            try (java.sql.PreparedStatement pstmt = conn.prepareStatement(q)) {
                pstmt.setString(1, doctorName);
                java.sql.ResultSet rs = pstmt.executeQuery();
                while(rs.next()) {
                    model.addRow(new Object[]{rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4)});
                }
            }
        } catch (Exception e) {}
        return model;
    }
}