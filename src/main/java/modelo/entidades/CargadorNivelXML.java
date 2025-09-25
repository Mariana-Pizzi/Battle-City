package modelo.entidades;

import modelo.excepciones.ArchivoNoEncontradoError;
import modelo.excepciones.CargarArchivoError;
import modelo.excepciones.ValidacionXMLException;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.w3c.dom.Document;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.validation.SchemaFactory;
import javax.xml.transform.stream.StreamSource;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class CargadorNivelXML {
    private static final String XSD_RESOURCE = "/xml/levelConfig.xsd";
    private static final String[] XML_NIVELES = {
            "/xml/niveles/nivel1.xml",
            "/xml/niveles/nivel2.xml",
            "/xml/niveles/nivel3.xml"
    };
    private final List<Nivel> nivelesCargados = new ArrayList<>();

    public void cargarNivelesDesdeXML() {
        cargarNivelesDesdeXML(XML_NIVELES);
    }

    public void cargarNivelesDesdeXML(String... rutasXml) {
        nivelesCargados.clear();

        if (rutasXml == null || rutasXml.length == 0) {
            throw new CargarArchivoError("No se especificaron rutas de niveles XML.");
        }

        for (String rutaXml : rutasXml) {
            nivelesCargados.add(cargarUnNivelDesdeResource(rutaXml));
        }
    }

    public List<Nivel> getNivelesCargados() {
        return Collections.unmodifiableList(nivelesCargados);
    }

    private Nivel cargarUnNivelDesdeResource(String rutaXml) {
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

            validarXMLSegunXSD(new ByteArrayInputStream(xmlBytes),
                    new ByteArrayInputStream(xsdBytes),
                    "classpath:" + rutaXml);

            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            dbf.setNamespaceAware(false);
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.parse(new ByteArrayInputStream(xmlBytes));
            doc.getDocumentElement().normalize();

            Element root = doc.getDocumentElement();
            Element level = (Element) root.getElementsByTagName("level").item(0);
            if (level == null) throw new CargarArchivoError("El XML no contiene <level> en " + rutaXml);

            int width = attrInt(level, "width");
            int height = attrInt(level, "height");
            int cols = attrInt(level, "cols");
            int rows = attrInt(level, "rows");

            List<TanqueJugador> tanquesJugadores = parsearTanquesJugadores(level);
            EnemigosParseados enemigos = parsearEnemigos(level);
            BloquesParseados bloques = parsearObjetosEstaticos(level);
            Spawn spawn = new Spawn(new Coordenada(width / 2.0, 0));

            List<Bloque> bloquesUnificados = new ArrayList<>();
            bloquesUnificados.addAll(bloques.bAgua);
            bloquesUnificados.addAll(bloques.bAcero);
            bloquesUnificados.addAll(bloques.bBosque);
            bloquesUnificados.addAll(bloques.bLadrillo);

            List<TanqueEnemigo> enemigosUnificados = new ArrayList<>();
            enemigosUnificados.addAll(enemigos.eRapido);
            enemigosUnificados.addAll(enemigos.eBasico);
            enemigosUnificados.addAll(enemigos.eBlindado);
            enemigosUnificados.addAll(enemigos.ePotente);

            return new Nivel(tanquesJugadores, bloques.base, spawn, bloquesUnificados, enemigosUnificados);

        } catch (ValidacionXMLException e) {
            throw e;
        } catch (SAXException e) {
            throw new CargarArchivoError("Error parseando XML: " + e.getMessage(), e);
        } catch (IOException e) {
            throw new CargarArchivoError("Error de IO leyendo recursos: " + e.getMessage(), e);
        } catch (Exception e) {
            throw new CargarArchivoError("Error construyendo el nivel: " + e.getMessage(), e);
        }
    }

    private void validarXMLSegunXSD(InputStream xml, InputStream xsd, String systemId) throws ValidacionXMLException {
        try {
            var validator = SchemaFactory
                    .newInstance(javax.xml.XMLConstants.W3C_XML_SCHEMA_NS_URI)
                    .newSchema(new StreamSource(xsd))
                    .newValidator();

            var src = new StreamSource(xml);
            src.setSystemId(systemId);
            validator.validate(src);

        } catch (SAXParseException e) {
            String msg = "XML inválido en " + systemId + ":" + e.getLineNumber() + ":" + e.getColumnNumber() +
                    " -> " + e.getMessage();
            throw new ValidacionXMLException(msg, e);
        } catch (SAXException | IOException e) {
            throw new ValidacionXMLException("XML inválido en " + systemId + ": " + e.getMessage(), e);
        }
    }

    private List<TanqueJugador> parsearTanquesJugadores(Element level) {
        List<TanqueJugador> out = new ArrayList<>();
        Element players = firstChild(level, "players");
        if (players == null) return out;

        NodeList ns = players.getElementsByTagName("player");
        for (int i = 0; i < ns.getLength(); i++) {
            Element p = (Element) ns.item(i);
            int x = attrInt(p, "x");
            int y = attrInt(p, "y");
            TanqueJugador tj = new TanqueJugador(new Coordenada(x, y));
            out.add(tj);
        }
        return out;
    }

    private EnemigosParseados parsearEnemigos(Element level) {
        EnemigosParseados out = new EnemigosParseados();
        Element enemies = firstChild(level, "enemies");
        if (enemies == null) return out;

        NodeList ns = enemies.getElementsByTagName("enemy");
        for (int i = 0; i < ns.getLength(); i++) {
            Element e = (Element) ns.item(i);
            int x = attrInt(e, "x");
            int y = attrInt(e, "y");
            String type = e.getAttribute("type");

            switch (type) {
                case "regularEnemy" -> out.eBasico.add(new TanqueBasico(new Coordenada(x, y)));
                case "fastEnemy"    -> out.eRapido.add(new TanqueRapido(new Coordenada(x, y)));
                case "heavyEnemy"   -> out.eBlindado.add(new TanqueBlindado(new Coordenada(x, y)));
                case "powerfulEnemy" -> out.ePotente.add(new TanquePotente(new Coordenada(x, y)));
                default -> throw new CargarArchivoError("Tipo de enemigo no soportado: " + type);
            }
        }
        return out;
    }

    private BloquesParseados parsearObjetosEstaticos(Element level) {
        BloquesParseados out = new BloquesParseados();
        Element statics = firstChild(level, "staticObjects");
        if (statics == null) return out;

        NodeList ns = statics.getElementsByTagName("staticObject");
        for (int i = 0; i < ns.getLength(); i++) {
            Element s = (Element) ns.item(i);
            int x = attrInt(s, "x");
            int y = attrInt(s, "y");
            String type = s.getAttribute("type");

            switch (type) {
                case "brickBlock"  -> out.bLadrillo.add(new BloqueLadrillo(new Coordenada(x, y)));
                case "steelBlock"  -> out.bAcero.add(new BloqueAcero(new Coordenada(x, y)));
                case "waterBlock"  -> out.bAgua.add(new BloqueAgua(new Coordenada(x, y)));
                case "forestBlock" -> out.bBosque.add(new BloqueBosque(new Coordenada(x, y)));
                case "baseBlock"   -> out.base = new Base(new Coordenada(x, y));
                default -> throw new CargarArchivoError("StaticObject no soportado: " + type);
            }
        }
        return out;
    }

    private static Element firstChild(Element parent, String tag) {
        NodeList nl = parent.getElementsByTagName(tag);
        return (nl.getLength() > 0) ? (Element) nl.item(0) : null;
    }

    private static int attrInt(Element e, String name) {
        String v = e.getAttribute(name);
        if (v == null || v.isEmpty())
            throw new CargarArchivoError("Falta atributo @" + name + " en <" + e.getTagName() + ">");
        return Integer.parseInt(v);
    }

    private static final class EnemigosParseados {
        final List<TanqueBasico> eBasico = new ArrayList<>();
        final List<TanqueRapido> eRapido = new ArrayList<>();
        final List<TanqueBlindado> eBlindado = new ArrayList<>();
        final List<TanquePotente> ePotente = new ArrayList<>();
    }

    private static final class BloquesParseados {
        final List<BloqueAgua> bAgua = new ArrayList<>();
        final List<BloqueAcero> bAcero = new ArrayList<>();
        final List<BloqueBosque> bBosque = new ArrayList<>();
        final List<BloqueLadrillo> bLadrillo = new ArrayList<>();
        Base base;
    }

}
