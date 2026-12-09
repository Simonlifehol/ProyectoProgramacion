import java.util.ArrayList;

public class Instalacion {
    private String nombre;
    private String tipo;
    private int precioHora;
    private ArrayList<Reserva> reservas = new ArrayList<>();

    final double iva = 0.21;
    static int contadorInstalaciones = 0;

    public Instalacion(String nombre, String tipo, int precioHora, ArrayList<Reserva> reservas) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.precioHora = precioHora;
        this.reservas = reservas;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getPrecioHora() {
        return precioHora;
    }

    public void setPrecioHora(int precioHora) {
        this.precioHora = precioHora;
    }

    public ArrayList<Reserva> getReservas() {
        return reservas;
    }

    public void setReservas(ArrayList<Reserva> reservas) {
        this.reservas = reservas;
    }
}
