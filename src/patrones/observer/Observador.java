package patrones.observer;

import modelo.Pedido;

/**
 * Interfaz Observador del patron Observer.
 *
 * Define el contrato que deben implementar las clases
 * interesadas en recibir notificaciones sobre los cambios
 * realizados en un Pedido.
 *
 * Cada observador implementa el metodo actualizar para
 * procesar la informacion recibida.
 */
public interface Observador {

    /**
     * Actualiza al observador cuando ocurre un cambio
     * en el pedido.
     *
     * @param pedido pedido que contiene la informacion actualizada.
     */
    void actualizar(Pedido pedido);
}
