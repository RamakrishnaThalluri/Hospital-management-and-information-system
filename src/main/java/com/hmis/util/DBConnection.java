package com.hmis.util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Utility class to provide PostgreSQL database connections.
 */
public final class DBConnection {
    private static final Properties PROPS = new Properties();

    static {
        try (InputStream input = DBConnection.class.getClassLoader().getResourceAsStream("db.properties")) {
            if (input == null) {
                throw new IllegalStateException("db.properties file not found in classpath.");
            }
            PROPS.load(input);
            Class.forName("org.postgresql.Driver");
        } catch (IOException | ClassNotFoundException ex) {
            throw new RuntimeException("Failed to initialize DB configuration.", ex);
        }
    }

    private DBConnection() {
        // Prevent instantiation.
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                PROPS.getProperty("db.url"),
                PROPS.getProperty("db.username"),
                PROPS.getProperty("db.password")
        );
    }
}
