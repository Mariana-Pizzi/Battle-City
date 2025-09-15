package modelo.entidades;

public class BloqueAgua extends Bloque{
    public BloqueAgua(Coordenada coordenada) {
        super(coordenada);
    }

    public boolean bloqueaPasoDe(Actor actor){
        if(actor instanceof Bala) {
            return false;
        }else if(actor instanceof Tanque){
            return true;
        }
        return true;
    }


}
