package org.example.part9.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JdbcConfig {

    private final static  String URL = "jdbc:postgresql://localhost:5435/postgres";
    private final static  String USERNAME = "postgres";
    private final static  String PASSWORD = "123456";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}
