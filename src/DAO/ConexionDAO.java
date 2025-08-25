
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

    public class Conexion {

        // Aquí apuntas a tu BD
        private static final String URL = "jdbc:mysql://localhost:3306/memoria_visual?useSSL=false&serverTimezone=UTC";
        private static final String USER = "root";
        private static final String PASSWORD = "Utn123**";

        // Retorna un objeto Connection
        public static Connection getConnection() {
            try {
                return DriverManager.getConnection(URL, USER, PASSWORD);
            } catch (SQLException e) {
                throw new RuntimeException("Error al conectar a la BD: " + e.getMessage(), e);
            }
        }
    }

}
