package vistas;

import javafx.scene.media.AudioClip;
import modelo.entidades.EventoSonido;

import java.util.EnumMap;
import java.util.Map;

public class GestorSonido {
    private final AudioClip musica;
    private final Map<EventoSonido, AudioClip> efectos;

    public GestorSonido() {
        musica = cargar("/sonidos/tribe-drum-loop-103173.mp3");
        if (musica != null) {
            musica.setCycleCount(AudioClip.INDEFINITE);
        }
        efectos = new EnumMap<>(EventoSonido.class);
        registrar(EventoSonido.DISPARO, "/sonidos/laser-gun-280344.mp3");
        registrar(EventoSonido.TANQUE_DESTRUIDO, "/sonidos/bang-43964.mp3");
        registrar(EventoSonido.BASE_DESTRUIDA, "/sonidos/explosion-42132.mp3");
        registrar(EventoSonido.IMPACTO_TANQUE_BLINDADO, "/sonidos/glass-cling-08-83792.mp3");
        registrar(EventoSonido.IMPACTO_BLOQUE_ACERO, "/sonidos/glass-cling-08-83792.mp3");
        registrar(EventoSonido.BLOQUE_LADRILLO_DESTRUIDO, "/sonidos/wood-impact-84721.mp3");
    }

    private void registrar(EventoSonido evento, String ruta) {
        AudioClip clip = cargar(ruta);
        if (clip != null) {
            efectos.put(evento, clip);
        }
    }

    private AudioClip cargar(String ruta) {
        try {
            var url = getClass().getResource(ruta);
            return (url != null) ? new AudioClip(url.toExternalForm()) : null;
        } catch (Exception e) {
            return null;
        }
    }

    public void reproducir(EventoSonido evento) {
        AudioClip clip = efectos.get(evento);
        if (clip != null) {
            clip.play();
        }
    }

    public void iniciarMusicaEnBucle() {
        if (musica != null) {
            musica.play();
        }
    }

    public void detenerMusica() {
        if (musica != null) {
            musica.stop();
        }
    }
}
