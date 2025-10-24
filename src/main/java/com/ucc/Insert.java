package com.ucc;

import com.ucc.connection.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Insert {

    public static void main(String[] args) throws SQLException {

        String insertSQL = "INSERT INTO sakila.actor(first_name, last_name) VALUES (?, ?)";

        try (Connection connection = DatabaseConnection.getInstanceConnection();
             PreparedStatement statement = connection.prepareStatement(insertSQL)) {

            statement.setString(1, "Nombre Modificado");
            statement.setString(2, "Apellido Modificado");

            int registros = statement.executeUpdate();

            if (registros > 0) {
                System.out.println("✅ Actor agregado exitosamente.");
            }

        } catch (Exception ex) {
            System.out.println("❌ Error al conectar con la base de datos.");
        }
    }
}
