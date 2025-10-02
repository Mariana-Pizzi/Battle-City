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
import modelo.interfaces.ParseableXML;
import modelo.interfaces.TanqueFactory;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParserNivelXML implements ParseableXML {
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

    @Override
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
            EnemigosParseados enemigos = parsearEnemigos(level);
            BloquesParseados bloquesYBase = parsearBloques(level);

            List<Bloque> bloquesUnificados = bloquesYBase.bloques;

            List<TanqueBridge> enemigosUnificados = new ArrayList<TanqueBridge>();
            enemigosUnificados.addAll(enemigos.eRapido);
            enemigosUnificados.addAll(enemigos.eBasico);
            enemigosUnificados.addAll(enemigos.eBlindado);
            enemigosUnificados.addAll(enemigos.ePotente);

            return new Nivel(tanques, bloquesYBase.base, bloquesUnificados, enemigosUnificados);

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
        if (v == null || v.isEmpty())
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

    private class EnemigosParseados {
        List<TanqueBridge> eBasico = new ArrayList<>();
        List<TanqueBridge> eRapido = new ArrayList<>();
        List<TanqueBridge> eBlindado = new ArrayList<>();
        List<TanqueBridge> ePotente = new ArrayList<>();
    }

    private EnemigosParseados parsearEnemigos(Element level) {
        EnemigosParseados out = new EnemigosParseados();
        Element enemies = firstChild(level, "enemies");
        if (enemies == null) return out;

        Map<String, List<TanqueBridge>> destinoPorTipo = Map.of(
                "regularEnemy", out.eBasico,
                "fastEnemy", out.eRapido,
                "heavyEnemy", out.eBlindado,
                "powerfulEnemy", out.ePotente
        );

        NodeList ns = enemies.getElementsByTagName("enemy");
        for (int i = 0; i < ns.getLength(); i++) {
            Element e = (Element) ns.item(i);
            int x = attrInt(e, "x");
            int y = attrInt(e, "y");
            String type = e.getAttribute("type");
            Coordenada coordenada = new Coordenada(x, y).esquinaDesdeCentro();

            TanqueFactory fabrica = enemigoFactoryPorTipo.get(type);
            List<TanqueBridge> destino = destinoPorTipo.get(type);
            if (fabrica == null || destino == null) {
                throw new CargarArchivoError("Tipo de enemigo no soportado: " + type);
            }
            destino.add(fabrica.crear(coordenada));
        }
        return out;
    }

    private class BloquesParseados {
        List<Bloque> bloques = new ArrayList<>();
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
