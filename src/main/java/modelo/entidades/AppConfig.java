package modelo.entidades;

public class AppConfig {
    private AppConfig(){}

    public static CargadorNivelXML crearCargadorNiveles(NivelesConfig nivelesConfig) {
        ValidadorXML validador = new ValidadorXML();
        ParserNivelXML parser = new ParserNivelXML(BloquesModulo.registroPorDefecto());

        return new CargadorNivelXML(validador, parser, nivelesConfig.rutaXSD, nivelesConfig.rutaNivelesXML);
    }
}
