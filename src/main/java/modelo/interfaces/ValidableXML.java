package modelo.interfaces;

import java.io.InputStream;

public interface ValidableXML {
    public void validar(InputStream xml, InputStream xsd, String systemId);
}
