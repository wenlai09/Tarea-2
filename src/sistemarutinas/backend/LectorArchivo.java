
package sistemarutinas.backend;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class LectorArchivo {

    public static GestorEjercicios cargarDesdeCSV(String rutaArchivo) throws IOException {

        GestorEjercicios gestor = new GestorEjercicios();

        BufferedReader br = new BufferedReader(
                new InputStreamReader(
                        new FileInputStream(rutaArchivo),
                        StandardCharsets.UTF_8
                )
        );

        String linea;

        while ((linea = br.readLine()) != null) {

            if (linea.trim().isEmpty()) {
                continue;
            }

            String[] datos = linea.split(";");

            if (datos.length != 7) {
                throw new IOException("Formato incorrecto en la linea: " + linea);
            }

            String codigo = datos[0];
            String nombre = datos[1];
            String tipo = datos[2];
            String nivel = datos[3];
            int tiempo = Integer.parseInt(datos[4]);
            String descripcion = datos[5];
            int ultimaSemana = Integer.parseInt(datos[6]);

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

        br.close();

        return gestor;
    }
}