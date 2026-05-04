public class HabitacionFamiliar extends Habitacion {

    private int capacidadPersonas;
    private double descuentoFamiliar;

    public HabitacionFamiliar(String codigo, int noches, boolean disponible, int capacidad, double descuento) {
        super(codigo, "Familiar", 60, noches, disponible);
        this.capacidadPersonas = capacidad;
        this.descuentoFamiliar = descuento;
    }

    @Override
    public double calcularHospedaje() {
        double subtotal = getTarifaBase() * getNumeroNoches();
        double descuentoAplicado = subtotal * (descuentoFamiliar / 100);
        double iva = subtotal * 0.15;

        return subtotal - descuentoAplicado + iva;
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("Habitación Familiar. Capacidad: " + capacidadPersonas);
    }
}
