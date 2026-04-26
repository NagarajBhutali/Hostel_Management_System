package com.dao;
import com.model.Student;
import java.sql.*;
import java.util.*;

public class HostelDAO {

    public boolean addStudent(Student s) throws SQLException {
        String sql = "INSERT INTO HostelStudents (StudentName,RoomNumber,AdmissionDate,FeesPaid,PendingFees) VALUES(?,?,?,?,?)";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.getStudentName()); ps.setString(2, s.getRoomNumber());
            ps.setDate(3, s.getAdmissionDate()); ps.setDouble(4, s.getFeesPaid()); ps.setDouble(5, s.getPendingFees());
            return ps.executeUpdate() > 0;
        }
    }

    public List<Student> getAllStudents() throws SQLException {
        List<Student> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM HostelStudents ORDER BY StudentID");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }

    public Student getStudentByID(int id) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM HostelStudents WHERE StudentID=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) { if (rs.next()) return mapRow(rs); }
        }
        return null;
    }

    public boolean updateStudent(Student s) throws SQLException {
        String sql = "UPDATE HostelStudents SET StudentName=?,RoomNumber=?,AdmissionDate=?,FeesPaid=?,PendingFees=? WHERE StudentID=?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.getStudentName()); ps.setString(2, s.getRoomNumber());
            ps.setDate(3, s.getAdmissionDate()); ps.setDouble(4, s.getFeesPaid());
            ps.setDouble(5, s.getPendingFees()); ps.setInt(6, s.getStudentID());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteStudent(int id) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("DELETE FROM HostelStudents WHERE StudentID=?")) {
            ps.setInt(1, id); return ps.executeUpdate() > 0;
        }
    }

    public List<Student> getStudentsWithPendingFees() throws SQLException {
        List<Student> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM HostelStudents WHERE PendingFees>0 ORDER BY PendingFees DESC");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }

    public List<Student> getStudentsByRoom(String room) throws SQLException {
        List<Student> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM HostelStudents WHERE RoomNumber=? ORDER BY StudentName")) {
            ps.setString(1, room);
            try (ResultSet rs = ps.executeQuery()) { while (rs.next()) list.add(mapRow(rs)); }
        }
        return list;
    }

    public List<Student> getStudentsByDateRange(Date from, Date to) throws SQLException {
        List<Student> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM HostelStudents WHERE AdmissionDate BETWEEN ? AND ? ORDER BY AdmissionDate")) {
            ps.setDate(1, from); ps.setDate(2, to);
            try (ResultSet rs = ps.executeQuery()) { while (rs.next()) list.add(mapRow(rs)); }
        }
        return list;
    }

    private Student mapRow(ResultSet rs) throws SQLException {
        Student s = new Student();
        s.setStudentID(rs.getInt("StudentID")); s.setStudentName(rs.getString("StudentName"));
        s.setRoomNumber(rs.getString("RoomNumber")); s.setAdmissionDate(rs.getDate("AdmissionDate"));
        s.setFeesPaid(rs.getDouble("FeesPaid")); s.setPendingFees(rs.getDouble("PendingFees"));
        return s;
    }
}
