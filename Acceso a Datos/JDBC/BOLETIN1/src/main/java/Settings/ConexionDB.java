package Settings;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConexionDB {
    public static Connection abrir() throws IOException, SQLException {
        Properties props = new Properties();

        try (InputStream in = ConexionDB.class.getClassLoader()
                .getResourceAsStream("database.properties")) {
            if (in == null) {
                throw new IOException("No se encontró database.properties en el classpath");
            }
            props.load(in);
        }

        return DriverManager.getConnection(
                props.getProperty("db.url"),
                props.getProperty("db.user"),
                props.getProperty("db.password")
        );
    }
}
