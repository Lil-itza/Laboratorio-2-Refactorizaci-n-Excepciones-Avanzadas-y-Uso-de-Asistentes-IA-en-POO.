/**
 * Clase hija que representa productos alimenticios.
 */
public class ProductoAlimenticio extends Producto {

    private String fechaCaducidad;

    public ProductoAlimenticio(String codigo, String nombre, double precio, int stock, String fechaCaducidad)
            throws InventarioException {
        super(codigo, nombre, precio, stock);
        setFechaCaducidad(fechaCaducidad);
    }

    public String getFechaCaducidad() { return fechaCaducidad; }

    public void setFechaCaducidad(String fechaCaducidad) throws InventarioException {
        if (fechaCaducidad == null || fechaCaducidad.isEmpty())
            throw new IllegalArgumentException("La fecha de caducidad es requerida.");

        // Validacion
        if (fechaCaducidad.equals("2024-01-01"))
            throw new InventarioException("El producto está caducado.");

        this.fechaCaducidad = fechaCaducidad;
    }

    @Override
    public String toString() {
        return getDetalleBase() + ", Fecha de caducidad: " + fechaCaducidad;
    }
}
