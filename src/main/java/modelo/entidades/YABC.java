package modelo.entidades;

import modelo.entidades.Bloques.BloquesModulo;
import modelo.entidades.Config.AppConfig;
import modelo.entidades.Config.CargadorNivelXML;
import modelo.entidades.Config.NivelesConfig;
import modelo.entidades.PowerUps.PowerUpsModulo;
import modelo.excepciones.NumeroInvalidoError;

import java.util.ArrayList;
import java.util.List;

public class YABC {
    public static final int FPS = 60;
    public static final long MS_PER_FRAME = 1000 / FPS;
    private CargadorNivelXML cargador;
    private List<Jugador> jugadores;
    private int cantidadJugadores;
    private RegistroEventos eventos;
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
        this.eventos = new RegistroEventos();
        reiniciar();
    }

    private void reiniciar() {
        jugadores.clear();
        cargarJugadores(cantidadJugadores);
        this.niveles = cargador.cargarNivelesDesdeXML();
        for (Nivel nivel : niveles) {
            nivel.setRegistroEventos(eventos);
        }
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
        if (indiceNivel < 0 || indiceNivel >= niveles.size()) {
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
        if (estadoNivel == Estado.VICTORIA) {
            this.estado = Estado.VICTORIA;
        } else if (estadoNivel == Estado.DERROTA) {
            this.estado = Estado.DERROTA;
        }
    }

    public Estado getEstado() {
        return estado;
    }

    public Nivel getNivelActual() {
        return nivelActual;
    }

    public List<EventoSonido> consumirEventosSonido() {
        if (eventos == null) {
            return java.util.List.of();
        }
        return eventos.consumir();
    }

    public boolean tieneMasNiveles() {
        return indiceNivel < niveles.size() - 1;
    }

    public void avanzarAlSiguienteNivel() {
        if (!tieneMasNiveles()) {
            throw new NumeroInvalidoError("No hay más niveles disponibles");
        }
        indiceNivel++;
        nivelActual = niveles.get(indiceNivel);
        nivelActual.setRegistroEventos(eventos);
        nivelActual.iniciar(this.jugadores);
        estado = Estado.CORRIENDO;
        eventos.consumir();
    }

}