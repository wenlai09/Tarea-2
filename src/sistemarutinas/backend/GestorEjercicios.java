package sistemarutinas.backend;

import java.util.ArrayList;

public class GestorEjercicios {

    private ArrayList<Ejercicio> ejercicios;
    private ArrayList<SuscriptorEjercicios> suscriptores;

    public GestorEjercicios() {
        ejercicios = new ArrayList<>();
        suscriptores = new ArrayList<>();
    }

    public void agregarSuscriptor(SuscriptorEjercicios suscriptor) {
        suscriptores.add(suscriptor);
    }

    public void notificarSuscriptores() {
        for (SuscriptorEjercicios s : suscriptores) {
            s.ejerciciosActualizados(this);
        }
    }

    public void agregarEjercicio(Ejercicio ejercicio) {
        ejercicios.add(ejercicio);
        notificarSuscriptores();
    }

    public ArrayList<Ejercicio> getEjercicios() {
        return ejercicios;
    }

    public int getCantidadTotal() {
        return ejercicios.size();
    }

    public int calcularTiempoTotal() {
        int total = 0;

        for (Ejercicio ejercicio : ejercicios) {
            total += ejercicio.getTiempoEstimado();
        }

        return total;
    }

    public int contarPorTipo(String tipo) {
        int contador = 0;

        for (Ejercicio ejercicio : ejercicios) {
            if (ejercicio.getTipoEjercicio().equalsIgnoreCase(tipo)) {
                contador++;
            }
        }

        return contador;
    }

    public int contarPorIntensidad(String intensidad) {
        int contador = 0;

        for (Ejercicio ejercicio : ejercicios) {
            if (ejercicio.getNivelIntensidad().equalsIgnoreCase(intensidad)) {
                contador++;
            }
        }

        return contador;
    }
}