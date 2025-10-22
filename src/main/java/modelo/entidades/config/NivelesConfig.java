package modelo.entidades.config;

import java.util.List;

public class NivelesConfig {
    private static final String XSD_RESOURCE = "/xml/levelConfig.xsd";
    private static final List<String> XML_NIVELES = List.of(
            "/xml/niveles/nivel1.xml",
            "/xml/niveles/nivel2.xml",
            "/xml/niveles/nivel3.xml"
    );

    public NivelesConfig() {
        rutaXSD = XSD_RESOURCE;
        rutaNivelesXML = XML_NIVELES;
    }

    public final String rutaXSD;
    public final List<String> rutaNivelesXML;
}
