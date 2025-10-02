package modelo.entidades;

import modelo.excepciones.NumeroInvalidoError;

import java.util.ArrayList;
import java.util.List;

public class YABC {
    public static final int FPS = 60;
    public static final long MS_PER_FRAME = 1000 / FPS;
    private CargadorNivelXML cargador;
    private List<Jugador> jugadores;
    private int cantidadJugadores;

    private List<Nivel> niveles;
    private Estado estado;
    private int indiceNivel;
    private Nivel nivelActual;

    public YABC(int cantidadJugadores) {
        BloquesModulo bloques = new BloquesModulo();
        PowerUpsModulo powerUps = new PowerUpsModulo();
        NivelesConfig nivelesConfig = new NivelesConfig();
        AppConfig app = new AppConfig(bloques, powerUps, nivelesConfig);

        this.cargador = app.crearCargadorNiveles();
        this.cantidadJugadores = cantidadJugadores;
        this.jugadores = new ArrayList<Jugador>(2);

        reiniciar();
    }

    private void reiniciar() {
        jugadores.clear();
        cargarJugadores(cantidadJugadores);
        this.niveles = cargador.cargarNivelesDesdeXML();
        this.indiceNivel = 0;
        this.estado = Estado.CORRIENDO;

        if (niveles.isEmpty()) {
            throw new NumeroInvalidoError("No hay niveles configurados");
        }

        iniciarNivel(indiceNivel);
    }

    private void cargarJugadores(int cantidadJugadores) {
        for(int i = 1; i <= cantidadJugadores; i++){
            Jugador j = new Jugador(i);
            jugadores.add(j);
        }
    }

    private void iniciarNivel(int indiceNivel) {
        if (indiceNivel < 0) {
            throw new NumeroInvalidoError("indiceNivel no puede ser negativo");
        }
        nivelActual = niveles.get(indiceNivel);
        nivelActual.iniciar(this.jugadores);
    }


    public void actualizar(Reloj reloj) {
        if(estado != Estado.CORRIENDO){
            return;
        }

        nivelActual.actualizar(reloj);
        Estado estadoNivel = nivelActual.verificarEstadoNivel();
        if (estadoNivel == Estado.VICTORIA && indiceNivel == 3) {
            this.estado = Estado.VICTORIA;
        } else if (estadoNivel == Estado.DERROTA) {
            this.estado = Estado.DERROTA;
        }
    }

    public Estado getEstado() {
        return estado;
    }

    public int getNivelActualIndice() {
        return  indiceNivel;
    }

    public Nivel getNivelActual() {
        return nivelActual;
    }

    public int getModo() {
        return cantidadJugadores;
    }

    public List<Jugador> getJugadores() {
        return jugadores;
    }

}