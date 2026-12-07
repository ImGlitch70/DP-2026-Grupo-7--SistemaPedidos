package pruebas;

import java.util.List;

import modelo.EstadoPedido;
import modelo.Pedido;
import modelo.Producto;
import patrones.factory.PedidoLocalCreator;
import patrones.observer.Observador;
import patrones.observer.RegistroAuditoria;

/** Pruebas simples (sin JUnit) del patron Observer. */
public class PruebaObserver {
    private static int fallos = 0;

    private static void verificar(String nombre, boolean condicion) {
        System.out.println((condicion ? "OK     " : "FALLO  ") + nombre);
        if (!condicion) fallos++;
    }

    /** Observador de prueba que cuenta cuantas veces es notificado. */
    private static class ContadorObservador implements Observador {
        int llamadas = 0;
        @Override public void actualizar(Pedido pedido) { llamadas++; }
    }

    public static void main(String[] args) {
        ContadorObservador contador = new ContadorObservador();
        RegistroAuditoria auditoria = new RegistroAuditoria();
        Pedido pedido = new PedidoLocalCreator(List.of(contador, auditoria))
                .registrarPedido("Ana", List.of(new Producto("Pizza", 32.0)));

        verificar("Se notifica al registrar el pedido", contador.llamadas == 1);

        pedido.cambiarEstado(EstadoPedido.EN_PREPARACION);
        verificar("Se notifica en cada cambio de estado", contador.llamadas == 2);
        verificar("La auditoria registra cada cambio", auditoria.getRegistros().size() == 2);

        pedido.quitarObservador(contador);
        pedido.cambiarEstado(EstadoPedido.LISTO);
        verificar("Un observador quitado ya no recibe avisos", contador.llamadas == 2);
        verificar("Los demas observadores siguen recibiendo avisos", auditoria.getRegistros().size() == 3);

        int[] nuevo = {0};
        pedido.agregarObservador(p -> nuevo[0]++);  // nuevo observador sin modificar Pedido (OCP)
        pedido.cambiarEstado(EstadoPedido.ENTREGADO);
        verificar("Se puede agregar un observador nuevo sin tocar Pedido", nuevo[0] == 1);

        if (fallos > 0) {
            System.out.println("Pruebas con fallos: " + fallos);
            System.exit(1);
        }
        System.out.println("Todas las pruebas pasaron");
    }
}
