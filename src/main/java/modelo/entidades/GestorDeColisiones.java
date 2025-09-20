package modelo.entidades;

import modelo.excepciones.BalaNulaError;
import modelo.excepciones.BaseNulaError;
import modelo.excepciones.BloqueNuloError;
import modelo.excepciones.TanqueNuloError;
import modelo.interfaces.Entidad;

public class GestorDeColisiones {

    public void resolver(Bala unaBala, Bala otraBala) {
        if (unaBala == null || otraBala == null) {
            throw new BalaNulaError();
        }
        unaBala.destruir();
        otraBala.destruir();
    }

    public void resolver(Bala bala, Bloque bloque) {
        if (bala == null) {
            throw new BalaNulaError();
        }
        if (bloque == null) {
            throw new BloqueNuloError();
        }
        ImpactoBloque impacto = bloque.reaccionarAlImpacto(bala);
        if(impacto.destruirBala) {
            bala.destruir();
        }
        if(impacto.destruirBloque) {
            bloque.marcarDestruido();
        }
    }

    public void resolver(Bala bala, TanqueJugador tanque) {
        if (bala == null) {
            throw new BalaNulaError();
        }
        if(tanque == null) {
            throw new TanqueNuloError();
        }
        tanque.recibirDano(bala.getDano());
        bala.destruir();
    }

    public void resolver(Bala bala, TanqueEnemigo enemigo) {
        if (bala == null) {
            throw new BalaNulaError();
        }
        if(enemigo == null) {
            throw new TanqueNuloError();
        }
        enemigo.recibirDano(bala.getDano());
        bala.destruir();
    }

    public void resolver(Bala bala, Base base) {
        if (bala == null) {
            throw new BalaNulaError();
        }
        if(base == null) {
            throw new BaseNulaError();
        }
        base.recibirDano(bala.getDano());
        bala.destruir();
    }

    public boolean resolver(Bloque bloque, Tanque tanque) {
        if (bloque == null) {
            throw new BloqueNuloError();
        }
        if (tanque == null) {
            throw new TanqueNuloError();
        }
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
