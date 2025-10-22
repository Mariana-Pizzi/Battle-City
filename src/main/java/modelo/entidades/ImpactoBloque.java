package modelo.entidades;

public class ImpactoBloque {
    public final boolean destruirBala;
    public final boolean destruirBloque;
    private final EventoSonido evento;

    public ImpactoBloque(boolean destruirBala, boolean destruirBloque) {
        this(destruirBala, destruirBloque, null);
    }

    public ImpactoBloque(boolean destruirBala, boolean destruirBloque, EventoSonido evento) {
        this.destruirBala = destruirBala;
        this.destruirBloque = destruirBloque;
        this.evento = evento;
    }

    public EventoSonido getEvento() {
        return evento;
    }
}
