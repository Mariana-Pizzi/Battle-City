package modelo.entidades;

public interface Entidad {
    public Tamano getTamano();
    public Coordenada getCoordenada();
    public void aceptar(RegistroTablero registro);
}
