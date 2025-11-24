public class Main {
    public static void main(String[] args) {
        GestorReservas reservas1 = new GestorReservas(4);

        SalaTradicional salTradi1 = new SalaTradicional("1PT", "El renacimiento del pan", 10000, 300);
        SalaTradicional salTradi2 = new SalaTradicional("2PT", "La venganza del pan 2", 20000, 300);
        SalaR sal3D1 = new SalaR("2P3D", "El renacimiento del pan 3", 30000, 5000);
        SalaR sal3D2 = new SalaR("2P3D", "La jubilación del pan 4", 32000, 5000);
        
        reservas1.agregarReserva(salTradi1);
        reservas1.agregarReserva(salTradi2);
        reservas1.agregarReserva(sal3D1);
        reservas1.agregarReserva(sal3D2);

        double totalSalTradi = 0;
        double totalSal3D = 0;
        double total =0;

        for(int i = 0; i<reservas1.getReservas().length; i++){
            System.out.println(reservas1.getReservas()[i].obtenerDetalles());
        }

        for (int i = 0; i <= 1; i++) {
            System.out.println(reservas1.getReservas()[i].getCostoBase());
            totalSalTradi += reservas1.getReservas()[i].getCostoBase();
        }
        for (int i = 2; i <= 3; i++) {
            totalSal3D += reservas1.getReservas()[i].getCostoBase();
            total =totalSal3D+ sal3D1.getValorLentes()+sal3D2.getValorLentes();
        }
        System.out.println("total tradicional "+totalSalTradi);
        System.out.println("total de la sala 3D es : "+ total);
    }
}
