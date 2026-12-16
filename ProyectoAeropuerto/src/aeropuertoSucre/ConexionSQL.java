package aeropuertoSucre;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionSQL {

    private static final String URL = "jdbc:sqlserver://localhost:1433;"
            + "databaseName=AeropuertoSucre;"
            + "encrypt=true;"
            + "trustServerCertificate=true;";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, "Gestor_Sucre", "GestorAeropuerto@Usuario");
    }

    public static Connection getConnection(String usuario, String contrasenia) throws SQLException {
        return DriverManager.getConnection(URL, usuario, contrasenia);
    }

    public static boolean validarUsuario(String usuario, String contrasenia) {
        try (Connection conexion = getConnection(usuario, contrasenia)) {
            return conexion != null && !conexion.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }

    public static void main(String[] args) {
        try (Connection conexion = getConnection()) {
            System.out.println("¡Conectado a " + conexion.getCatalog() + "!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}