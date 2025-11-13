
package com.mycompany.iudgital_recursos_humanos.config;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionConfig {
     private static final String URL = "jdbc:mysql://localhost:3307/iudgital_recursos_humanos";
    private static final String USER = "root";
    private static final String PASSWORD = "Marzo2024*+"; 

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
