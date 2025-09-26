package modelo.entidades;

import java.util.ArrayList;
import java.util.List;

public class SistemaColisiones {
    private Intersecciones intersecciones;
    private SistemaPowerUps powerUps;
    private List<Bala> balas;

    public SistemaColisiones(){
        this.intersecciones = new Intersecciones();
        this.powerUps = new SistemaPowerUps();
        this.balas = new ArrayList<>();
    }

    public void prepararTick(Reloj reloj) {
        intersecciones.prepararTick(reloj);
    }

    private void resolverBalaVsBala(Tablero tablero) {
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
                for (TanqueEnemigo e : tablero.getEnemigos()) {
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
                for (TanqueJugador tanque : tablero.getTanquesJugadores()) {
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



    public void resolverColisiones(Tablero tablero, Reloj reloj) {
        balas = tablero.getBalas();
        resolverBalaVsBala(tablero);
        resolverBalaVsBloque(tablero);
        resolverBalaVsEnemigo(tablero);
        resolverBalaVsJugador(tablero);
        resolverBalaVsBase(tablero);

        powerUps.resolverPowerUpVsJugador(intersecciones, tablero, reloj);
    }
}
