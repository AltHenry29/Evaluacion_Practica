public class HabitacionSimple extends Habitacion {

    private boolean desayunoIncluido;
    private double costoServicioBasico;

    public HabitacionSimple(String codigo, int noches, boolean disponible, boolean desayunoIncluido, double costoServicioBasico) {
        super(codigo, "Simple", 35, noches, disponible);
        this.desayunoIncluido = desayunoIncluido;
        this.costoServicioBasico = costoServicioBasico;
    }

    // Método sobrescrito
    @Override
    public double calcularHospedaje() {
        double subtotal = getTarifaBase() * getNumeroNoches();
        double extras = desayunoIncluido ? costoServicioBasico : 0;
        double iva = subtotal * 0.15;

        return subtotal + extras + iva;
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("Habitación Simple. \nDesayuno: " + desayunoIncluido);
    }

    // Sobrecarga
    public double calcularPago(int noches) {
        return noches * getTarifaBase();
    }
}
