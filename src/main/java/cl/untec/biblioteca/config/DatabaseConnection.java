package cl.untec.biblioteca.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static DatabaseConnection instancia;
    private Connection connection;

    private String url = "jdbc:mysql://localhost:3306/biblioteca";
    private String user = "root";
    private String password = "sole1989";

    private DatabaseConnection() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = DriverManager.getConnection(url, user, password);

            System.out.println("Conexion a base de datos exitosa");

        } catch (ClassNotFoundException | SQLException e) {

            e.printStackTrace();

        }

    }

    public static DatabaseConnection getInstance() {

        if (instancia == null) {

            instancia = new DatabaseConnection();

        }

        return instancia;
    }

    public Connection getConnection() {

        return connection;

    }

}