package modelo.entidades;

public abstract class Tanque implements Movible, Disparable, Destructible, Direccionable{
    public static final int ANCHO = 20;
    public static final int ALTO  = 20;

    protected Tamano tamano;
    protected boolean activo;
    protected Direccion direccion;
    protected int velocidadPx;
    protected int vida;
    protected int fuerzaDisparo;
    protected boolean disparadoDisponible;
    protected Coordenada coordenada;

    public Tanque(Coordenada coordenada, int vida) {
        this.coordenada = coordenada;
        this.vida = vida;
        this.tamano = new Tamano(20, 20);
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
        coordenada.trasladar(direccion.obtenerCoordenadaDeDireccion(), velocidadPx);
    }

    @Override
    public boolean puedeDisparar() {
        //si bala ya no existe
        return disparadoDisponible;
    }

    @Override
    public void disparar() {
        Bala bala = new Bala(coordenada, direccion, fuerzaDisparo);
    }

    @Override
    public void recibirDano(int dano){
        vida -= dano;
        if(vida <= 0){
            activo = false;
        }
    }

}
