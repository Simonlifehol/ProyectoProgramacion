import java.util.ArrayList;

public class Piscina extends Instalacion{
    private double tamanio;
    private double capacidadLitros;
    private double profundidad;
    public Piscina(String nombre, String tipo, int precioHora, ArrayList<Reserva> reservas) {
        super(nombre, tipo, precioHora, reservas);
    }

    public Piscina(String nombre, String tipo, int precioHora, ArrayList<Reserva> reservas, double tamanio, double capacidadLitros, double profundidad) {
        super(nombre, tipo, precioHora, reservas);
        this.tamanio = tamanio;
        this.capacidadLitros = capacidadLitros;
        this.profundidad = profundidad;
    }
}
