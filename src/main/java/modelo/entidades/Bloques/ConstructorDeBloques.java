package modelo.entidades.Bloques;

import modelo.entidades.Coordenada;
import modelo.interfaces.BloqueFactory;

public class ConstructorDeBloques {
    public Bloque crearBloque(Coordenada coordenada, BloqueFactory fabrica) {
        return new Bloque(coordenada, fabrica.crearTerreno(), fabrica.crearResistencia(), fabrica.crearImpacto(), fabrica.tipoSprite());
    }
}
