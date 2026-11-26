package Casa.SW.Negocio;

// Tarea.java
public class Tarea {
    private String codigo;
    private String titulo;
    private double horasEstimadas;
    private boolean completada;

    public Tarea(String codigo, String titulo, double horasEstimadas, boolean completada) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.horasEstimadas = horasEstimadas;
        this.completada = completada;
    }

    public String getCodigo() { return codigo; }
    public double getHorasEstimadas() { return horasEstimadas; }
    public boolean isCompletada() { return completada; }
    public void setCompletada(boolean completada) { this.completada = completada; }

    public String mostrarInformacion() {
        return codigo + " - " + titulo + " | " + horasEstimadas + "h | " + (completada ? "Completada" : "Pendiente");
    }
}