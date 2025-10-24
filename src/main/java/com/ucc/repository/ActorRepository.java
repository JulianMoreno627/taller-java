package com.ucc.repository;

import com.ucc.connection.DatabaseConnection;
import com.ucc.model.Actor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ActorRepository implements IRepository {

    private Connection openConnection() throws SQLException {
        return DatabaseConnection.getInstanceConnection();
    }

    @Override
    public List<Actor> obtenerTodos() throws SQLException {
        List<Actor> actores = new ArrayList<>();
        String sql = "SELECT actor_id, first_name, last_name FROM sakila.actor";

        try (Connection connection = openConnection();
             Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(sql)) {

            while (rs.next()) {
                Actor actor = new Actor();
                actor.setIdActor(rs.getInt("actor_id"));
                actor.setNombre(rs.getString("first_name"));
                actor.setApellido(rs.getString("last_name"));
                actores.add(actor);
            }
        }

        return actores;
    }

    @Override
    public Actor guardar(Actor actor) throws SQLException {
        String sql = "INSERT INTO sakila.actor(first_name, last_name) VALUES (?, ?)";

        try (Connection connection = openConnection();
             PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, actor.getNombre());
            ps.setString(2, actor.getApellido());

            int filas = ps.executeUpdate();
            if (filas > 0) {
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    if (keys.next()) {
                        actor.setIdActor(keys.getInt(1));
                    }
                }
            }
        }

        return actor;
    }
}
