package modelo.entidades;

import modelo.excepciones.ArchivoNoEncontradoError;
import modelo.excepciones.CargarArchivoError;
import modelo.excepciones.ValidacionXMLException;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.io.ByteArrayInputStream;


public class CargadorNivelXML {
    private static final String XSD_RESOURCE = "/xml/levelConfig.xsd";
    private static final String[] XML_NIVELES = {
            "/xml/niveles/nivel1.xml",
            "/xml/niveles/nivel2.xml",
            "/xml/niveles/nivel3.xml"
    };

    private final ValidadorXML validador;
    private final ParserNivelXML parser;
    private List<Nivel> nivelesCargados;

    public CargadorNivelXML() {
        this.validador = new ValidadorXML();
        this.parser = new ParserNivelXML();
        this.nivelesCargados = new ArrayList<>();
    }

    public void cargarNivelesDesdeXML() {
        cargarNivelesDesdeXML(XML_NIVELES);
    }

    public void cargarNivelesDesdeXML(String... rutasXml) {
        nivelesCargados.clear();

        if (rutasXml == null || rutasXml.length == 0) {
            throw new CargarArchivoError("No se especificaron rutas de niveles XML.");
        }

        for (String rutaXml : rutasXml) {
            nivelesCargados.add(cargarUnNivel(rutaXml));
        }
    }

    private Nivel cargarUnNivel(String rutaXml) {
        try (InputStream xmlIn = getClass().getResourceAsStream(rutaXml);
             InputStream xsdIn = getClass().getResourceAsStream(XSD_RESOURCE)) {

            if (xmlIn == null) {
                throw new ArchivoNoEncontradoError("No se encontró: " + rutaXml);
            }
            if (xsdIn == null) {
                throw new ArchivoNoEncontradoError("No se encontró: " + XSD_RESOURCE);
            }

            byte[] xmlBytes = xmlIn.readAllBytes();
            byte[] xsdBytes = xsdIn.readAllBytes();

            validador.validar(
                    new ByteArrayInputStream(xmlBytes),
                    new ByteArrayInputStream(xsdBytes),
                    "classpath:" + rutaXml);

            return parser.parse(new ByteArrayInputStream(xmlBytes));

        } catch (ValidacionXMLException e) {
            throw e;
        } catch (Exception e) {
            throw new CargarArchivoError("Error cargando " + rutaXml + ": " + e.getMessage(), e);
        }
    }

    public List<Nivel> getNivelesCargados() {
        return Collections.unmodifiableList(nivelesCargados);
    }

}
