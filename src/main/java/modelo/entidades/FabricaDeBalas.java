package modelo.entidades;

public class FabricaDeBalas {
    private static final int TABLERO_ANCHO = 800;
    private static final int TABLERO_ALTO = 600;
    public static final Tamano TAMANO_BALA = new Tamano(6, 6);

    public Bala crearDesde(TanqueBridge tanque) {
        Direccion d = tanque.getDireccion();

        Coordenada posTanque = tanque.getCoordenada();
        Tamano tamTanque = tanque.getTamano();

        double tx = posTanque.getX();
        double ty = posTanque.getY();
        int tw = tamTanque.getAncho();
        int th = tamTanque.getLargo();
        int bw = TAMANO_BALA.getAncho();
        int bh = TAMANO_BALA.getLargo();

        // X: si horizontal, sale por el costado; si vertical, centrado en X
        double bx = d.esHorizontal()
                ? tx + (d.getValorEnX() > 0 ? tw : -bw)
                : tx + (tw - bw) / 2.0;

        // Y: si vertical, sale por arriba/abajo; si horizontal, centrado en Y
        double by = d.esVertical()
                ? ty + (d.getValorEnY() > 0 ? th : -bh)
                : ty + (th - bh) / 2.0;

        double maxX = TABLERO_ANCHO - bw;
        double maxY = TABLERO_ALTO - bh;
        bx = Math.max(0, Math.min(bx, maxX));
        by = Math.max(0, Math.min(by, maxY));

        Coordenada inicio = new Coordenada(bx, by);
        return new Bala(inicio, d, tanque.getFuerzaDisparo(), tanque.getOrigenBala());
    }
}
