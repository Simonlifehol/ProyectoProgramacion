import java.util.ArrayList;

public class Campo extends Instalacion{
    private String deporte;
    private int capaciad;
    private int tamanio;


    public Campo(String nombre, String tipo, int precioHora, ArrayList<Reserva> reservas) {
        super(nombre, tipo, precioHora, reservas);
    }

    public Campo(String nombre, String tipo, int precioHora, ArrayList<Reserva> reservas, String deporte, int capaciad, int tamanio) {
        super(nombre, tipo, precioHora, reservas);
        this.deporte = deporte;
        this.capaciad = capaciad;
        this.tamanio = tamanio;
    }
}
