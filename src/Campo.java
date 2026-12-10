import java.util.ArrayList;

public class Campo extends Instalacion{
    private String deporte;
    private int capaciad;
    private int tamanio;


    public Campo(String nombre, String tipo, double precioHora, ArrayList<Reserva> reservas) {
        super(nombre, tipo, precioHora, reservas);
    }

    public Campo(String nombre, String tipo, double precioHora, ArrayList<Reserva> reservas, String deporte, int capaciad) {
        super(nombre, tipo, precioHora, reservas);
        this.deporte = deporte;
        this.capaciad = capaciad;

        if (deporte.equalsIgnoreCase("futbol")) {
            this.tamanio = 7140;
        } else if (deporte.equalsIgnoreCase("rugby")) {
            this.tamanio = 7000;
        } else if (deporte.equalsIgnoreCase("beisbol")) {
            this.tamanio = 11000;
        }
    }
}
