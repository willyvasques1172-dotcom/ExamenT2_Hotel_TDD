package hotel;

import java.time.LocalDate;

public class ReservaHotel {

    // PRUEBA 1: Validar habitación
    public String validarHabitacion(String habitacion) {

        if (habitacion == null || !habitacion.matches("[1-3][0-9]{2}")) {
            return "Ingrese una habitación valida";
        }

        return "Habitación válida";
    }

    // PRUEBA 2: Validar nombre
    public String validarNombre(String nombre) {

        if (nombre == null || !nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]{4,}")) {
            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }

        return "Nombre válido";
    }

    // PRUEBA 3: Validar fecha
    public String validarFecha(String fecha) {

        try {
            LocalDate fechaReserva = LocalDate.parse(fecha);

            if (!fechaReserva.isAfter(LocalDate.now())) {
                return "Debe ingresar una fecha valida";
            }

            return "Fecha válida";

        } catch (Exception e) {
            return "Debe ingresar una fecha valida";
        }
    }

    // PRUEBA 4: Validar campos vacíos
    public String validarDatos(String habitacion, String nombre, String fecha) {

        if (habitacion == null || habitacion.trim().isEmpty()
                || nombre == null || nombre.trim().isEmpty()
                || fecha == null || fecha.trim().isEmpty()) {

            return "Debe ingresar los datos requeridos";
        }

        return "Datos completos";
    }

    // PRUEBA 5: Registrar reserva
    public String registrarReserva(String habitacion, String nombre, String fecha) {

        String datos = validarDatos(habitacion, nombre, fecha);

        if (datos.equals("Debe ingresar los datos requeridos")) {
            return datos;
        }

        String resultadoHabitacion = validarHabitacion(habitacion);

        if (!resultadoHabitacion.equals("Habitación válida")) {
            return resultadoHabitacion;
        }

        String resultadoNombre = validarNombre(nombre);

        if (!resultadoNombre.equals("Nombre válido")) {
            return resultadoNombre;
        }

        String resultadoFecha = validarFecha(fecha);

        if (!resultadoFecha.equals("Fecha válida")) {
            return resultadoFecha;
        }

        return "El registro ha sido exitoso";
    }
}