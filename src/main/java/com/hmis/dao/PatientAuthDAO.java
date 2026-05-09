package com.hmis.dao;

import com.hmis.model.PatientUser;
import com.hmis.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * DAO class for patient portal registration and login.
 */
public class PatientAuthDAO {

    public boolean registerPatient(
            String patientCode,
            String fullName,
            String gender,
            int age,
            String phone,
            String address,
            String bloodGroup,
            String emergencyContact,
            String email,
            String passwordHash
    ) throws SQLException {
        String patientSql = "INSERT INTO patients(patient_code, full_name, gender, age, phone, address, blood_group, emergency_contact) " +
                "VALUES(?,?,?,?,?,?,?,?) RETURNING id";
        String accountSql = "INSERT INTO patient_users(patient_id, email, password_hash) VALUES(?,?,?)";

        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement patientPs = conn.prepareStatement(patientSql)) {
                patientPs.setString(1, patientCode);
                patientPs.setString(2, fullName);
                patientPs.setString(3, gender);
                patientPs.setInt(4, age);
                patientPs.setString(5, phone);
                patientPs.setString(6, address);
                patientPs.setString(7, bloodGroup);
                patientPs.setString(8, emergencyContact);

                int patientId;
                try (ResultSet rs = patientPs.executeQuery()) {
                    if (!rs.next()) {
                        conn.rollback();
                        return false;
                    }
                    patientId = rs.getInt("id");
                }

                try (PreparedStatement accountPs = conn.prepareStatement(accountSql)) {
                    accountPs.setInt(1, patientId);
                    accountPs.setString(2, email);
                    accountPs.setString(3, passwordHash);
                    accountPs.executeUpdate();
                }

                conn.commit();
                return true;
            } catch (SQLException ex) {
                conn.rollback();
                throw ex;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }

    public PatientUser login(String email, String passwordHash) throws SQLException {
        String sql = "SELECT p.id AS patient_id, p.full_name, p.patient_code, pu.email " +
                "FROM patient_users pu " +
                "JOIN patients p ON pu.patient_id = p.id " +
                "WHERE pu.email = ? AND pu.password_hash = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setString(2, passwordHash);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    PatientUser patientUser = new PatientUser();
                    patientUser.setPatientId(rs.getInt("patient_id"));
                    patientUser.setFullName(rs.getString("full_name"));
                    patientUser.setPatientCode(rs.getString("patient_code"));
                    patientUser.setEmail(rs.getString("email"));
                    return patientUser;
                }
            }
        }
        return null;
    }
}
