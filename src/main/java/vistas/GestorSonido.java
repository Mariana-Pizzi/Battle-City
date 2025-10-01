package vistas;

import javafx.scene.media.AudioClip;

public class GestorSonido {
    private AudioClip musica;
    private AudioClip disparo;
    private AudioClip explosionTanque;
    private AudioClip explosionBase;
    private AudioClip impactoLadrillo;
    private AudioClip tintineoMetal;

    public GestorSonido() {
        musica = cargar("/sonidos/tribe-drum-loop-103173.mp3");
        disparo = cargar("/sonidos/laser-gun-280344.mp3");
        explosionTanque = cargar("/sonidos/bang-43964.mp3");
        explosionBase = cargar("/sonidos/explosion-42132.mp3");
        impactoLadrillo = cargar("/sonidos/wood-impact-84721.mp3");
        tintineoMetal = cargar("/sonidos/glass-cling-08-83792.mp3");
        if (musica != null) musica.setCycleCount(AudioClip.INDEFINITE);
    }

    private AudioClip cargar(String ruta) {
        try {
            var url = getClass().getResource(ruta);
            return (url != null) ? new AudioClip(url.toExternalForm()) : null;
        } catch (Exception e) {
            return null;
        }
    }

    public void iniciarMusicaEnBucle() {
        if (musica != null) musica.play();
    }

    public void detenerMusica() {
        if (musica != null) musica.stop();
    }

    public void reproducirDisparo() {
        if (disparo != null) disparo.play();
    }

    public void reproducirExplosionTanque() {
        if (explosionTanque != null) explosionTanque.play();
    }

    public void reproducirExplosionBase() {
        if (explosionBase != null) explosionBase.play();
    }

    public void reproducirImpactoLadrillo() {
        if (impactoLadrillo != null) impactoLadrillo.play();
    }

    public void reproducirTintineoMetal() {
        if (tintineoMetal != null) tintineoMetal.play();
    }
}
