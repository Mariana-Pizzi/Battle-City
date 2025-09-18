package modelo.entidades;

import java.util.*;

public class GestorDeColisiones {

    public void resolver(Bala unaBala, Bala otraBala) {
        unaBala.destruir();
        otraBala.destruir();
    }

    public void resolver(Bala bala, Bloque bloque) {
        ImpactoBloque impacto = bloque.reaccionarAlImpacto(bala);
        if(impacto.destruirBala) {
            bala.destruir();
        }
    }

    public void resolver(Bala bala, BloqueLadrillo ladrillo) {
        ImpactoBloque impacto = ladrillo.reaccionarAlImpacto(bala);
        if(impacto.destruirBala) {
            bala.destruir();
        }
        if(impacto.destruirBloque){
            ladrillo.recibirDano(bala.getDano());
        }
    }

    public void resolver(Bala bala, TanqueJugador tanque) {
        tanque.recibirDano(bala.getDano());
        bala.destruir();
    }

    public void resolver(Bala bala, TanqueEnemigo enemigo) {
        enemigo.recibirDano(bala.getDano());
        bala.destruir();
    }

    public void resolver(Bala bala, Base base) {
        base.recibirDano(bala.getDano());
        bala.destruir();
    }

    public boolean resolver(Bloque bloque, Tanque tanque) {
        return bloque.bloqueaPasoDe(tanque);
    }

    //fijarse que ya lo habia implementado en otro lado
    public boolean intersecta(Entidad a, Entidad b) {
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

}
