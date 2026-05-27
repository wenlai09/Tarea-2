
package sistemarutinas.backend;

import java.util.ArrayList;

public class GeneradorRutina {
        public Rutina generarRutina(
            ArrayList<Ejercicio> ejerciciosDisponibles,
            int cantidadCardio,
            int cantidadFuerza,
            String nivelIntensidad,
            int semanaActual) throws Exception {

        Rutina rutina = new Rutina();

        int cardioAgregados = 0;
        int fuerzaAgregados = 0;

        for (Ejercicio ejercicio : ejerciciosDisponibles) {

            boolean mismaIntensidad =
                    ejercicio.getNivelIntensidad().equalsIgnoreCase(nivelIntensidad);

            boolean noRepetidoSemanaAnterior =
                    ejercicio.getUltimaSemanaUsada() != (semanaActual - 1);

            if (mismaIntensidad && noRepetidoSemanaAnterior) {

                if (ejercicio.getTipoEjercicio().equalsIgnoreCase("Cardiovascular")
                        && cardioAgregados < cantidadCardio) {

                    rutina.agregarEjercicio(ejercicio);
                    cardioAgregados++;
                }

                if (ejercicio.getTipoEjercicio().equalsIgnoreCase("Fuerza")
                        && fuerzaAgregados < cantidadFuerza) {

                    rutina.agregarEjercicio(ejercicio);
                    fuerzaAgregados++;
                }
            }

            if (cardioAgregados == cantidadCardio
                    && fuerzaAgregados == cantidadFuerza) {
                break;
            }
        }

        if (cardioAgregados < cantidadCardio || fuerzaAgregados < cantidadFuerza) {
            throw new Exception("No hay suficientes ejercicios disponibles para generar la rutina.");
        }

        return rutina;
    }
}
