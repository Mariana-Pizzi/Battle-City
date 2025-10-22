package modelo.entidades;

import modelo.entidades.bloques.Bloque;
import modelo.excepciones.JugadoresNuloError;
import modelo.excepciones.RelojNuloError;
import modelo.interfaces.Actualizable;

import java.util.List;

public class Nivel implements Actualizable {
    final private Tablero tablero;
    private Estado estado;
    final private List<TanqueBridge> tjugadores;
    final private Base base;
    final private Spawn spawn;
    final private List<Bloque> bloques;
    final private List<TanqueBridge> enemigos;

    public Nivel(List<TanqueBridge> tanques, Base base, List<Bloque> bloques, List<TanqueBridge> enemigos) {
        this.tjugadores = tanques;
        this.base = base;
        this.spawn = new Spawn();
        this.bloques = bloques;
        this.enemigos = enemigos;
        this.estado = Estado.CORRIENDO;
        this.tablero = new Tablero();
        llenarTablero();
    }

    private void llenarTablero() {
        for (Bloque bloque : bloques) {
            tablero.colocar(bloque);
        }

        for (TanqueBridge enemigo : enemigos) {
            tablero.colocar(enemigo);
        }

        tablero.colocar(base);
    }

    private boolean verificarEnemigosVivos() {
        for (TanqueBridge enemigo : enemigos) {
            if (enemigo.estaActivo()) {
                return true;
            }
        }
        return false;
    }

    public void iniciar(List<Jugador> jugadores) {
        if (jugadores == null) {
            throw new JugadoresNuloError();
        }
        for (int i = 0; i < jugadores.size(); i++) {
            tablero.colocar(tjugadores.get(i));
        }
        this.estado = Estado.CORRIENDO;
    }

    public Estado verificarEstadoNivel() {
        if (estado == Estado.CORRIENDO) {
            if (base.estaDestruida() || !tablero.hayJugadoresVivos()) {
                estado = Estado.DERROTA;
            } else if (!verificarEnemigosVivos()) {
                estado = Estado.VICTORIA;
            }
        }
        return estado;
    }

    public Tablero getTablero() {
        return tablero;
    }

    public void setRegistroEventos(RegistroEventos eventos) {
        tablero.setRegistroEventos(eventos);
        eventos.aplicar(eventos, base, enemigos, tjugadores);
    }

    @Override
    public void actualizar(Reloj reloj) {
        if (reloj == null) {
            throw new RelojNuloError();
        }
        spawn.tick(reloj, tablero);
        tablero.actualizar(reloj);
        verificarEstadoNivel();
    }
}
