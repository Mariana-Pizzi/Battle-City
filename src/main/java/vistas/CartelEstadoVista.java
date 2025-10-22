package vistas;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import modelo.entidades.Estado;

public class CartelEstadoVista extends Vista {
    private Estado estado;
    private final int ancho;
    private final int alto;
    private final Font overlayFont;

    public CartelEstadoVista(Estado estado, int ancho, int alto) {
        this.estado = estado;
        this.ancho = ancho;
        this.alto = alto;
        this.overlayFont = Font.font(48);
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    private void centrarMensaje(GraphicsContext gc, String mensaje) {
        gc.setFont(overlayFont);
        Text helper = new Text(mensaje);
        helper.setFont(overlayFont);
        double anchoMensaje = helper.getLayoutBounds().getWidth();
        double x = (ancho - anchoMensaje) / 2.0;
        double y = alto / 2.0;
        gc.fillText(mensaje, x, y);
    }

    public void renderizar(GraphicsContext gc) {
        if (estado == Estado.CORRIENDO) {
            return;
        }
        gc.save();
        gc.setGlobalAlpha(0.6);
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, ancho, alto);
        gc.setGlobalAlpha(1.0);
        gc.setFill(Color.WHITE);
        gc.setFont(overlayFont);
        String mensaje = estado == Estado.VICTORIA ? "Victoria!" : "Derrota";
        centrarMensaje(gc, mensaje);
        gc.restore();
    }
}
