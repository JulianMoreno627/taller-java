package com.ucc;

import com.ucc.connection.DatabaseConnection;
import com.ucc.model.Actor;
import com.ucc.repository.ActorRepository;
import com.ucc.repository.IRepository;

import java.sql.Connection;
import java.sql.SQLException;

public class Main {

    public static void main(String[] args) throws SQLException {

        try (Connection connection = DatabaseConnection.getInstanceConnection()) {

            Actor actor = new Actor();
            actor.setIdActor(9999);
            actor.setNombre("PepitoCode2");
            actor.setApellido("pepitoCode2");

            IRepository repo = new ActorRepository();
            repo.guardar(actor);                
            repo.obtenerTodos().forEach(System.out::println); // corresponde a IRepository.obtenerTodos(...)

        } catch (Exception e) {
            System.out.println("Conexión fallida");
        }
    }
}
