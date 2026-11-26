package Casa.SW.Interfaz;

import Casa.SW.Negocio.AnalizadorTareas;
import Casa.SW.Negocio.Tarea;

// Main.java
public class Main {
    public static void main(String[] args) {
        Tarea[] tareas = {
                new Tarea("T01", "Diseñar BD", 6.0, true),
                new Tarea("T02", "Crear Login", 8.5, true),
                new Tarea("T03", "API Productos", 12.0, false),
                new Tarea("T04", "Pruebas Unitarias", 5.0, false),
                new Tarea("T05", "Interfaz Web", 10.0, false),
                new Tarea("T06", "Despliegue", 3.5, false)
        };
        tareas[3].setCompletada(true);

        AnalizadorTareas analizador = new AnalizadorTareas(tareas);

        System.out.println("Completadas: " + analizador.contarCompletadas());
        System.out.println("Horas totales: " + analizador.calcularHorasTotales() + "h");

        Tarea t1 = analizador.buscarPorCodigo("T03");
        System.out.println("Buscar T03: " + (t1 != null ? t1.mostrarInformacion() : "No encontrada"));

        Tarea t2 = analizador.buscarPorCodigo("T99");
        System.out.println("Buscar T99: " + (t2 != null ? t2.mostrarInformacion() : "No encontrada"));

        Tarea mayor = analizador.obtenerTareaMayorDuracion();
        System.out.println("Mayor duración: " + (mayor != null ? mayor.mostrarInformacion() : "Ninguna"));
        System.out.println("Porcentaje completadas: " + analizador.calcularPorcentajeCompletadas() + "%");
    }
}