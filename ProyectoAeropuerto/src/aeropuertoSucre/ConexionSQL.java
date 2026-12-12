package aeropuertoSucre;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionSQL {

	private static final String URL = "jdbc:sqlserver://localhost:1433;" + "databaseName=AeropuertoSucre;"
            + "encrypt=true;" + "trustServerCertificate=true;";
    private static final String USER = "Gestor_Sucre";
    private static final String PASSWORD = "GestorAeropuerto@Usuario";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void main(String[] args) {
        try (Connection con = getConnection()) {
            System.out.println("¡Conectado a " + con.getCatalog() + "!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}