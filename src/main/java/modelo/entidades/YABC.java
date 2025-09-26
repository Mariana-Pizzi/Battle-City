package modelo.entidades;

import modelo.excepciones.NumeroInvalidoError;

import java.util.ArrayList;
import java.util.List;

public class YABC {

    private CargadorNivelXML cargador;
    private List<Nivel> niveles;
    private List<Jugador> jugadores;
    private Estado estado;
    private ModoJuego modo;
    private int indiceNivel;

    public YABC(ModoJuego modo) {
        BloquesModulo bloques = new BloquesModulo();
        PowerUpsModulo powerUps = new PowerUpsModulo();
        NivelesConfig nivelesConfig = new NivelesConfig();
        AppConfig app = new AppConfig(bloques, powerUps, nivelesConfig);
        this.cargador = app.crearCargadorNiveles();
        this.estado = Estado.CORRIENDO;
        this.indiceNivel = 0;
        this.modo = modo;
        this.jugadores = new ArrayList<Jugador>(2);
        cargarJugadores(modo);
        this.niveles = cargador.cargarNivelesDesdeXML();
    }

    private void cargarJugadores(ModoJuego modo) {
        for(int i = 1; i <= modo.getCantJugadores(); i++){
            Jugador j = new Jugador(i);
            jugadores.add(j);
        }
    }

    private void iniciarNivel(int indiceNivel) {
        if (indiceNivel < 0) {
            throw new NumeroInvalidoError("indiceNivel no puede ser negativo");
        }
        Nivel nivel = niveles.get(indiceNivel);
        nivel.iniciar(this.jugadores);
    }


    private void actualizar(Nivel nivel) {
        Estado e = nivel.verificarEstadoNivel();
        if (e == Estado.VICTORIA && indiceNivel == 3) {
            this.estado = Estado.VICTORIA;
        } else if (e == Estado.DERROTA) {
            this.estado = Estado.DERROTA;
        }
    }

    public void iniciarJuego() {
        for (Nivel nivel : niveles) {
            iniciarNivel(indiceNivel);
            if(nivel.nivelSuperado()) {
                indiceNivel++;
            }
            actualizar(nivel);
        }
    }
}