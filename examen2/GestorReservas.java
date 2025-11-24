public class GestorReservas {

    private Reserva[] reservas;
    private int contadorReservas;
    private int contadorResevasMaxima;

    public GestorReservas(int contadorResevasMaxima){
        this.contadorResevasMaxima = contadorResevasMaxima;
        this.reservas = new Reserva[contadorResevasMaxima];
        this.contadorReservas=0;
    }
    public void agregarReserva(Reserva sala){
        reservas[contadorReservas] = sala;
        contadorReservas++;
    }
    // set y get
    public void setReservas(Reserva[] reservas) {
        this.reservas = reservas;
    }
    public Reserva[] getReservas() {
        return reservas;
    }
}
