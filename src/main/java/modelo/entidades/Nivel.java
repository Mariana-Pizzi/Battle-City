package modelo.entidades;

import modelo.entidades.Bloques.Bloque;
import modelo.excepciones.JugadoresNuloError;
import modelo.excepciones.RelojNuloError;
import modelo.interfaces.Actualizable;

import java.util.List;

public class Nivel implements Actualizable {

    private int numero;
    private Tablero tablero;
    private RegistroEventos eventos;
    private Estado estado;
    private List<TanqueBridge> tjugadores;
    private Base base;
    private Spawn spawn;
    private List<Bloque> bloques;
    private List<TanqueBridge> enemigos;

    public Nivel(List<TanqueBridge> tanques, Base base, List<Bloque> bloques, List<TanqueBridge> enemigos) {
        this.tjugadores = tanques;
        this.base = base;
        this.spawn = new Spawn();
        this.bloques = bloques;
        this.enemigos = enemigos;

        this.numero = 0;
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
        tablero.colocar(spawn);
    }

    private boolean verificarEnemigosVivos() {
        for (TanqueBridge enemigo : enemigos) {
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
            jugador.asignarTanque(tjugadores.get(i));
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
        this.eventos = eventos;
        tablero.setRegistroEventos(eventos);
        if (base != null) {
            base.setRegistroEventos(eventos);
        }
        for (TanqueBridge enemigo : enemigos) {
            enemigo.setRegistroEventos(eventos);
        }
        for (TanqueBridge tanque : tjugadores) {
            tanque.setRegistroEventos(eventos);
        }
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
