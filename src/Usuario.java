import java.util.ArrayList;

public class Usuario {
    private String nombre;
    private String contrasenia;
    private ArrayList<Reserva> reservasUsuario = new ArrayList<>();

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

    public ArrayList<Reserva> getReservasUsuario() {
        return reservasUsuario;
    }

    public void setReservasUsuario(ArrayList<Reserva> reservasUsuario) {
        this.reservasUsuario = reservasUsuario;
    }

    public Usuario(String nombre, String contrasenia ,ArrayList<Reserva> reservasUsuario) {
        this.nombre = nombre;
        this.contrasenia = contrasenia;
    }
}
