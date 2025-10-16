package com.bac.accommodation.dao;

import com.bac.accommodation.model.Student;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    private DataSource dataSource;

    public StudentDAO() {
        try {
            Context ctx = new InitialContext();
            dataSource = (DataSource) ctx.lookup("java:comp/env/jdbc/accommodationdb");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean insertStudent(Student s) {
        String sql = "INSERT INTO students (studentId, firstName, lastName, gender, nextOfKin, contact, physicalAddress, postalAddress, programme) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, s.getStudentId());
            ps.setString(2, s.getFirstName());
            ps.setString(3, s.getLastName());
            ps.setString(4, s.getGender());
            ps.setString(5, s.getNextOfKin());
            ps.setString(6, s.getContact());
            ps.setString(7, s.getPhysicalAddress());
            ps.setString(8, s.getPostalAddress());
            ps.setString(9, s.getProgramme());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students ORDER BY id DESC";
        try (Connection conn = dataSource.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Student s = new Student();
                s.setStudentId(rs.getString("studentId"));
                s.setFirstName(rs.getString("firstName"));
                s.setLastName(rs.getString("lastName"));
                s.setGender(rs.getString("gender"));
                s.setNextOfKin(rs.getString("nextOfKin"));
                s.setContact(rs.getString("contact"));
                s.setPhysicalAddress(rs.getString("physicalAddress"));
                s.setPostalAddress(rs.getString("postalAddress"));
                s.setProgramme(rs.getString("programme"));
                list.add(s);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}

