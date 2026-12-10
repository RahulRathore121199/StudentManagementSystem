

package com.sms.dao;

import java.sql.*;
import java.util.*;

import com.sms.model.Student;
import com.sms.util.DBConnection;

public class StudentDAO {

    private static final String INSERT =
            "INSERT INTO students(std_name,std_email,std_mobile,std_address,std_course) VALUES(?,?,?,?,?)";

    private static final String SELECT_ALL =
            "SELECT * FROM students";

    private static final String DELETE =
            "DELETE FROM students WHERE std_id=?";

    private static final String SELECT_BY_ID =
            "SELECT * FROM students WHERE std_id=?";

    private static final String UPDATE =
            "UPDATE students SET std_name=?,std_email=?,std_mobile=?,std_address=?,std_course=? WHERE std_id=?";

    public void insertStudent(Student student) {

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT)) {

            ps.setString(1, student.getStdName());
            ps.setString(2, student.getStdEmail());
            ps.setString(3, student.getStdMobile());
            ps.setString(4, student.getStdAddress());
            ps.setString(5, student.getStdCourse());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Student> selectAllStudents() {

        List<Student> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_ALL)) {

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Student s = new Student();

                s.setStdId(rs.getInt("std_id"));
                s.setStdName(rs.getString("std_name"));
                s.setStdEmail(rs.getString("std_email"));
                s.setStdMobile(rs.getString("std_mobile"));
                s.setStdAddress(rs.getString("std_address"));
                s.setStdCourse(rs.getString("std_course"));

                list.add(s);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public Student selectStudent(int id) {

        Student s = null;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_BY_ID)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                s = new Student();

                s.setStdId(rs.getInt("std_id"));
                s.setStdName(rs.getString("std_name"));
                s.setStdEmail(rs.getString("std_email"));
                s.setStdMobile(rs.getString("std_mobile"));
                s.setStdAddress(rs.getString("std_address"));
                s.setStdCourse(rs.getString("std_course"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return s;
    }

    public void updateStudent(Student s) {

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(UPDATE)) {

            ps.setString(1, s.getStdName());
            ps.setString(2, s.getStdEmail());
            ps.setString(3, s.getStdMobile());
            ps.setString(4, s.getStdAddress());
            ps.setString(5, s.getStdCourse());
            ps.setInt(6, s.getStdId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteStudent(int id) {

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(DELETE)) {

            ps.setInt(1, id);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}