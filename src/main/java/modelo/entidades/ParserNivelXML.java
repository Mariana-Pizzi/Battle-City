package modelo.entidades;

import modelo.excepciones.CargarArchivoError;
import modelo.interfaces.ParseableXML;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class ParserNivelXML implements ParseableXML {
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

            List<TanqueJugador> tanques = parsearTanquesJugadores(level);
            EnemigosParseados enemigos = parsearEnemigos(level);
            BloquesParseados bloquesYBase = parsearBloques(level);

            List<Bloque> bloquesUnificados = new ArrayList<Bloque>();
            bloquesUnificados.addAll(bloquesYBase.bAgua);
            bloquesUnificados.addAll(bloquesYBase.bAcero);
            bloquesUnificados.addAll(bloquesYBase.bBosque);
            bloquesUnificados.addAll(bloquesYBase.bLadrillo);

            List<TanqueEnemigo> enemigosUnificados = new ArrayList<TanqueEnemigo>();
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

    private static final class EnemigosParseados {
        final List<TanqueBasico> eBasico = new ArrayList<>();
        final List<TanqueRapido> eRapido = new ArrayList<>();
        final List<TanqueBlindado> eBlindado = new ArrayList<>();
        final List<TanquePotente> ePotente = new ArrayList<>();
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

    private static final class BloquesParseados {
        final List<BloqueAgua> bAgua = new ArrayList<>();
        final List<BloqueAcero> bAcero = new ArrayList<>();
        final List<BloqueBosque> bBosque = new ArrayList<>();
        final List<BloqueLadrillo> bLadrillo = new ArrayList<>();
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
}
