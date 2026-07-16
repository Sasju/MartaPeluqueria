public class Validador {

    // Hora entre 8 y 17
    public static boolean horaValida(int hora) {
        return hora >= 8 && hora <= 17;
    }

    // Nombre no vacío
    public static boolean nombreValido(String nombre) {

        if (nombre == null) {
            return false;
        }

        return !nombre.trim().isEmpty();
    }

    // Servicio 1, 2 o 3
    public static boolean servicioValido(int servicio) {

        return servicio >= 1 && servicio <= 3;
    }

}