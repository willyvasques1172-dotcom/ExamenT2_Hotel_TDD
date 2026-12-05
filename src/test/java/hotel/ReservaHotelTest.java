package hotel;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ReservaHotelTest {

    // PRUEBA 1: Habitación inválida
    @Test
    void habitacionInvalida() {
        ReservaHotel reserva = new ReservaHotel();

        String resultado = reserva.validarHabitacion("456");

        assertEquals("Ingrese una habitación valida", resultado);
    }

    // PRUEBA 2: Nombre inválido
    @Test
    void nombreInvalido() {
        ReservaHotel reserva = new ReservaHotel();

        String resultado = reserva.validarNombre("Ana");

        assertEquals(
                "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres",
                resultado
        );
    }

    // PRUEBA 3: Fecha inválida
    @Test
    void fechaInvalida() {
        ReservaHotel reserva = new ReservaHotel();

        String resultado = reserva.validarFecha("2020-01-01");

        assertEquals("Debe ingresar una fecha valida", resultado);
    }

    // PRUEBA 4: Campos vacíos
    @Test
    void camposVacios() {
        ReservaHotel reserva = new ReservaHotel();

        String resultado = reserva.validarDatos("", "", "");

        assertEquals("Debe ingresar los datos requeridos", resultado);
    }

    // PRUEBA 5: Registro exitoso
    @Test
    void registroExitoso() {
        ReservaHotel reserva = new ReservaHotel();

        String fecha = LocalDate.now().plusDays(1).toString();

        String resultado = reserva.registrarReserva(
                "101",
                "Carlos",
                fecha
        );

        assertEquals("El registro ha sido exitoso", resultado);
    }
}