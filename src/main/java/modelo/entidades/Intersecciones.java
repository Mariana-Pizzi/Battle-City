package modelo.entidades;

import modelo.entidades.Bloques.Bloque;
import modelo.excepciones.BalaNulaError;
import modelo.excepciones.BaseNulaError;
import modelo.excepciones.BloqueNuloError;
import modelo.excepciones.TanqueNuloError;
import modelo.interfaces.Delimitable;
import modelo.interfaces.ResolucionColisiones;

public class Intersecciones implements ResolucionColisiones {
    private Reloj relojActual;
    private RegistroEventos eventos;

    public void prepararTick(Reloj reloj) {
        this.relojActual = reloj;
    }

    public void setRegistroEventos(RegistroEventos eventos) {
        this.eventos = eventos;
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
        if (eventos != null) {
            EventoSonido evento = impacto.getEvento();
            if (evento != null) {
                eventos.registrar(evento);
            }
        }
        if(impacto.destruirBala) {
            bala.destruir();
        }
        if(impacto.destruirBloque) {
            bloque.destruir();
        }
    }

    @Override
    public void resolver(Bala bala, TanqueBridge tanque) {
        if (bala == null) {
            throw new BalaNulaError();
        }
        if(tanque == null) {
            throw new TanqueNuloError();
        }
        tanque.recibirImpacto(bala, relojActual);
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
