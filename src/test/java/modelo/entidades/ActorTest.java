package modelo.entidades;

import modelo.interfaces.RegistroTablero;
import modelo.interfaces.TerrenoStrategy;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ActorTest {
    static class ActorPrueba extends Actor {
        ActorPrueba(Coordenada c, Tamano t) {
            super(c, t);
        }

        @Override
        public boolean permitePasoCon(TerrenoStrategy strategy) {
            throw new UnsupportedOperationException("No se usa en estos tests");
        }

        @Override public void aceptar(RegistroTablero r) {}
    }


    @Nested
    class Colisiones {
        @Test
        void testEntidadesNoColicionanDebeDevolverFalse(){
            Actor actor = new ActorPrueba(new Coordenada(10.6, 4.5), new Tamano(20, 20));
            Actor otraActor = new ActorPrueba(new Coordenada(40, 5), new Tamano(20, 20));
            assertFalse(actor.colicionaCon(otraActor));
        }

        @Test
        void testEntidadesColicionanDebeDevolverTrue(){
            Actor actor = new ActorPrueba(new Coordenada(10.6, 4.5), new Tamano(20, 20));
            Actor otraActor = new ActorPrueba(new Coordenada(10.6, 4.5), new Tamano(20, 20));
            assertTrue(actor.colicionaCon(otraActor));
        }
    }
}