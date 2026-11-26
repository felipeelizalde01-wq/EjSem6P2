package Casa.NG.Interfaz;
import Casa.NG.Negocio.AnalizadorCampanias;
import Casa.NG.Negocio.Campania;

// Main.java
public class Main {
    public static void main(String[] args) {
        Campania[] campanias = {
                new Campania("Black Friday", "Instagram", 2500.0, true),
                new Campania("Navidad", "Google Ads", 4200.0, true),
                new Campania("Verano", "TikTok", 1800.0, false),
                new Campania("Lanzamiento App", "YouTube", 3100.0, true),
                new Campania("Cyber Monday", "Facebook", 1500.0, false)
        };

        AnalizadorCampanias analizador = new AnalizadorCampanias(campanias);

        System.out.println(analizador.listarCampanias());
        System.out.println("Activas: " + analizador.contarActivas());
        System.out.println("Presupuesto total: $" + analizador.calcularPresupuestoTotal());

        Campania c1 = analizador.buscarPorNombre("Navidad");
        System.out.println("Buscar Navidad: " + (c1 != null ? c1.mostrarInformacion() : "No encontrada"));

        Campania c2 = analizador.buscarPorNombre("San Valentín");
        System.out.println("Buscar San Valentín: " + (c2 != null ? c2.mostrarInformacion() : "No encontrada"));

        Campania mayor = analizador.obtenerMayorPresupuesto();
        System.out.println("Mayor presupuesto: " + (mayor != null ? mayor.mostrarInformacion() : "Ninguna"));
    }
}