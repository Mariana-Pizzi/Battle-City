package modelo.entidades;

public abstract class Tanque extends Actor implements Movible, Disparable, Destructible, Direccionable{
    public static final Tamano TAMANO = new Tamano(20,20);

    protected boolean activo;
    protected Direccion direccion;
    protected int velocidadPx;
    protected int vida;
    protected int fuerzaDisparo;
    protected boolean disparadoDisponible;
    private boolean detenidoEnAgua;
    private boolean detenidoEnAcero;
    private boolean detenidoEnLadrillo;

    public Tanque(Coordenada coordenada, int vida) {
        super(coordenada, TAMANO);
        this.vida = vida;
        this.activo = true;
        this.direccion = Direccion.ARRIBA;
        this.velocidadPx = 2;
        this.fuerzaDisparo = 1;
        this.disparadoDisponible = true;
    }

    @Override
    public void cambiarDireccion(Direccion direccion) {
        if(!activo){
            throw new TanqueNoExiste("Tanque muerto");
        }
        this.direccion = direccion;
        mover();
    }

    @Override
    public void mover() {
        getCoordenada().trasladar(direccion.obtenerCoordenadaDeDireccion(), velocidadPx);
    }

    @Override
    public boolean puedeDisparar() {
        //si bala ya no existe
        return disparadoDisponible;
    }

    @Override
    public void disparar() {
        Bala bala = new Bala(getCoordenada(), direccion, fuerzaDisparo);
    }

    @Override
    public void recibirDano(int dano){
        vida -= dano;
        if(vida <= 0){
            activo = false;
        }
    }

    @Override
    public boolean bloqueadoPorAgua(){
        return true;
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
