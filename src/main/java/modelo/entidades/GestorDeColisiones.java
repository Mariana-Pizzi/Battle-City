package modelo.entidades;

import java.util.*;

public class GestorDeColisiones {

    public void resolver(List<Bala> balas,
                         List<Bloque> bloques,
                         List<TanqueJugador> jugadores,
                         List<TanqueEnemigo> enemigos,
                         Base base,
                         Grilla grilla) {

        eliminarBalasEntreSi(balas, grilla);
        gestionarBalasContraBloques(balas, bloques);
        gestionarBalasContraTanques(balas, jugadores, enemigos);
        gestionarBalasContraBase(balas, base);
    }

    private void gestionarBalasContraBase(List<Bala> balas, Base base) {
        Iterator<Bala> it = balas.iterator();
        while (it.hasNext()) {
            Bala b = it.next();
            if (!b.estaActivo()) continue;
            if (intersecta(b, base)) {
                base.recibirDano(b.getDano());
                b.destruir();
                it.remove();
            }
        }

    }

    //fijarse que ya lo habia implementado en otro lado
    private boolean intersecta(Entidad a, Entidad b) {
        double ax1 = a.getCoordenada().getX();
        double ay1 = a.getCoordenada().getY();
        double ax2 = ax1 + a.getTamano().getAncho();
        double ay2 = ay1 + a.getTamano().getLargo();

        double bx1 = b.getCoordenada().getX();
        double by1 = b.getCoordenada().getY();
        double bx2 = bx1 + b.getTamano().getAncho();
        double by2 = by1 + b.getTamano().getLargo();

        return ax1 < bx2 && ax2 > bx1 && ay1 < by2 && ay2 > by1;
    }

    private void gestionarBalasContraTanques(List<Bala> balas, List<TanqueJugador> jugadores, List<TanqueEnemigo> enemigos) {
        Set<Bala> aEliminar = new HashSet<>();

        for (Bala bala : balas) {
            if (!bala.estaActivo() || aEliminar.contains(bala)) { continue;}

            for (TanqueEnemigo enemigo : enemigos) {
                if(!enemigo.estaActivo()) { continue; }
                if (intersecta(bala, enemigo)) {
                    enemigo.recibirDano(bala.getDano());
                    bala.destruir();
                    aEliminar.add(bala);
                    break;
                }
            }
            if(aEliminar.contains(bala)) { continue; }

            for (TanqueJugador jugador : jugadores) {
                if (!jugador.estaActivo()) { continue; }
                if (intersecta(bala, jugador)) {
                    jugador.recibirDano(bala.getDano());
                    bala.destruir();
                    aEliminar.add(bala);
                    break;
                }
            }
        }
        if (!aEliminar.isEmpty()) {balas.removeAll(aEliminar);}

    }

    private void gestionarBalasContraBloques(List<Bala> balas, List<Bloque> bloques) {
        Set<Bala> balasFuera = new HashSet<>();
        Set<Bloque> bloquesFuera =  new HashSet<>();

        for (Bala bala : balas) {
            if(!bala.estaActivo() || balasFuera.contains(bala)) {
                continue;
            }
            for (Bloque bloque : bloques) {
                if (bloquesFuera.contains(bloque)) { continue; }
                if (!intersecta(bala, bloque)) { continue; }

                ImpactoBloque resultado = bloque.reaccionarAlImpacto(bala);
                if(resultado.destruirBala) {
                    bala.destruir();
                    balasFuera.add(bala);
                }
                if(resultado.destruirBloque) {
                    bloquesFuera.add(bloque);
                }
                break;
            }
        }

        if(!balasFuera.isEmpty()) {
            balas.removeAll(balasFuera);
        }

        if(!bloquesFuera.isEmpty()) {
            bloques.removeAll(bloquesFuera);
        }

    }

    private void eliminarBalasEntreSi(List<Bala> balas, Grilla grilla) {
        int cantidadBalas = balas.size();
        Set<Bala> aEliminar = new HashSet<>();
        for (int i = 0; i < cantidadBalas; i++) {
            Bala bala = balas.get(i);
            if (!bala.estaActivo() || aEliminar.contains(bala)) {
                continue;
            }
            for (int j = i + 1; j < cantidadBalas; j++) {
                Bala bala2 = balas.get(j);
                if (bala2.estaActivo() || aEliminar.contains(bala2)) {
                    continue;
                }
                if (intersecta(bala, bala2)) {
                    bala.destruir();
                    aEliminar.add(bala);
                    bala2.destruir();
                    aEliminar.add(bala2);
                    break;
                }
            }
        }
        if(!aEliminar.isEmpty()) {
            balas.removeAll(aEliminar);
        }
    }




}
