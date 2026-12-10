import java.util.ArrayList;

public class Piscina extends Instalacion{
    private double capacidadLitros;
    private double profundidad;
    public Piscina(String nombre, String tipo, double precioHora, ArrayList<Reserva> reservas) {
        super(nombre, tipo, precioHora, reservas);
    }

    public Piscina(String nombre, String tipo, double precioHora, ArrayList<Reserva> reservas, double capacidadLitros, double profundidad) {
        super(nombre, tipo, precioHora, reservas);
        this.capacidadLitros = capacidadLitros;
        this.profundidad = profundidad;
    }
}
