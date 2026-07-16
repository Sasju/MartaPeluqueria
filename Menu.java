import java.util.Scanner;

public class Menu {

    public static void mostrarMenu() {

        System.out.println("\n=================================");
        System.out.println("      MARTA PELUQUERÍA");
        System.out.println("=================================");
        System.out.println("1. Agendar reserva");
        System.out.println("2. Listar reservas");
        System.out.println("3. Cancelar reserva");
        System.out.println("4. Reporte del día");
        System.out.println("5. Salir");
        System.out.println("=================================");
    }

    public static int leerOpcion(Scanner sc) {

        System.out.print("Seleccione una opción: ");

        while (!sc.hasNextInt()) {
            System.out.println("Debe ingresar un número.");
            sc.next();
            System.out.print("Seleccione una opción: ");
        }

        return sc.nextInt();
    }

}