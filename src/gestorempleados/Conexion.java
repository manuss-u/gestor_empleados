package gestorempleados;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    // Datos independientes de conexión
    private final String servidor = "localhost";
    private final String puerto = "1433";
    private final String baseDatos = "GestorEmpleados";
    private final String usuario = "tarea";
    private final String password = "123456";

    private Connection conexion;

    public Connection conectar() {

        if (conexion != null) {
            return conexion;
        }

        try {
            String url = "jdbc:sqlserver://" + servidor + ":" + puerto
                    + ";databaseName=" + baseDatos
                    + ";encrypt=false;trustServerCertificate=true;";

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conexion = DriverManager.getConnection(url, usuario, password);

            System.out.println("Conexión exitosa a SQL Server");

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("NO SE ENCONTRÓ EL DRIVER JDBC");
            System.out.println("Error conectando: " + e.getMessage());
        }

        return conexion;
    }
}
