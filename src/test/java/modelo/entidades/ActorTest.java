package modelo.entidades;

import modelo.interfaces.Visitor;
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

        @Override public void aceptar(Visitor visitor) {}
    }
}