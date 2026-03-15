package cl.untec.biblioteca.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import cl.untec.biblioteca.config.DatabaseConnection;
import cl.untec.biblioteca.model.Prestamo;

public class PrestamoDAO {

    private Connection connection;

    public PrestamoDAO() {
        connection = DatabaseConnection.getInstance().getConnection();
    }

    public void registrarPrestamo(Prestamo prestamo) {

        String sql = "INSERT INTO prestamo (id_libro, id_usuario, fecha) VALUES (?, ?, ?)";

        try {

            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setInt(1, prestamo.getIdLibro());
            ps.setInt(2, prestamo.getIdUsuario());
            ps.setDate(3, new java.sql.Date(prestamo.getFecha().getTime()));

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}