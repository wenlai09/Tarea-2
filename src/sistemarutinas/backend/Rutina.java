
package sistemarutinas.backend;

import java.util.ArrayList;

public class Rutina {
    
    private ArrayList<Ejercicio>  ejercicios;
    
    public Rutina() {
        ejercicios = new  ArrayList<>();
    }
    
    public void agregarEjercicio(Ejercicio ejercicio) {
        ejercicios.add(ejercicio);
    }
    
    public ArrayList<Ejercicio> getEjercicios() {
        return ejercicios;
    }
    
    public int calcularTiempoTotal() {
        int total = 0;
        
        for (Ejercicio ejercicio : ejercicios) {
              total += ejercicio.getTiempoEstimado();
        }
    
        return total;
    }
}
