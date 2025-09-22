package modelo.entidades;

import modelo.excepciones.DanoNegativoError;
import modelo.excepciones.RegistroNuloError;
import modelo.interfaces.Entidad;
import modelo.interfaces.RegistroTablero;
import modelo.interfaces.Destructible;

public class Base implements Destructible, Entidad {
    public static final Tamano TAMANO = new Tamano(20, 20);

    private Coordenada coordenada;
    private Tamano tamano;
    private boolean destruida;
    private int vida;

    public Base(Coordenada coordenada) {
        this.coordenada = coordenada;
        this.tamano = TAMANO;
        this.destruida = false;
        this.vida = 1;
    }

    public boolean estaDestruida() {
        return destruida;
    }

    @Override
    public void recibirDano(int dano) {
        if (dano < 0) {
            throw new DanoNegativoError();
        }
        vida -= dano;
        destruida = true;
    }

    @Override
    public Coordenada getCoordenada() {
        return coordenada;
    }

    @Override
    public Tamano getTamano() {
        return tamano;
    }

    @Override
    public Rect delimitador() {
        return new Rect(coordenada, tamano);
    }

    @Override
    public void aceptar(RegistroTablero registro) {
        if (registro == null) {
            throw new RegistroNuloError();
        }
        registro.registrar(this);
    }
}
