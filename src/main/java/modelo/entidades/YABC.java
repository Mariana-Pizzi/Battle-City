package modelo.entidades;

import java.util.ArrayList;
import java.util.List;

public class YABC {

    private Reloj reloj;
    private CargadorNivelXML cargador;
    private List<Jugador> jugadores;
    private List<Nivel> niveles;
    private Estado estado;
    private ModoJuego modo;
    private int indiceNivel;

    public YABC(ModoJuego modo) {
        this.reloj = new Reloj();
        this.cargador = new CargadorNivelXML();
        this.jugadores = new ArrayList<Jugador>(2);
        this.niveles = new ArrayList<Nivel>();
        this.estado = Estado.CORRIENDO;
        this.modo = modo;
        this.indiceNivel = 0;
        cargador.cargarNivelesDesdeXML();
        //inicializar jugadores segun modo (1 o 2) ¿?
    }

    private void iniciarNivel(int indiceNivel) {
        Nivel nivel = niveles.get(indiceNivel);
        nivel.iniciar(this.jugadores);
        this.estado = Estado.CORRIENDO;
    }

    public void iniciarJuego() {
        this.niveles = cargador.getNivelesCargados();
        this.indiceNivel = 1;
        iniciarNivel(indiceNivel);
    }

    public void actualizar() {
        if (estado != Estado.CORRIENDO) { return; };

        reloj.avanzar();
        Nivel nivel = niveles.get(indiceNivel);
        nivel.actualizar(reloj);

        Estado e = nivel.verificarEstadoNivel();
        if (e == Estado.CORRIENDO) {
            if (indiceNivel < niveles.size() - 1) {
                indiceNivel++;
                iniciarNivel(indiceNivel);
            } else {
                estado = Estado.VICTORIA;
            }
        } else if (e == Estado.DERROTA) {
            estado = Estado.DERROTA;
        }
    }

}