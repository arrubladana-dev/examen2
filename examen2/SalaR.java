public class SalaR extends Reserva {
    private double valorLentes;
    public SalaR(String codigo, String nombrePelicula, double costoBase, double valorLentes){
        super(codigo, nombrePelicula, costoBase);
        this.valorLentes = valorLentes;

    }
    // set y get
    public void setValorLentes(double valorLentes) {
        this.valorLentes = valorLentes;
    }
    public double getValorLentes() {
        return valorLentes;
    }
    // metodos 
    @Override
    public String obtenerDetalles() {
        return super.obtenerDetalles()+" precio: "+valorLentes;
    }

}
