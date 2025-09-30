package modelo.entidades;

import modelo.excepciones.BalaNulaError;
import modelo.excepciones.BaseNulaError;
import modelo.excepciones.BloqueNuloError;
import modelo.excepciones.TanqueNuloError;
import modelo.interfaces.Delimitable;
import modelo.interfaces.ResolucionColisiones;

public class Intersecciones implements ResolucionColisiones {
    private Reloj relojActual;

    public void prepararTick(Reloj reloj) {
        this.relojActual = reloj;
    }

    @Override
    public void resolver(Bala unaBala, Bala otraBala) {
        if (unaBala == null || otraBala == null) {
            throw new BalaNulaError();
        }
        unaBala.destruir();
        otraBala.destruir();
    }

    @Override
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
            bloque.destruir();
        }
    }
    /*
    @Override
    public void resolver(Bala bala, TanqueBridge enemigo) {
        if (bala == null) {
            throw new BalaNulaError();
        }
        if(enemigo == null) {
            throw new TanqueNuloError();
        }
        bala.herir(enemigo);
        bala.destruir();
    }

     */

    @Override
    public void resolver(Bala bala, TanqueBridge tanque) {
        if (bala == null) {
            throw new BalaNulaError();
        }
        if(tanque == null) {
            throw new TanqueNuloError();
        }
        if (bala.esJugador() && tanque.getOrigenBala() == OrigenBala.JUGADOR) {
            tanque.congelar(relojActual);
        } else {
            bala.herir(tanque);
        }
        bala.destruir();
    }

    @Override
    public void resolver(Bala bala, Base base) {
        if (bala == null) {
            throw new BalaNulaError();
        }
        if(base == null) {
            throw new BaseNulaError();
        }
        bala.herir(base);
        bala.destruir();
    }

    @Override
    public boolean resolver(Bloque bloque, TanqueBridge tanque) {
        if (bloque == null) {
            throw new BloqueNuloError();
        }
        if (tanque == null) {
            throw new TanqueNuloError();
        }
        return bloque.permitePasoDe(tanque);
    }

    public boolean intersecta(Delimitable a, Delimitable b) {
        return a.delimitar().intersecta(b.delimitar());
    }

}
