public class Suite extends Habitacion {

    private boolean jacuzzi;
    private double servicioPremium;

    public Suite(String codigo, int noches, boolean disponible, boolean jacuzzi, double servicioPremium) {
        super(codigo, "Suite", 80, noches, disponible);
        this.jacuzzi = jacuzzi;
        this.servicioPremium = servicioPremium;
    }

    @Override
    public double calcularHospedaje() {
        double subtotal = getTarifaBase() * getNumeroNoches();
        double extras = jacuzzi ? servicioPremium : 0;
        double iva = subtotal * 0.15;
        return subtotal + extras + iva;
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("Suite con jacuzzi: " + jacuzzi);
    }
}