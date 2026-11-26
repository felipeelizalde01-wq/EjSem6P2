package Casa.AU.Interfaz;

import Casa.AU.Negocio.AnalizadorMotores;
import Casa.AU.Negocio.Motor;

// Main.java
public class Main {
    public static void main(String[] args) {
        Motor[] motores = {
                new Motor("M01", 15.0, 1450.0, true),
                new Motor("M02", 22.5, 0.0, false),
                new Motor("M03", 18.0, 1750.0, true),
                new Motor("M04", 30.0, 1200.0, true),
                new Motor("M05", 10.0, 0.0, false)
        };

        AnalizadorMotores analizador = new AnalizadorMotores(motores);

        System.out.println("Encendidos: " + analizador.contarEncendidos());
        System.out.println("Velocidad promedio: " + analizador.calcularVelocidadPromedio() + " RPM");

        Motor m1 = analizador.buscarPorCodigo("M03");
        System.out.println("Buscar M03: " + (m1 != null ? m1.mostrarInformacion() : "No encontrado"));

        Motor m2 = analizador.buscarPorCodigo("M99");
        System.out.println("Buscar M99: " + (m2 != null ? m2.mostrarInformacion() : "No encontrado"));

        Motor mayorPot = analizador.obtenerMayorPotencia();
        System.out.println("Mayor potencia: " + (mayorPot != null ? mayorPot.mostrarInformacion() : "Ninguno"));

        Motor masRapido = analizador.obtenerMotorEncendidoMayorVelocidad();
        System.out.println("Encendido más rápido: " + (masRapido != null ? masRapido.mostrarInformacion() : "Ninguno"));
    }
}