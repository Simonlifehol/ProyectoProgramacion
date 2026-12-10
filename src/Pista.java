import java.util.ArrayList;

public class Pista extends Instalacion{
    private String material;
    private String deporte;

    public Pista(String nombre, String tipo, double precioHora, ArrayList<Reserva> reservas) {
        super(nombre, tipo, precioHora, reservas);
    }

    public Pista(String nombre, String tipo, double precioHora, ArrayList<Reserva> reservas, String material, String deporte) {
        super(nombre, tipo, precioHora, reservas);
        this.material = material;
        this.deporte = deporte;
    }
}
