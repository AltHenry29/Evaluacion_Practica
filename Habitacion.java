public abstract class Habitacion {
    private String codigo, tipoHabitacion;
    private double tarifaBase;
    private int numeroNoches;
    private boolean disponible=true;

    public Habitacion(String codigo, String tipoHabitacion, double tarifaBase, int numeroNoches, boolean disponible) {
        this.codigo = codigo;
        this.tipoHabitacion = tipoHabitacion;
        setTarifaBase(tarifaBase);
        setNumeroNoches(numeroNoches);
        this.disponible = disponible;
    }

    // Getters y setters con validaciones
    public void setTarifaBase(double tarifaBase) {
        if (tarifaBase > 0) {
            this.tarifaBase = tarifaBase;
        }
    }

    public void setNumeroNoches(int numeroNoches) {
        if (numeroNoches > 0) {
            this.numeroNoches = numeroNoches;
        }
    }

    public double getTarifaBase() { return tarifaBase; }
    public int getNumeroNoches() { return numeroNoches; }
    public String getTipoHabitacion() { return tipoHabitacion; }

    public void registrarReserva() {
        if (disponible==true) {
            disponible = false;
            System.out.println("Reserva registrada correctamente.");
        } else {
            System.out.println("La habitación NO está disponible.");
        }
    }

    // Métodos abstractos
    public abstract double calcularHospedaje();
    public abstract void mostrarDetalle();
}
