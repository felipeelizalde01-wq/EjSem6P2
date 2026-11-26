package Casa.AU.Negocio;

// Motor.java
public class Motor {
    private String codigo;
    private double potencia;
    private double velocidad;
    private boolean encendido;

    public Motor(String codigo, double potencia, double velocidad, boolean encendido) {
        this.codigo = codigo;
        this.potencia = potencia;
        this.velocidad = velocidad;
        this.encendido = encendido;
    }

    public String getCodigo() { return codigo; }
    public double getPotencia() { return potencia; }
    public double getVelocidad() { return velocidad; }
    public boolean isEncendido() { return encendido; }

    public String mostrarInformacion() {
        return codigo + " | Potencia: " + potencia + " kW | Velocidad: " + velocidad
                + " RPM | " + (encendido ? "Encendido" : "Apagado");
    }
}