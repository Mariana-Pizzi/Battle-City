package modelo.entidades;

public class Bala extends Actor implements Movible {
    public static final Tamano TAMANO = new Tamano(4, 4);

    private Direccion direccion;
    private int dano;
    private int velocidadPx;

    public Bala(Coordenada coordenada, Direccion direccion, int dano) {
        super(coordenada, TAMANO);
        this.direccion = direccion;
        this.dano = dano;
        this.velocidadPx = 5;
    }
    @Override
    public void mover() {
        getCoordenada().trasladar(direccion.obtenerCoordenadaDeDireccion(), velocidadPx);
    }

    public void herir(Tanque t) {
        t.recibirDano(dano);
    }

    public int getDano(){
        return dano;
    }

}
