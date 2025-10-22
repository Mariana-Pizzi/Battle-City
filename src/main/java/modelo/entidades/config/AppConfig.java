package modelo.entidades.config;

import modelo.entidades.bloques.BloquesModulo;

public class AppConfig {
    private final BloquesModulo bloquesConfig;
    private final NivelesConfig nivelesConfig;

    public AppConfig(BloquesModulo bloquesConfig, NivelesConfig nivelesConfig) {
        this.bloquesConfig = bloquesConfig;
        this.nivelesConfig = nivelesConfig;
    }

    public ParserNivelXML crearParser() {
        return new ParserNivelXML(bloquesConfig.registro());
    }

    public CargadorNivelXML crearCargadorNiveles() {
        ValidadorXML validador = new ValidadorXML();
        ParserNivelXML parser = crearParser();
        return new CargadorNivelXML(validador, parser, nivelesConfig.rutaXSD, nivelesConfig.rutaNivelesXML);
    }
}
