package Guiado.SW.Interfaz;
import Guiado.SW.Negocio.AnalizadorProyecto;
import Guiado.SW.Negocio.Modulo;


// Main.java
public class Main {
    public static void main(String[] args) {
        Modulo[] modulos = new Modulo[5];
        modulos[0] = new Modulo("Autenticación", "Java", 100, true);
        modulos[1] = new Modulo("Inventario", "Java", 75, false);
        modulos[2] = new Modulo("Reportes", "Python", 100, true);
        modulos[3] = new Modulo("Facturación", "Java", 40, false);
        modulos[4] = new Modulo("Notificaciones", "JavaScript", 60, false);

        AnalizadorProyecto analizador = new AnalizadorProyecto(modulos);

        System.out.println("=== MÓDULOS ===");
        System.out.println(analizador.listarModulos());
        System.out.println("Terminados: " + analizador.contarTerminados());
        System.out.println("Progreso promedio: " + analizador.calcularProgresoPromedio() + "%");

        Modulo encontrado = analizador.buscarModulo("Autenticación");
        System.out.println("Buscar Autenticación: " + (encontrado != null ? encontrado.mostrarInformacion() : "No encontrado"));

        Modulo inexistente = analizador.buscarModulo("Pagos");
        System.out.println("Buscar Pagos: " + (inexistente != null ? inexistente.mostrarInformacion() : "No encontrado"));

        Modulo menor = analizador.obtenerMenorProgreso();
        System.out.println("Menor progreso: " + (menor != null ? menor.mostrarInformacion() : "Sin módulos"));
    }
}