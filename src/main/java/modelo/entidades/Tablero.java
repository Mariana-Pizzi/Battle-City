package modelo.entidades;

import modelo.excepciones.RelojNuloError;
import modelo.interfaces.Actualizable;
import modelo.interfaces.Colocable;
import modelo.interfaces.Entidad;
import modelo.interfaces.Visitor;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Tablero implements Visitor, Actualizable {
    private Grilla grilla;
    private List<Bloque> bloques;
    private List<TanqueEnemigo> enemigos;
    private List<TanqueJugador> tanques;
    private List<Jugador> jugadores;
    private List<Bala> balas;
    private Base base;
    private Spawn spawn;
    private Intersecciones colisiones;

    public Tablero() {
        this.grilla = new Grilla();
        this.bloques = new ArrayList<>();
        this.enemigos = new ArrayList<>();
        this.tanques = new ArrayList<>();
        this.jugadores = new ArrayList<>();
        this.balas = new ArrayList<>();
        this.colisiones = new Intersecciones();
    }

    public void colocar(Colocable colocable) {
        grilla.conversionCelda(colocable.getCoordenada().getX(), colocable.getCoordenada().getY());
        colocable.colocarEn(this);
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

    @Override public void visitarBloque(Bloque b) { bloques.add(b); }
    @Override public void visitarBase(Base b)   { this.base = b; }
    @Override public void visitarSpawn(Spawn s)  { this.spawn = s; }
    @Override public void visitarTanqueEnemigo(TanqueEnemigo te) { enemigos.add(te); }
    @Override public void visitarTanqueJugador(TanqueJugador t) { tanques.add(t); }
    @Override public void visitarBala(Bala b)   { balas.add(b); }

    private void resolverColisiones() {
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

    private void registrarNuevasBalas() {
        for (TanqueEnemigo enemigo : enemigos) {
            Bala bala = enemigo.consumirDisparoPendiente();
            if (bala != null) {
                colocar(bala);
            }
        }

        for (TanqueJugador jugador : tanques) {
            Bala bala = jugador.consumirDisparoPendiente();
            if (bala != null) {
                colocar(bala);
            }
        }
    }

    @Override
    public void actualizar(Reloj reloj) {
        if (reloj == null) {
            throw new RelojNuloError();
        }
        for (TanqueJugador tj : tanques) {
            tj.prepararTick(reloj);
        }

        resolverColisiones();

        for (TanqueEnemigo e : enemigos) {
            if (e.estaActivo()) {
                e.actualizar(reloj);
            }
        }

        registrarNuevasBalas();
        colisiones.prepararTick(reloj);
        resolverColisiones();

        for (Bala b : balas) {
            if (b.estaActivo()) {
                b.actualizar(reloj);
            }
        }

        resolverColisiones();
    }
}
