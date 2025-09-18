package modelo.entidades;

public class Bala extends Actor implements Movible {
    public static final Tamano TAMANO = new Tamano(6, 6);

    private Direccion direccion;
    private int dano;
    private int velocidadPx;
    private int velocidadXSeg;
    private boolean detenidoEnAgua;
    private boolean detenidoEnAcero;
    private boolean detenidoEnLadrillo;
    private boolean activo;

    public Bala(Coordenada coordenada, Direccion direccion, int dano) {
        super(coordenada, TAMANO);
        this.direccion = direccion;
        this.dano = dano;
        this.velocidadPx = 5;
        this.velocidadXSeg = 380;
        this.detenidoEnAgua = false;
        this.detenidoEnAcero = true;
        this.detenidoEnLadrillo = true;
        this.activo = true;
    }

    public void actualizar(Tablero tablero, Reloj reloj) {
        double dt = reloj.milisDesdeUltimoAvance() / 1000;
        getCoordenada().trasladar(direccion.obtenerCoordenadaDeDireccion(), velocidadXSeg * dt);
        //chequear colisiones y limites usando tablero/grilla
    }

    @Override
    public void mover() {
        getCoordenada().trasladar(direccion.obtenerCoordenadaDeDireccion(), velocidadPx);
    }

    public void herir(Tanque t) {
        t.recibirDano(dano);
    }

    public void destruir() {
        this.activo = false;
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

    public boolean estaActivo() {
        return activo;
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

    @Override
    public void aceptar(RegistroTablero registro) {
        registro.registrar(this);
    }

}
