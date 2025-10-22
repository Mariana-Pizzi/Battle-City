package modelo.entidades.config;

import modelo.entidades.Nivel;
import modelo.excepciones.ArchivoNoEncontradoError;
import modelo.excepciones.CargarArchivoError;
import modelo.excepciones.ValidacionXMLException;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.io.ByteArrayInputStream;


public class CargadorNivelXML {

    private final ValidadorXML validador;
    private final ParserNivelXML parser;
    private final String rutaXSD;
    private final List<String> rutasXml;
    private final List<Nivel> nivelesCargados;

    public CargadorNivelXML(ValidadorXML validador, ParserNivelXML parser, String rutaXSD, List<String> rutaNivelesXML) {
        this.validador = validador;
        this.parser = parser;
        this.rutaXSD = rutaXSD;
        this.rutasXml = rutaNivelesXML;
        this.nivelesCargados = new ArrayList<>();
    }

    public List<Nivel> cargarNivelesDesdeXML() {
        nivelesCargados.clear();

        if (rutasXml == null || rutasXml.isEmpty()) {
            throw new CargarArchivoError("No se especificaron rutas de niveles XML.");
        }

        for (String rutaXml : rutasXml) {
            nivelesCargados.add(cargarUnNivel(rutaXml));
        }
        return nivelesCargados;
    }

    private Nivel cargarUnNivel(String rutaXml) {
        try (InputStream xmlIn = getClass().getResourceAsStream(rutaXml);
             InputStream xsdIn = getClass().getResourceAsStream(rutaXSD)) {

            if (xmlIn == null) {
                throw new ArchivoNoEncontradoError("No se encontró: " + rutaXml);
            }
            if (xsdIn == null) {
                throw new ArchivoNoEncontradoError("No se encontró: " + rutaXSD);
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
}
