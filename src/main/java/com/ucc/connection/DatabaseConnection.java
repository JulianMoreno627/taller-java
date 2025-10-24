package com.ucc.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    // Parámetros de conexión a la base de datos
    private static final String DB_URL = "jdbc:mysql://localhost:3306/sakila?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "1138524433Dr.mysql";

    // Instancia de conexión única
    private static Connection dbConnection;

    // Método que retorna la conexión activa o crea una nueva si no existe
    public static Connection getInstanceConnection() throws SQLException {
        if (dbConnection == null || dbConnection.isClosed()) {
            dbConnection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
        }
        return dbConnection;
    }
}
