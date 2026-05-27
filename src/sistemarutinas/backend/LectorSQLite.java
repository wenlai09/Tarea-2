
package sistemarutinas.backend;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LectorSQLite {
         public static GestorEjercicios cargarDesdeSQLite(String rutaBD)
            throws Exception {

        GestorEjercicios gestor = new GestorEjercicios();

        String url = "jdbc:sqlite:" + rutaBD;

        Class.forName("org.sqlite.JDBC");

        Connection conexion = DriverManager.getConnection(url);

        String sql = "SELECT * FROM ejercicios";

        Statement statement = conexion.createStatement();

        ResultSet resultado = statement.executeQuery(sql);

        while (resultado.next()) {

            String codigo = resultado.getString("codigo");
            String nombre = resultado.getString("nombre");
            String tipo = resultado.getString("tipo");
            String nivel = resultado.getString("nivel");
            int tiempo = resultado.getInt("tiempo");
            String descripcion = resultado.getString("descripcion");
            int ultimaSemana = resultado.getInt("ultimaSemana");

            Ejercicio ejercicio = new Ejercicio(
                    codigo,
                    nombre,
                    tipo,
                    nivel,
                    tiempo,
                    descripcion,
                    ultimaSemana
            );

            gestor.agregarEjercicio(ejercicio);
        }

        resultado.close();
        statement.close();
        conexion.close();

        return gestor;
    }
    
}
