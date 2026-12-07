*/
public interface Sujeto {

    /**
     * Registra un nuevo observador.
     * @param observador observador que se desea agregar.
     */
    void agregarObservador(Observador observador);

    /**
     * Elimina un observador registrado.
     * @param observador observador que se desea quitar.
     */
    void quitarObservador(Observador observador);

    /**
     * Notifica a todos los observadores registrados
     * sobre los cambios realizados.
     */
    void notificarObservadores();
}