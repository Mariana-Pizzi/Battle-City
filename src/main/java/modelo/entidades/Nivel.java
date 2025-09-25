package modelo.entidades;

import modelo.excepciones.BloqueNuloError;
import modelo.excepciones.JugadoresNuloError;
import modelo.excepciones.RelojNuloError;
import modelo.excepciones.TanqueNuloError;
import modelo.interfaces.Actualizable;

import java.util.List;

public class Nivel implements Actualizable {

    private int numero;
    private Tablero tablero;
    private Estado estado;
    private List<Jugador> jugadores;
    private List<TanqueJugador> tanques;
    private Base base;
    private Spawn spawn;
    private List<Bloque> bloques;
    private List<TanqueEnemigo> enemigos;

    public Nivel(List<TanqueJugador> tanques, Base base, Spawn spawn, List<Bloque> bloques, List<TanqueEnemigo> enemigos) {
        this.tanques = tanques;
        this.base = base;
        this.spawn = spawn;
        this.bloques = bloques;
        this.enemigos = enemigos;

        this.numero = 0;
        this.estado = Estado.CORRIENDO;
        this.tablero = new Tablero();
        llenarTablero();
    }

    private void llenarTablero() {
        for (Bloque bloque : bloques) {
            tablero.colocarEntidadEnCelda(bloque);
        }

        for (TanqueEnemigo enemigo : enemigos) {
            tablero.colocarEntidadEnCelda(enemigo);
        }

        tablero.colocarEntidadEnCelda(base);
        tablero.colocarEntidadEnCelda(spawn);
    }

    private boolean verificarEnemigosVivos() {
        for (TanqueEnemigo enemigo : enemigos) {
            if (enemigo.estaActivo()) {
                return true;
            }
        }
        return false;
    }

    public boolean nivelSuperado() {
        return this.estado == Estado.VICTORIA;
    }

    public void iniciar(List<Jugador> jugadores) {
        if (jugadores == null) {
            throw new JugadoresNuloError();
        }
        for (int i = 0; i < jugadores.size(); i++) {
            Jugador jugador = jugadores.get(i);
            jugador.asignarTanque(tanques.get(i));
            tablero.colocarEntidadEnCelda(tanques.get(i));
        }
        this.estado = Estado.CORRIENDO;
    }


    public Estado verificarEstadoNivel() {
        if (estado == Estado.CORRIENDO) {
            if (!verificarEnemigosVivos()) {
                estado = Estado.VICTORIA;
            } else if (base.estaDestruida()) {
                estado = Estado.DERROTA;
            }
        }
        return estado;
    }

    @Override
    public void actualizar(Reloj reloj) {
        if (reloj == null) {
            throw new RelojNuloError();
        }
        tablero.actualizar(reloj);
        //spawn y cosas con temporizadores corresponde que vayan aca ¿?
    }
}
