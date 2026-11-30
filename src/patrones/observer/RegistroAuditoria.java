package patrones.observer;

import java.util.ArrayList;
import java.util.List;

import modelo.Pedido;

/**
 * PATRON OBSERVER - rol: ConcreteObserver.
 * Guarda un historial de cada cambio de estado. Se agrego sin modificar Pedido (OCP).
 */
public class RegistroAuditoria implements Observador {
    private final List<String> registros = new ArrayList<>();

    @Override
    public void actualizar(Pedido pedido) {
        registros.add("Pedido #" + pedido.getId() + " (" + pedido.getCliente() + ") -> " + pedido.getEstado());
    }

    public List<String> getRegistros() { return registros; }
}
