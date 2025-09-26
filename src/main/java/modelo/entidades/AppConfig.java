package modelo.entidades;

public class AppConfig {
    private final BloquesModulo bloquesConfig;
    private final PowerUpsModulo powerUpsConfig;
    private final NivelesConfig nivelesConfig;

    public AppConfig(BloquesModulo bloquesConfig, PowerUpsModulo powerUpsConfig, NivelesConfig nivelesConfig) {
        this.bloquesConfig = bloquesConfig;
        this.powerUpsConfig = powerUpsConfig;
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
