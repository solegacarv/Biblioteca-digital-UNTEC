package cl.untec.biblioteca.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import cl.untec.biblioteca.config.DatabaseConnection;
import cl.untec.biblioteca.model.Libro;

public class LibroDAO {

    private Connection connection;

    public LibroDAO() {
        connection = DatabaseConnection.getInstance().getConnection();
    }

    // LISTAR LIBROS
    public List<Libro> listarLibros() {

        List<Libro> libros = new ArrayList<>();

        String sql = "SELECT * FROM libro";

        try {

            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Libro libro = new Libro();

                libro.setId(rs.getInt("id"));
                libro.setTitulo(rs.getString("titulo"));
                libro.setAutor(rs.getString("autor"));

                libros.add(libro);

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return libros;
    }

    // BUSCAR LIBRO POR ID
    public Libro obtenerLibroPorId(int id) {

        Libro libro = null;

        String sql = "SELECT * FROM libro WHERE id=?";

        try {

            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                libro = new Libro();

                libro.setId(rs.getInt("id"));
                libro.setTitulo(rs.getString("titulo"));
                libro.setAutor(rs.getString("autor"));

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return libro;
    }

    // AGREGAR LIBRO
    public void agregarLibro(Libro libro) {

        String sql = "INSERT INTO libro (titulo, autor) VALUES (?, ?)";

        try {

            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setString(1, libro.getTitulo());
            ps.setString(2, libro.getAutor());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    // ACTUALIZAR LIBRO
    public void actualizarLibro(Libro libro) {

        String sql = "UPDATE libro SET titulo=?, autor=? WHERE id=?";

        try {

            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setString(1, libro.getTitulo());
            ps.setString(2, libro.getAutor());
            ps.setInt(3, libro.getId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    // ELIMINAR LIBRO
    public void eliminarLibro(int id) {

        String sql = "DELETE FROM libro WHERE id=?";

        try {

            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}