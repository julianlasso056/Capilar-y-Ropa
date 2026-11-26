package conexion;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionBD {

    public static Connection conectar() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/sistemaventascapilaresropa",
                "root",
                ""
            );

            System.out.println("Conectado correctamente");

            return con;

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

            return null;
        }
    }
}