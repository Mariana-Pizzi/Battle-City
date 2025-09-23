package modelo.entidades;

import modelo.excepciones.BloqueNuloError;
import modelo.excepciones.JugadoresNuloError;
import modelo.excepciones.RelojNuloError;
import modelo.excepciones.TanqueNuloError;
import modelo.interfaces.Actualizable;

import java.util.List;

public class Nivel implements Actualizable {

    private int numero;
    private Tablero tablero;
    private Estado estado;
    private List<Jugador> jugadores;
    private List<TanqueJugador> tanques;
    private Base base;
    private Spawn spawn;

    private List<BloqueAgua> bloquesAgua;
    private List<BloqueAcero> bloquesAcero;
    private List<BloqueBosque> bloquesBosque;
    private List<BloqueLadrillo> bloquesLadrillo;

    private List<TanqueRapido> enemigosRapidos;
    private List<TanqueBasico> enemigosBasicos;
    private List<TanqueBlindado> enemigosBlindados;
    private List<TanquePotente> enemigosPotentes;

    public Nivel(List<TanqueJugador> tanques, Base base, Spawn spawn,
                 List<BloqueAgua> bAgua, List<BloqueAcero> bAcero, List<BloqueBosque> bBosque, List<BloqueLadrillo> bLadrillo,
                 List<TanqueRapido> eRapido, List<TanqueBasico> eBasico, List<TanqueBlindado> eReforzado, List<TanquePotente> ePotentes) {
        this.tanques = tanques;
        this.base = base;
        this.spawn = spawn;
        this.bloquesAgua = bAgua;
        this.bloquesAcero = bAcero;
        this.bloquesBosque = bBosque;
        this.bloquesLadrillo = bLadrillo;
        this.enemigosRapidos = eRapido;
        this.enemigosBasicos = eBasico;
        this.enemigosBlindados = eReforzado;
        this.enemigosPotentes = ePotentes;

        this.numero = 0;
        this.estado = Estado.CORRIENDO;
        this.tablero = new Tablero();
        llenarTablero(bAcero, bAgua, bBosque, bLadrillo);
    }

    private void colocarBloque(List<? extends Bloque> bloques){
        if (bloques == null) {
            throw new BloqueNuloError();
        }
        for (Bloque bloque : bloques) {
            tablero.colocarEntidadEnCelda(bloque);
        }
    }

    private void colocarTanque(List<? extends Tanque> tanques){
        if (tanques == null) {
            throw new TanqueNuloError();
        }
        for (Tanque tanque : tanques) {
            tablero.colocarEntidadEnCelda(tanque);
        }
    }

    private void llenarTablero(List<BloqueAcero> bloquesAcero, List<BloqueAgua> bloquesAgua, List<BloqueBosque> bloquesBosque, List<BloqueLadrillo> bloquesLadrillo) {
        if (bloquesAcero == null || bloquesAgua == null || bloquesBosque == null || bloquesLadrillo == null) {
            throw new BloqueNuloError();
        }
        colocarBloque(bloquesAcero);
        colocarBloque(bloquesAgua);
        colocarBloque(bloquesBosque);
        colocarBloque(bloquesLadrillo);

        colocarTanque(enemigosBasicos);
        colocarTanque(enemigosRapidos);
        colocarTanque(enemigosBlindados);
        colocarTanque(enemigosPotentes);

        tablero.colocarEntidadEnCelda(base);
        tablero.colocarEntidadEnCelda(spawn);
    }

    private boolean verificarEnemigosVivos() {
        for (TanqueBasico e : enemigosBasicos) if (e.estaActivo()) return true;
        for (TanqueRapido e : enemigosRapidos) if (e.estaActivo()) return true;
        for (TanqueBlindado e : enemigosBlindados) if (e.estaActivo()) return true;
        for (TanquePotente e : enemigosPotentes) if (e.estaActivo()) return true;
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
            jugador.asignarTanque(tanques.get(i));
            tablero.colocarEntidadEnCelda(tanques.get(i));
        }
        this.estado = Estado.CORRIENDO;
    }


    public Estado verificarEstadoNivel() {
        if (estado == Estado.CORRIENDO) {
            if (!verificarEnemigosVivos()) {
                estado = Estado.VICTORIA;
            } else if (base.estaDestruida()) {
                estado = Estado.DERROTA;
            }
        }
        return estado;
    }

    @Override
    public void actualizar(Reloj reloj) {
        if (reloj == null) {
            throw new RelojNuloError();
        }
        tablero.actualizar(reloj);
        //spawn y cosas con temporizadores corresponde que vayan aca ¿?
    }
}
