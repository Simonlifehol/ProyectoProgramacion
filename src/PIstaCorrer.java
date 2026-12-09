import java.util.ArrayList;

public class PIstaCorrer extends Instalacion{
    private int longitud;
    private int cantCarriles;
    public PIstaCorrer(String nombre, String tipo, int precioHora, ArrayList<Reserva> reservas) {
        super(nombre, tipo, precioHora, reservas);
    }

    public PIstaCorrer(String nombre, String tipo, int precioHora, ArrayList<Reserva> reservas, int longitud, int cantCarriles) {
        super(nombre, tipo, precioHora, reservas);
        this.longitud = longitud;
        this.cantCarriles = cantCarriles;
    }
}
