package modelo.entidades;

public class ImpactoBloque {
    public boolean destruirBala;
    public boolean destruirBloque;

    private ImpactoBloque(boolean destruirBala, boolean destruirBloque) {
        this.destruirBala = destruirBala;
        this.destruirBloque = destruirBloque;
    }

    public ImpactoBloque nada() { return new ImpactoBloque(false, false); }

    public ImpactoBloque soloDestruirBala() { return new ImpactoBloque(true, true); }

    public ImpactoBloque destruirBalaYBloque() { return new ImpactoBloque(true, true); }
}
