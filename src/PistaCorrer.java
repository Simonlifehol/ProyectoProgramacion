import java.util.ArrayList;

public class PistaCorrer extends Instalacion{
    private double longitud;
    private int cantCarriles;
    public PistaCorrer(String nombre, String tipo, double precioHora, ArrayList<Reserva> reservas) {
        super(nombre, tipo, precioHora, reservas);
    }

    public PistaCorrer(String nombre, String tipo, double precioHora, ArrayList<Reserva> reservas, double longitud, int cantCarriles) {
        super(nombre, tipo, precioHora, reservas);
        this.longitud = longitud;
        this.cantCarriles = cantCarriles;
    }
}
