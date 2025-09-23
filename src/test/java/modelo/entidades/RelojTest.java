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
}