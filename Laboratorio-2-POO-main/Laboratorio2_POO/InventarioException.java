/**
 * Excepcion personalizada que representa errores de negocio en el sistema de inventario.
 */
public class InventarioException extends Exception {

    /**
     * Constructor que recibe el mensaje de error.
     * @param mensaje Descripcion del error ocurrido.
     */
    public InventarioException(String mensaje) {
        super(mensaje);
    }
}
