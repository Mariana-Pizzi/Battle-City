package modelo.entidades;

public class Bala extends Actor implements Movible {
    public static final Tamano TAMANO = new Tamano(4, 4);

    private Direccion direccion;
    private int dano;
    private int velocidadPx;
    private boolean detenidoEnAgua;
    private boolean detenidoEnAcero;
    private boolean detenidoEnLadrillo;

    public Bala(Coordenada coordenada, Direccion direccion, int dano) {
        super(coordenada, TAMANO);
        this.direccion = direccion;
        this.dano = dano;
        this.velocidadPx = 5;
        this.detenidoEnAgua = false;
        this.detenidoEnAcero = true;
        this.detenidoEnLadrillo = true;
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

    public boolean getDetenidoEnAgua(){
        return detenidoEnAgua;
    }

    public boolean getDetenidoEnAcero(){
        return detenidoEnAcero;
    }

    public boolean getDetenidoEnLadrillo(){
        return detenidoEnLadrillo;
    }

    @Override
    public boolean bloqueadoPorAgua(){
        return false;
    }

    @Override
    public boolean bloqueadoPorAcero(){
        return true;
    }

    @Override
    public boolean bloqueadoPorLadrillo(){
        return true;
    }

}
