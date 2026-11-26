package Casa.AU.Negocio;

// AnalizadorMotores.java
public class AnalizadorMotores {
    private Motor[] motores;

    public AnalizadorMotores(Motor[] motores) {
        this.motores = motores;
    }

    public int contarEncendidos() {
        int contador = 0;
        for (int i = 0; i < motores.length; i++) {
            if (motores[i] != null && motores[i].isEncendido()) {
                contador++;
            }
        }
        return contador;
    }

    public double calcularVelocidadPromedio() {
        double suma = 0;
        int validos = 0;
        for (int i = 0; i < motores.length; i++) {
            if (motores[i] != null) {
                suma += motores[i].getVelocidad();
                validos++;
            }
        }
        return validos == 0 ? 0.0 : suma / validos;
    }

    public Motor buscarPorCodigo(String codigo) {
        for (int i = 0; i < motores.length; i++) {
            if (motores[i] != null && motores[i].getCodigo().equals(codigo)) {
                return motores[i];
            }
        }
        return null;
    }

    public Motor obtenerMayorPotencia() {
        Motor mayor = null;
        for (int i = 0; i < motores.length; i++) {
            if (motores[i] != null) {
                if (mayor == null || motores[i].getPotencia() > mayor.getPotencia()) {
                    mayor = motores[i];
                }
            }
        }
        return mayor;
    }

    // Desafío
    public Motor obtenerMotorEncendidoMayorVelocidad() {
        Motor mayor = null;
        for (int i = 0; i < motores.length; i++) {
            if (motores[i] != null && motores[i].isEncendido()) {
                if (mayor == null || motores[i].getVelocidad() > mayor.getVelocidad()) {
                    mayor = motores[i];
                }
            }
        }
        return mayor;
    }
}