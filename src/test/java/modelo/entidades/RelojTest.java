package modelo.entidades;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RelojTest {

    @Test
    void testAvanzarDebeActualizarDeltaEnMilisegundosPositivo() {
        Reloj reloj = new Reloj();
        reloj.avanzar();
        assertTrue(reloj.milisDesdeUltimoAvance() >= 0);
    }

    @Test
    @DisplayName("programarDentroDeMs(0) debe ejecutar la accion en el siguiente avance")
    void testProgramarDentroDeMsEjecutaAccion() {
        Reloj reloj = new Reloj();
        final boolean[] ejecutado = {false};
        reloj.programarDentroDeMs(() -> ejecutado[0] = true, 0);
        reloj.avanzar();
        assertTrue(ejecutado[0]);
    }
}