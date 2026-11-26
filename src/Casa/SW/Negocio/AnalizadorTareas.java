package Casa.SW.Negocio;

// AnalizadorTareas.java
public class AnalizadorTareas {
    private Tarea[] tareas;

    public AnalizadorTareas(Tarea[] tareas) {
        this.tareas = tareas;
    }

    public int contarCompletadas() {
        int contador = 0;
        for (int i = 0; i < tareas.length; i++) {
            if (tareas[i] != null && tareas[i].isCompletada()) {
                contador++;
            }
        }
        return contador;
    }

    public double calcularHorasTotales() {
        double total = 0;
        for (int i = 0; i < tareas.length; i++) {
            if (tareas[i] != null) {
                total += tareas[i].getHorasEstimadas();
            }
        }
        return total;
    }

    public Tarea buscarPorCodigo(String codigo) {
        for (int i = 0; i < tareas.length; i++) {
            if (tareas[i] != null && tareas[i].getCodigo().equals(codigo)) {
                return tareas[i];
            }
        }
        return null;
    }

    public Tarea obtenerTareaMayorDuracion() {
        Tarea mayor = null;
        for (int i = 0; i < tareas.length; i++) {
            if (tareas[i] != null) {
                if (mayor == null || tareas[i].getHorasEstimadas() > mayor.getHorasEstimadas()) {
                    mayor = tareas[i];
                }
            }
        }
        return mayor;
    }

    // Desafío
    public double calcularPorcentajeCompletadas() {
        int validas = 0;
        int completadas = 0;
        for (int i = 0; i < tareas.length; i++) {
            if (tareas[i] != null) {
                validas++;
                if (tareas[i].isCompletada()) {
                    completadas++;
                }
            }
        }
        return validas == 0 ? 0.0 : (completadas * 100.0) / validas;
    }
}