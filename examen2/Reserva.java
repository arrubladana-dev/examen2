public class Reserva {
    private String codigo;
    private String nombrePelicula;
    private double costoBase;

    public Reserva(String codigo, String nombrePelicula, double costoBase){
        this.codigo = codigo;
        this.nombrePelicula = nombrePelicula;
        this.costoBase = costoBase;
    }

    // set y get
    public String getCodigo() {
        return codigo;
    }
    public void setNombre(String nombrePelicula) {
        this.nombrePelicula = nombrePelicula;
    }
    public String getNombrePelicula() {
        return nombrePelicula;
    }
    public void setCostoBase(double costoBase) {
        this.costoBase = costoBase;
    }
    public double getCostoBase() {
        return costoBase;
    }
    // Metodo
    public String obtenerDetalles(){
        String detalles = "Codigo: "+ codigo+" Pelicula: "+nombrePelicula+" Costo Base: "+ costoBase;
        return detalles;
    }
}
