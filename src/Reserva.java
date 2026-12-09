import java.time.LocalTime;

public class Reserva {
    private LocalTime horaReserva;
    private int duracionReserva;
    private int minutosDuracion;
    private LocalTime finalizacionReseva;


    public LocalTime getHoraReserva() {
        return horaReserva;
    }

    public void setHoraReserva(LocalTime horaReserva) {
        this.horaReserva = horaReserva;
    }

    public int getDuracionReserva() {
        return duracionReserva;
    }

    public void setDuracionReserva(int duracionReserva) {
        this.duracionReserva = duracionReserva;
    }

    public LocalTime getFinalizacionReseva() {
        return finalizacionReseva;
    }

    public void setFinalizacionReseva(LocalTime finalizacionReseva) {
        this.finalizacionReseva = finalizacionReseva;
    }

    public Reserva(LocalTime horaReserva, int duracionReserva,int minutosDuracion) {
        this.duracionReserva = duracionReserva;
        this.minutosDuracion = minutosDuracion;
        this.horaReserva = horaReserva;
        if (minutosDuracion > 30 && minutosDuracion <= 45) {
            minutosDuracion = 30;
        } else if (minutosDuracion > 45) {
            duracionReserva++;
            minutosDuracion = 0;
        } else if (minutosDuracion < 30 && minutosDuracion >= 15) {
            minutosDuracion = 30;
        } else if (minutosDuracion < 15) {
            minutosDuracion = 0;
        }

        horaReserva = horaReserva.plusHours(duracionReserva);
        horaReserva = horaReserva.plusMinutes(minutosDuracion);

        this.finalizacionReseva = horaReserva;
    }


}
