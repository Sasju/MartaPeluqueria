import java.util.Scanner;

public class Operaciones {

    // Máximo de reservas
    static final int MAX = 10;

    // Arreglos paralelos
    static String[] clientes = new String[MAX];
    static int[] horas = new int[MAX];
    static int[] servicios = new int[MAX];

    // Cantidad de reservas realizadas
    static int contador = 0;

    // Precios de los servicios
    static final int CORTE = 20000;
    static final int TINTE = 50000;
    static final int MANICURE = 30000;

    // ==========================
    // AGENDAR
    // ==========================

    public static void agendar(Scanner sc) {

        if (contador == MAX) {
            System.out.println("\nNo hay más cupos disponibles.");
            return;
        }

        sc.nextLine();

        System.out.print("\nNombre del cliente: ");
        String nombre = sc.nextLine();

        if (!Validador.nombreValido(nombre)) {
            System.out.println("Nombre inválido.");
            return;
        }

        System.out.print("Hora (8 - 17): ");
        int hora = sc.nextInt();

        if (!Validador.horaValida(hora)) {
            System.out.println("Hora inválida.");
            return;
        }

        // Verificar hora ocupada
        for (int i = 0; i < contador; i++) {
            if (horas[i] == hora) {
                System.out.println("La hora ya está ocupada.");
                return;
            }
        }

        System.out.println("\nServicios:");
        System.out.println("1. Corte ($20.000)");
        System.out.println("2. Tinte ($50.000)");
        System.out.println("3. Manicure ($30.000)");

        System.out.print("Seleccione: ");
        int servicio = sc.nextInt();

        if (!Validador.servicioValido(servicio)) {
            System.out.println("Servicio inválido.");
            return;
        }

        clientes[contador] = nombre;
        horas[contador] = hora;
        servicios[contador] = servicio;

        contador++;

        System.out.println("\nReserva registrada correctamente.");
    }

    // ==========================
    // LISTAR
    // ==========================

    public static void listar() {

        if (contador == 0) {
            System.out.println("\nNo existen reservas.");
            return;
        }

        System.out.println("\n========= RESERVAS =========");

        for (int i = 0; i < contador; i++) {

            System.out.println((i + 1) + ".");

            System.out.println("Cliente : " + clientes[i]);
            System.out.println("Hora    : " + horas[i] + ":00");
            System.out.println("Servicio: " + nombreServicio(servicios[i]));

            System.out.println("----------------------------");
        }

    }

    // ==========================
    // CANCELAR
    // ==========================

    public static void cancelar(Scanner sc) {

        if (contador == 0) {

            System.out.println("\nNo hay reservas.");
            return;
        }

        listar();

        System.out.print("Número de reserva a cancelar: ");

        int pos = sc.nextInt();

        if (pos < 1 || pos > contador) {

            System.out.println("Reserva inexistente.");
            return;
        }

        pos--;

        for (int i = pos; i < contador - 1; i++) {

            clientes[i] = clientes[i + 1];
            horas[i] = horas[i + 1];
            servicios[i] = servicios[i + 1];

        }

        clientes[contador - 1] = null;
        horas[contador - 1] = 0;
        servicios[contador - 1] = 0;

        contador--;

        System.out.println("\nReserva cancelada correctamente.");

    }

    // ==========================
    // REPORTE
    // ==========================

    public static void reporte() {

        System.out.println("\n========= REPORTE =========");

        System.out.println("Total reservas: " + contador);

        int dinero = 0;

        for (int i = 0; i < contador; i++) {

            switch (servicios[i]) {

                case 1:
                    dinero += CORTE;
                    break;

                case 2:
                    dinero += TINTE;
                    break;

                case 3:
                    dinero += MANICURE;
                    break;
            }

        }

        System.out.println("Dinero facturado: $" + dinero);

    }

    // ==========================
    // MÉTODO AUXILIAR
    // ==========================

    public static String nombreServicio(int servicio) {

        switch (servicio) {

            case 1:
                return "Corte";

            case 2:
                return "Tinte";

            case 3:
                return "Manicure";

            default:
                return "Desconocido";
        }

    }

}