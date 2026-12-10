import java.util.ArrayList;
import java.util.Scanner;

public class Instalacion {
    private String nombre;
    private String tipo;
    private double precioHora;
    private ArrayList<Reserva> reservas = new ArrayList<>();

    final double iva = 0.21;
    static int contadorInstalaciones = 0;

    public Instalacion(String nombre, String tipo, double precioHora, ArrayList<Reserva> reservas) {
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

    public double getPrecioHora() {
        return precioHora;
    }

    public void setPrecioHora(double precioHora) {
        this.precioHora = precioHora;
    }

    public ArrayList<Reserva> getReservas() {
        return reservas;
    }

    public void setReservas(ArrayList<Reserva> reservas) {
        this.reservas = reservas;
    }

    public static Instalacion crearInstalacion(String nombre,String tipoInstalacion,double precioHora) {

        Scanner sc = new Scanner(System.in);
        boolean valido = false;
        ArrayList<Instalacion> instalacionAux = new ArrayList<>();
        String deporte = "";
        double longitudPista = 0;
        int carriles = 0;
        double capacidad = 0;
        double profundidad = 0;
        String tipoPista = "pista por defecto";

        if (tipoInstalacion.equalsIgnoreCase("campo")) {
            System.out.println("Introduce el deporte de la instalacion");
            do {
                System.out.println("-Beisbol");
                System.out.println("-Futbol");
                System.out.println("-Rugby");
                deporte = sc.nextLine();


                if (!deporte.equalsIgnoreCase("beisbol") && !deporte.equalsIgnoreCase("futbol") && !deporte.equalsIgnoreCase("rugby")) {
                    System.out.println("Ese tipo de deporte no es valido");
                }
            } while (!deporte.equalsIgnoreCase("futbol") && !deporte.equalsIgnoreCase("beisbol") && !deporte.equalsIgnoreCase("rugby"));
            ArrayList<Reserva> listaReservas = new ArrayList<>();
            Campo campoCreado = new Campo(nombre,"Campo",precioHora,listaReservas,deporte,2500);
            instalacionAux.add(campoCreado);
        }
        if (tipoInstalacion.equalsIgnoreCase("pista")) {
            System.out.println("Introduce el deporte de la instalacion");
            do {
                System.out.println("-Tenis");
                System.out.println("-Padel");
                System.out.println("-Badminton");
                deporte = sc.nextLine();


                if (!deporte.equalsIgnoreCase("Tenis") && !deporte.equalsIgnoreCase("Padel") && !deporte.equalsIgnoreCase("badminton")) {
                    System.out.println("Ese tipo de deporte no es valido");
                }
            } while (!deporte.equalsIgnoreCase("Tenis") && !deporte.equalsIgnoreCase("Padel") && !deporte.equalsIgnoreCase("badminton"));
            if (deporte.equalsIgnoreCase("tenis")) {
                System.out.println("Introduce el tipo de pista");
                do {
                    System.out.println("-Pista dura");
                    System.out.println("-Hierba");
                    System.out.println("-Tierra batida");
                    tipoPista = sc.nextLine();


                    if (!tipoPista.equalsIgnoreCase("Pista dura") && !tipoPista.equalsIgnoreCase("hierba") && !tipoPista.equalsIgnoreCase("tierra batida")) {
                        System.out.println("Ese tipo de pista no es valido");
                    }
                } while (!tipoPista.equalsIgnoreCase("pista dura") && !tipoPista.equalsIgnoreCase("hierba") && !tipoPista.equalsIgnoreCase("tierra batida"));

                ArrayList<Reserva> listaReservas = new ArrayList<>();
                Pista campoCreado = new Pista(nombre,tipoInstalacion,precioHora,listaReservas,tipoPista,deporte);
                instalacionAux.add(campoCreado);
            }
        }
        if (tipoInstalacion.equalsIgnoreCase("pista atletismo")) {
            do {
                try {
                    System.out.println("Introduce la longitud de la pista");
                    longitudPista = sc.nextDouble();
                    valido = true;
                } catch (Exception e) {
                    System.out.println("El valor introducido es invalido");
                    valido = false;
                    sc.nextLine();
                }
                if (longitudPista > 800) {
                    longitudPista = 800;
                    System.out.println("La longitud seleccionada es superior a 800m por lo que se fijo en 800");
                }
            } while (!valido);

            do {
                try {
                    System.out.println("Introduce el numero de carriles");
                    carriles = sc.nextInt();
                    valido = true;
                } catch (Exception e) {
                    System.out.println("El valor introducido es invalido");
                    valido = false;
                    sc.nextLine();
                }
                if (carriles > 8) {
                    carriles = 8;
                    System.out.println("La cantidad de carriles es superior a 8, por lo que se establecera a 8");
                }
            } while (!valido);

            ArrayList<Reserva> listaReservas = new ArrayList<>();
            PistaCorrer campoCreado = new PistaCorrer(nombre,tipoInstalacion,precioHora,listaReservas,longitudPista,carriles);
            instalacionAux.add(campoCreado);
        }

        if (tipoInstalacion.equalsIgnoreCase("piscina")) {
            do {
                try {
                    System.out.println("Introduce la capacidad en litros de la piscina");
                    capacidad = sc.nextDouble();
                    valido = true;
                } catch (Exception e) {
                    System.out.println("El valor introducido es invalido");
                    valido = false;
                    sc.nextLine();
                }
            } while (!valido);

            do {
                try {
                    System.out.println("Introduce la profundidad en metros de la piscina");
                    profundidad = sc.nextInt();
                    valido = true;
                } catch (Exception e) {
                    System.out.println("El valor introducido es invalido");
                    valido = false;
                    sc.nextLine();
                }
                if (profundidad > 4) {
                    profundidad = 4;
                    System.out.println("La piscina no puede ser más profunda de 4 metros, asi que se establecio a 4 metros");
                }
            } while (!valido);

            ArrayList<Reserva> listaReservas = new ArrayList<>();
            Piscina campoCreado = new Piscina(nombre,tipoInstalacion,precioHora,listaReservas,capacidad,profundidad);
            instalacionAux.add(campoCreado);


        }

        return instalacionAux.getFirst();
    }
}
