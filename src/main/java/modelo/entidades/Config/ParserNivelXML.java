package modelo.entidades.Config;

import modelo.entidades.Base;
import modelo.entidades.Bloques.Bloque;
import modelo.entidades.Bloques.ConstructorDeBloques;
import modelo.entidades.Coordenada;
import modelo.entidades.Nivel;
import modelo.entidades.TanqueBridge;
import modelo.entidades.Tanques.*;
import modelo.excepciones.CargarArchivoError;
import modelo.interfaces.BloqueFactory;
import modelo.interfaces.TanqueFactory;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParserNivelXML {
    private final Map<String, BloqueFactory> fabricaPorTipo;
    private final ConstructorDeBloques constructor;
    private final Map<String, TanqueFactory> enemigoFactoryPorTipo;

    public ParserNivelXML(Map<String, BloqueFactory> fabricaPorTipo) {
        this.fabricaPorTipo = new HashMap<>(fabricaPorTipo);
        this.constructor = new ConstructorDeBloques();
        this.enemigoFactoryPorTipo = crearRegistroEnemigos();
    }

    private Map<String, TanqueFactory> crearRegistroEnemigos() {
        Map<String, TanqueFactory> registro = new HashMap<>();
        registro.put("regularEnemy", new TanqueBasicoFactory());
        registro.put("fastEnemy", new TanqueRapidoFactory());
        registro.put("heavyEnemy", new TanqueBlindadoFactory());
        registro.put("powerfulEnemy", new TanquePotenteFactory());
        return registro;
    }

    public Nivel parse(InputStream xmlBytes) {
        try {
            var dbf = javax.xml.parsers.DocumentBuilderFactory.newInstance();
            dbf.setNamespaceAware(false);
            var db = dbf.newDocumentBuilder();
            var doc = db.parse(xmlBytes);
            doc.getDocumentElement().normalize();

            var root = doc.getDocumentElement();
            var level = (Element) root.getElementsByTagName("level").item(0);
            if (level == null) throw new CargarArchivoError("El XML no contiene <level>");


            List<TanqueBridge> tanques = parsearTanquesJugadores(level);
            List<TanqueBridge> enemigos = parsearEnemigos(level);
            BloquesParseados bloquesYBase = parsearBloques(level);

            List<Bloque> bloquesUnificados = bloquesYBase.bloques;

            return new Nivel(tanques, bloquesYBase.base, bloquesUnificados, enemigos);

        } catch (CargarArchivoError e) {
            throw e;
        } catch (Exception e) {
            throw new CargarArchivoError("Error parseando nivel: " + e.getMessage(), e);
        }
    }

    private static Element firstChild(Element parent, String tag) {
        NodeList nl = parent.getElementsByTagName(tag);
        return (nl.getLength() > 0) ? (Element) nl.item(0) : null;
    }

    private static int attrInt(Element e, String name) {
        String v = e.getAttribute(name);
        if (v.isEmpty())
            throw new CargarArchivoError("Falta atributo @" + name + " en <" + e.getTagName() + ">");
        return Integer.parseInt(v);
    }

    private List<TanqueBridge> parsearTanquesJugadores(Element level) {
        List<TanqueBridge> out = new ArrayList<>();
        Element players = firstChild(level, "players");
        if (players == null) return out;

        NodeList ns = players.getElementsByTagName("player");
        for (int i = 0; i < ns.getLength(); i++) {
            Element p = (Element) ns.item(i);
            int x = attrInt(p, "x");
            int y = attrInt(p, "y");
            Coordenada coord = new Coordenada(x, y).esquinaDesdeCentro();
            TanqueBridge tj = new TanqueJugadorFactory().crear(coord);
            out.add(tj);
        }
        return out;
    }

    private List<TanqueBridge> parsearEnemigos(Element level) {
        var enemigos = new ArrayList<TanqueBridge>();

        Element enemies = firstChild(level, "enemies");
        if (enemies == null) return enemigos;

        NodeList ns = enemies.getElementsByTagName("enemy");
        for (int i = 0; i < ns.getLength(); i++) {
            Element e = (Element) ns.item(i);
            int x = attrInt(e, "x");
            int y = attrInt(e, "y");
            String type = e.getAttribute("type");

            TanqueFactory fabrica = enemigoFactoryPorTipo.get(type);
            if (fabrica == null) {
                throw new CargarArchivoError("Tipo de enemigo no soportado: " + type);
            }
            Coordenada coordenada = new Coordenada(x, y).esquinaDesdeCentro();
            enemigos.add(fabrica.crear(coordenada));
        }
        return enemigos;
    }

    private static class BloquesParseados {
        final List<Bloque> bloques = new ArrayList<>();
        Base base;
    }

    private BloquesParseados parsearBloques(Element level) {
        BloquesParseados out = new BloquesParseados();
        Element statics = firstChild(level, "staticObjects");
        if (statics == null) return out;

        NodeList ns = statics.getElementsByTagName("staticObject");
        for (int i = 0; i < ns.getLength(); i++) {
            Element s = (Element) ns.item(i);
            int x = attrInt(s, "x");
            int y = attrInt(s, "y");
            String type = s.getAttribute("type");

            if ("baseBlock".equals(type)) {
                out.base = new Base(new Coordenada(x, y).esquinaDesdeCentro());
            } else {
                BloqueFactory fabrica =fabricaPorTipo.get(type);
                out.bloques.add(constructor.crearBloque(new Coordenada(x, y).esquinaDesdeCentro(), fabrica));
            }
        }
        return out;
    }
}
