/**
 * Excepcion lanzada cuando se intenta vender mas unidades
 * de las disponibles en el stock.
 */
public class StockInsuficienteException extends InventarioException {

    /**
     * Constructor que recibe el mensaje del error.
     * @param mensaje Detalle del error ocurrido.
     */
    public StockInsuficienteException(String mensaje) {
        super(mensaje);
    }
}
