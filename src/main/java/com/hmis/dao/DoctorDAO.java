package com.hmis.dao;

import com.hmis.model.Doctor;
import com.hmis.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO class for doctor CRUD operations.
 */
public class DoctorDAO {

    public List<Doctor> getAllDoctors() throws SQLException {
        List<Doctor> list = new ArrayList<>();
        String sql = "SELECT id, doctor_code, full_name, specialization, phone, email, consultation_fee, availability FROM doctors ORDER BY id DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapDoctor(rs));
            }
        }
        return list;
    }

    public boolean create(Doctor doctor) throws SQLException {
        String sql = "INSERT INTO doctors(doctor_code, full_name, specialization, phone, email, consultation_fee, availability) VALUES(?,?,?,?,?,?,?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, doctor.getDoctorCode());
            ps.setString(2, doctor.getFullName());
            ps.setString(3, doctor.getSpecialization());
            ps.setString(4, doctor.getPhone());
            ps.setString(5, doctor.getEmail());
            ps.setBigDecimal(6, doctor.getConsultationFee());
            ps.setString(7, doctor.getAvailability());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean update(Doctor doctor) throws SQLException {
        String sql = "UPDATE doctors SET full_name=?, specialization=?, phone=?, email=?, consultation_fee=?, availability=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, doctor.getFullName());
            ps.setString(2, doctor.getSpecialization());
            ps.setString(3, doctor.getPhone());
            ps.setString(4, doctor.getEmail());
            ps.setBigDecimal(5, doctor.getConsultationFee());
            ps.setString(6, doctor.getAvailability());
            ps.setInt(7, doctor.getId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM doctors WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    public List<Doctor> getDoctorsForDropdown() throws SQLException {
        List<Doctor> doctors = new ArrayList<>();
        String sql = "SELECT id, full_name FROM doctors ORDER BY full_name";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Doctor doctor = new Doctor();
                doctor.setId(rs.getInt("id"));
                doctor.setFullName(rs.getString("full_name"));
                doctors.add(doctor);
            }
        }
        return doctors;
    }

    private Doctor mapDoctor(ResultSet rs) throws SQLException {
        Doctor doctor = new Doctor();
        doctor.setId(rs.getInt("id"));
        doctor.setDoctorCode(rs.getString("doctor_code"));
        doctor.setFullName(rs.getString("full_name"));
        doctor.setSpecialization(rs.getString("specialization"));
        doctor.setPhone(rs.getString("phone"));
        doctor.setEmail(rs.getString("email"));
        doctor.setConsultationFee(rs.getBigDecimal("consultation_fee"));
        doctor.setAvailability(rs.getString("availability"));
        return doctor;
    }
}
