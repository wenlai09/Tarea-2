
package sistemarutinas.backend;

public class Ejercicio {
    
    private String codigo;
    private String nombre;
    private String tipoEjercicio;
    private String nivelIntensidad;
    private int tiempoEstimado;
    private String descripcion;
    private int ultimaSemanaUsada;

    public Ejercicio(String codigo, String nombre, String tipoEjercicio,
                     String nivelIntensidad, int tiempoEstimado,
                     String descripcion, int ultimaSemanaUsada) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.tipoEjercicio = tipoEjercicio;
        this.nivelIntensidad = nivelIntensidad;
        this.tiempoEstimado = tiempoEstimado;
        this.descripcion = descripcion;
        this.ultimaSemanaUsada = ultimaSemanaUsada;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipoEjercicio() {
        return tipoEjercicio;
    }

    public void setTipoEjercicio(String tipoEjercicio) {
        this.tipoEjercicio = tipoEjercicio;
    }

    public String getNivelIntensidad() {
        return nivelIntensidad;
    }

    public void setNivelIntensidad(String nivelIntensidad) {
        this.nivelIntensidad = nivelIntensidad;
    }

    public int getTiempoEstimado() {
        return tiempoEstimado;
    }

    public void setTiempoEstimado(int tiempoEstimado) {
        this.tiempoEstimado = tiempoEstimado;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getUltimaSemanaUsada() {
        return ultimaSemanaUsada;
    }

    public void setUltimaSemanaUsada(int ultimaSemanaUsada) {
        this.ultimaSemanaUsada = ultimaSemanaUsada;
    }
    
}
