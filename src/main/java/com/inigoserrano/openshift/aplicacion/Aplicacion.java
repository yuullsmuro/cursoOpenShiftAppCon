package com.inigoserrano.openshift.aplicacion;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet({ "/aplicacion" })
public class Aplicacion extends HttpServlet {
    private static final long serialVersionUID = 8532332299687592651L;

    @Override
    protected void doGet(final HttpServletRequest request, final HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/plain;charset=UTF-8");
        final PrintWriter writer = response.getWriter();

        writer.println("Salida GET con BD");

        final String host = getenv("MYSQL_HOST");
        final String baseDatos = getenv("MYSQL_DB");
        final String usuario = getenv("MYSQL_USER");
        final String contrasenia = getenv("MYSQL_PASSWORD");

        if (host == null || baseDatos == null || usuario == null || contrasenia == null) {
            writer.println("Base de datos no configurada.");
            writer.println("Defina las variables MYSQL_HOST, MYSQL_DB, MYSQL_USER y MYSQL_PASSWORD.");
            writer.flush();
            return;
        }

        try (Connection connection = this.connectDatabase(host, baseDatos, usuario, contrasenia);
             Statement stmt = connection.createStatement();
             ResultSet resultSet = stmt.executeQuery("SELECT * FROM Personas")) {

            while (resultSet.next()) {
                writer.println("PersonaID: " + resultSet.getInt("PersonaID"));
                writer.println("Nombre: " + resultSet.getString("Nombre"));
                writer.println("Apellido1: " + resultSet.getString("Apellido1"));
                writer.println("Apellido2: " + resultSet.getString("Apellido2"));
                writer.println("Direccion: " + resultSet.getString("Direccion"));
                writer.println("Poblacion: " + resultSet.getString("Poblacion"));
                writer.println("-------------------------------------------------");
            }
        } catch (final SQLException e) {
            writer.println("Error al conectar o consultar la base de datos:");
            e.printStackTrace(writer);
        } catch (final ClassNotFoundException e) {
            writer.println("No se pudo cargar el driver JDBC de MySQL:");
            e.printStackTrace(writer);
        }

        writer.flush();
    }

    @Override
    protected void doPost(final HttpServletRequest request, final HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/plain;charset=UTF-8");
        response.getWriter().println("Salida POST");
        response.getWriter().flush();
    }

    private Connection connectDatabase(final String host, final String baseDatos,
                                       final String usuario, final String contrasenia)
            throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
                "jdbc:mysql://" + host + ":3306/" + baseDatos + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC",
                usuario,
                contrasenia);
    }

    private String getenv(final String name) {
        final String value = System.getenv(name);
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        return value.trim();
    }
}
