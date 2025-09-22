package modelo.entidades;

import modelo.excepciones.RelojNuloError;
import modelo.interfaces.Entidad;
import modelo.interfaces.Posicionable;
import modelo.interfaces.RegistroTablero;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Tablero implements RegistroTablero {
    private Grilla grilla;
    private List<Bloque> bloques;
    private List<TanqueEnemigo> enemigos;
    private List<TanqueJugador> tanques;
    private List<Jugador> jugadores;
    private List<Bala> balas;
    private Base base;
    private Spawn spawn;
    private GestorDeColisiones colisiones;

    public Tablero() {
        this.grilla = new Grilla();
        this.bloques = new ArrayList<>();
        this.enemigos = new ArrayList<>();
        this.tanques = new ArrayList<>();
        this.jugadores = new ArrayList<>();
        this.balas = new ArrayList<>();
        this.colisiones = new GestorDeColisiones();
    }

    public void colocarEntidadEnCelda(Entidad entidad) {
        grilla.conversionCelda(entidad.getCoordenada().getX(), entidad.getCoordenada().getY());
        entidad.aceptar(this);
    }

    public boolean hayEnemigosVivos() {
        for (var e : enemigos) {
            if (e.estaActivo()) {
                return true;
            }
        }
        return false;
    }

    public boolean haySpawnsPendientes() {
        return false;
        //conectar con Spawn
    }

    public boolean baseDestruida() {
        return base.estaDestruida();
    }

    @Override public void registrar(Bloque b) { bloques.add(b); }
    @Override public void registrar(Base b)   { this.base = b; }
    @Override public void registrar(Spawn s)  { this.spawn = s; }
    @Override public void registrar(TanqueEnemigo te) { enemigos.add(te); }
    @Override public void registrar(TanqueJugador t) { tanques.add(t); }
    @Override public void registrar(Bala b)   { balas.add(b); }

    public void actualizar(Reloj reloj) {
        if (reloj == null) {
            throw new RelojNuloError();
        }
        for (TanqueEnemigo e : enemigos) {
            if (e.estaActivo()) {
                e.actualizarIa(reloj, this);
            }
        }

        for (Bala b : balas) {
            if (b.estaActivo()) {
                b.actualizar(reloj);
            }
        }

        for (int i = 0; i < balas.size(); i++) {
            Bala bala = balas.get(i);
            if(!bala.estaActivo()) { continue;}
            for (int j = i + 1; j < balas.size(); j++) {
                Bala bala2 = balas.get(j);
                if(!bala2.estaActivo()) { continue;}
                if(colisiones.intersecta(bala, bala2)){
                    colisiones.resolver(bala, bala2);
                }
            }
        }

        for (Bala bala : balas) {
            if(!bala.estaActivo()) { continue;}
            for (Bloque bloque : bloques) {
                if (colisiones.intersecta(bala, bloque)) {
                    colisiones.resolver(bala, bloque);
                }
            }
        }

        for (Bala bala : balas) {
            if(!bala.estaActivo()) { continue;}
            for (TanqueEnemigo e : enemigos) {
                if (e.estaActivo() && colisiones.intersecta(bala, e)) {
                    colisiones.resolver(bala, e);
                }
            }

            for (TanqueJugador tanque : tanques) {
                if (tanque.estaActivo() && colisiones.intersecta(bala, tanque)) {
                    colisiones.resolver(bala, tanque);
                }
            }

            if (base != null && colisiones.intersecta(bala, base)) colisiones.resolver(bala, base);
        }
    }

    public void eliminarBalaFuera() {
        Iterator<Bala> balaIt = balas.iterator();
        while (balaIt.hasNext()) {
            Bala b = balaIt.next();
            if (!grilla.entidadDentroDeLimites(b)) {
                b.destruir();
                balaIt.remove();
            }
        }
    }
}
