package com.hmis.dao;

import com.hmis.model.Patient;
import com.hmis.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO class for patient CRUD operations.
 */
public class PatientDAO {

    public List<Patient> getAllPatients() throws SQLException {
        List<Patient> list = new ArrayList<>();
        String sql = "SELECT id, patient_code, full_name, gender, age, phone, address, blood_group, emergency_contact FROM patients ORDER BY id DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapPatient(rs));
            }
        }
        return list;
    }

    public boolean create(Patient patient) throws SQLException {
        String sql = "INSERT INTO patients(patient_code, full_name, gender, age, phone, address, blood_group, emergency_contact) VALUES(?,?,?,?,?,?,?,?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, patient.getPatientCode());
            ps.setString(2, patient.getFullName());
            ps.setString(3, patient.getGender());
            ps.setInt(4, patient.getAge());
            ps.setString(5, patient.getPhone());
            ps.setString(6, patient.getAddress());
            ps.setString(7, patient.getBloodGroup());
            ps.setString(8, patient.getEmergencyContact());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean update(Patient patient) throws SQLException {
        String sql = "UPDATE patients SET full_name=?, gender=?, age=?, phone=?, address=?, blood_group=?, emergency_contact=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, patient.getFullName());
            ps.setString(2, patient.getGender());
            ps.setInt(3, patient.getAge());
            ps.setString(4, patient.getPhone());
            ps.setString(5, patient.getAddress());
            ps.setString(6, patient.getBloodGroup());
            ps.setString(7, patient.getEmergencyContact());
            ps.setInt(8, patient.getId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM patients WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    public List<Patient> getPatientsForDropdown() throws SQLException {
        List<Patient> patients = new ArrayList<>();
        String sql = "SELECT id, full_name FROM patients ORDER BY full_name";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Patient p = new Patient();
                p.setId(rs.getInt("id"));
                p.setFullName(rs.getString("full_name"));
                patients.add(p);
            }
        }
        return patients;
    }

    private Patient mapPatient(ResultSet rs) throws SQLException {
        Patient patient = new Patient();
        patient.setId(rs.getInt("id"));
        patient.setPatientCode(rs.getString("patient_code"));
        patient.setFullName(rs.getString("full_name"));
        patient.setGender(rs.getString("gender"));
        patient.setAge(rs.getInt("age"));
        patient.setPhone(rs.getString("phone"));
        patient.setAddress(rs.getString("address"));
        patient.setBloodGroup(rs.getString("blood_group"));
        patient.setEmergencyContact(rs.getString("emergency_contact"));
        return patient;
    }
}
