package primerProyecto;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class App {
    public static void main(String[] args) {
    
        try(Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/bbdd", "root", "root")) {
            Statement statement = connection.createStatement();

            ResultSet resultset = statement.executeQuery("SELECT * FROM articulos");

            while (resultset.next()) {
                int codigo = resultset.getInt("codigo");
                String descripcion = resultset.getString("Descripcion");
                Float precio = resultset.getFloat("Precio");

                System.out.println(codigo + "\t" + descripcion + "\t" + precio);
            }

            resultset.close();
            statement.close();
            connection.close();

        } catch (SQLException e) {
            System.out.println("Error en la conexión de la base de datos");
            e.printStackTrace();
        }
    }
}