package modelo.interfaces;

import modelo.entidades.Nivel;

import java.io.InputStream;

public interface ParseableXML {
    public Nivel parse(InputStream xml);
}
