package com.ucc.repository;

import com.ucc.model.Actor;
import java.sql.SQLException;
import java.util.List;

public interface IRepository {

    // Recupera todos los actores registrados
    List<Actor> obtenerTodos() throws SQLException;

    // Guarda un nuevo actor en la base de datos
    Actor guardar(Actor actor) throws SQLException;
}
