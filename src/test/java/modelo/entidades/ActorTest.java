package modelo.entidades;

import modelo.excepciones.NumeroNegativoActorError;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ActorTest {

    static class ActorPrueba extends Actor {
        ActorPrueba(double x, double y, int ancho, int alto) {
            super(x, y, ancho, alto);
        }
    }

    @Nested
    class ValoresNegativos {
        @Test
        void testCrearConAnchoNegativoDebeLanzarError(){
            assertThrows(NumeroNegativoActorError.class, () -> new ActorPrueba(10.6, 4.5, -2, 18));
        }

        @Test
        void testCrearConLargoNegativoDebeLanzarError(){
            assertThrows(NumeroNegativoActorError.class, () -> new ActorPrueba(10.6, 4.5, 2, -18));
        }

    }

    @Nested
    class Colisiones {
        @Test
        void testEntidadesNoColicionanDebeDevolverFalse(){
            Actor actor = new ActorPrueba(10.6, 4.5, 20, 20);
            Actor otraActor = new ActorPrueba(40, 5, 20, 20);
            assertFalse(actor.colicionaCon(otraActor));
        }

        @Test
        void testEntidadesColicionanDebeDevolverTrue(){
            Actor actor = new ActorPrueba(10.6, 4.5, 20, 20);
            Actor otraActor = new ActorPrueba(10, 5, 20, 20);
            assertTrue(actor.colicionaCon(otraActor));
        }
    }
}