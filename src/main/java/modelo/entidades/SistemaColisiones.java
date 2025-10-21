package modelo.entidades;

import modelo.entidades.Bloques.Bloque;

import java.util.ArrayList;
import java.util.List;

public class SistemaColisiones {
    private Intersecciones intersecciones;
    private SistemaPowerUps powerUps;
    private List<Bala> balas;

    public SistemaColisiones(SistemaPowerUps powerUps){
        this.intersecciones = new Intersecciones();
        this.powerUps = powerUps;
        this.balas = new ArrayList<>();
    }

    public void prepararTick(Reloj reloj) {
        intersecciones.prepararTick(reloj);
    }

    private void resolverBalaVsBala() {
        for (int i = 0; i < balas.size(); i++) {
            Bala bala = balas.get(i);
            if (bala.estaActivo()) {
                for (int j = i + 1; j < balas.size(); j++) {
                    Bala bala2 = balas.get(j);
                    if(bala2.estaActivo() && intersecciones.intersecta(bala, bala2)) {
                        intersecciones.resolver(bala, bala2);
                    }
                }
            }
        }
    }

    private void resolverBalaVsBloque(Tablero tablero) {
        for (Bala bala : balas) {
            if(bala.estaActivo()) {
                for (Bloque bloque : tablero.getBloques()) {
                    if (bala.estaActivo() && intersecciones.intersecta(bala, bloque)) {
                        intersecciones.resolver(bala, bloque);
                    }
                }
            }
        }
    }

    private void resolverBalaVsEnemigo(Tablero tablero) {
        for (Bala bala : balas) {
            if (bala.estaActivo()) {
                for (TanqueBridge e : tablero.getEnemigos()) {
                    if (bala.estaActivo() && e.estaActivo() && intersecciones.intersecta(bala, e)) {
                        boolean estabaActivo = e.estaActivo();
                        intersecciones.resolver(bala, e);
                        if (estabaActivo && !e.estaActivo()) {
                            powerUps.intentarDropearPowerUp();
                        }
                    }
                }
            }
        }
    }

    private void resolverBalaVsJugador(Tablero tablero) {
        for (Bala bala : balas) {
            if (bala.estaActivo()) {
                for (TanqueBridge tanque : tablero.getTanquesJugadores()) {
                    if (bala.estaActivo() && tanque.estaActivo() && intersecciones.intersecta(bala, tanque)) {
                        intersecciones.resolver(bala, tanque);
                    }
                }
            }
        }
    }

    private void resolverBalaVsBase(Tablero tablero) {
        for (Bala bala : balas) {
            if (bala.estaActivo()) {
                if (tablero.getBase() != null && intersecciones.intersecta(bala, tablero.getBase())) {
                    intersecciones.resolver(bala, tablero.getBase());
                }
            }
        }
    }

    private void aplicarMovimientosPendientes(Tablero tablero) {
        List<TanqueBridge> tanquesTotales = new ArrayList<>();
        List<TanqueBridge> te = tablero.getEnemigos();
        List<TanqueBridge> tj = tablero.getTanquesJugadores();
        tanquesTotales.addAll(te);
        tanquesTotales.addAll(tj);
        for (TanqueBridge t : tanquesTotales) {
            if (!t.estaActivo()) continue;
            Coordenada d = t.consumirMovimientoPendiente();
            if (d != null) moverSiSePuede(tablero, t, d);
        }

    }

    private void moverSiSePuede(Tablero tablero, TanqueBridge t, Coordenada d) {
        double vel = t.getVelocidadPx();

        if (puedeAvanzar(tablero, t, d)) {
            t.getCoordenada().trasladar((int) d.getX(), (int) d.getY(), vel);
            return;
        }
    }

    private boolean colisionaConTanque(List<TanqueBridge> tanques, TanqueBridge actual, Rect rectFuturo) {
        for (TanqueBridge otro : tanques) {
            if (otro == actual || !otro.estaActivo()) continue;
            if (intersecciones.intersecta(rectFuturo, otro.delimitar())) {
                return true;
            }
        }
        return false;
    }


    private boolean puedeAvanzar(Tablero tablero, TanqueBridge t, Coordenada d) {
        if (d == null) return true;

        double vel = t.getVelocidadPx();
        double nx = t.getCoordenada().getX() + d.getX() * vel;
        double ny = t.getCoordenada().getY() + d.getY() * vel;

        Rect rectFuturo = new Rect(new Coordenada(nx, ny), t.getTamano());

        if(!tablero.dentroDeLimites(rectFuturo)) return false;

        for (Bloque b : tablero.getBloques()) {
            if (b.estaDestruido()) continue;
            if (!rectFuturo.intersecta(b.delimitar())) continue;
            if (!intersecciones.resolver(b, t)) return false;
        }

        if (colisionaConTanque(tablero.getEnemigos(), t, rectFuturo)) return false;
        if (colisionaConTanque(tablero.getTanquesJugadores(), t, rectFuturo)) return false;

        return true;
    }

    public void resolverColisiones(Tablero tablero, Reloj reloj) {
        balas = tablero.getBalas();
        resolverBalaVsBala();
        resolverBalaVsBloque(tablero);
        resolverBalaVsEnemigo(tablero);
        resolverBalaVsJugador(tablero);
        resolverBalaVsBase(tablero);

        aplicarMovimientosPendientes(tablero);
        powerUps.resolverPowerUpVsJugador(intersecciones, tablero, reloj);
    }

    public void setRegistroEventos(RegistroEventos eventos) {
        intersecciones.setRegistroEventos(eventos);
    }
}
