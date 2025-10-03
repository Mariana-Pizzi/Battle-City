package modelo.entidades;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RegistroEventos {
    private final List<EventoSonido> eventos = new ArrayList<>();

    public void registrar(EventoSonido evento) {
        if (evento == null) {
            return;
        }
        eventos.add(evento);
    }

    public List<EventoSonido> consumir() {
        if (eventos.isEmpty()) {
            return Collections.emptyList();
        }
        var copia = new ArrayList<>(eventos);
        eventos.clear();
        return copia;
    }
}
