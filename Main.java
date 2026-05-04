import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nombre del huésped: ");
        String nombre = sc.nextLine();

        System.out.print("Número de noches: ");
        int noches = sc.nextInt();

        System.out.print("Tipo de habitación (1 Simple, 2 Suite, 3 Familiar): ");
        int tipo = sc.nextInt();

        Habitacion h = null;

        switch(tipo) {
            case 1:
                h = new HabitacionSimple("H001", noches, true, true, 8.0);
                break;
            case 2:
                h = new Suite("S001", noches, true, true, 20.0);
                break;
            case 3:
                h = new HabitacionFamiliar("F001", noches, true, 5, 10);
                break;
        }

        System.out.println("\n--- FACTURA ---");
        System.out.println("Huésped: " + nombre);
        h.mostrarDetalle();

        double total = h.calcularHospedaje();
        System.out.println("Total a pagar: $" + total);

        System.out.println("\nGRACIAS POR SU RESERVA");
    }
}