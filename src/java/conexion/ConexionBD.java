package conexion;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionBD {

    Connection con;

    public Connection conectar() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/servicio_web",
                    "root",
                    ""
            );

            System.out.println("Conexion exitosa");

        } catch (Exception e) {

            System.out.println("Error: " + e);

        }

        return con;

    }

}
