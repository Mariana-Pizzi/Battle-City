package modelo.entidades;

public class ImpactoBloque {
    public boolean destruirBala;
    public boolean destruirBloque;

    public ImpactoBloque(boolean destruirBala, boolean destruirBloque) {
        this.destruirBala = destruirBala;
        this.destruirBloque = destruirBloque;
    }
}
