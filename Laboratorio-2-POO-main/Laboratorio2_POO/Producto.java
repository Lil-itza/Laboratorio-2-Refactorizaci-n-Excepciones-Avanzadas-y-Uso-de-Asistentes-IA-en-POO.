/**
 * Clase padre que representa un producto generico del inventario.
 */
public class Producto {

    private String codigo;
    private String nombre;
    private double precio;
    private int stock; // nuevo atributo
    private static int contadorProductos = 0;

    /**
     * Constructor
     * @param codigo Cadigo unico del producto
     * @param nombre Nombre del producto
     * @param precio Precio del producto
     * @param stock Cantidad inicial en inventario
     */
    public Producto(String codigo, String nombre, double precio, int stock) {
        setCodigo(codigo);
        setNombre(nombre);
        setPrecio(precio);
        setStock(stock);
        contadorProductos++;
    }

    // ===================== GETTERS =====================
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getStock() { return stock; }
    public static int getContadorProductos() { return contadorProductos; }

    // ===================== SETTERS =====================
    public void setCodigo(String codigo) {
        if (codigo == null || codigo.isEmpty())
            throw new IllegalArgumentException("El codigo es requerido.");
        this.codigo = codigo;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isEmpty())
            throw new IllegalArgumentException("El nombre es requerido.");
        this.nombre = nombre;
    }

    public void setPrecio(double precio) {
        if (precio < 0)
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        this.precio = precio;
    }

    public void setStock(int stock) {
        if (stock < 0)
            throw new IllegalArgumentException("El stock no puede ser negativo.");
        this.stock = stock;
    }

    // ===================== METODO REFACTORIZADO =====================
    /**
     * Retorna a informacion del producto.
     */
    public String getInfoDetallada() {
        StringBuilder info = new StringBuilder();
        info.append("=============================\n");
        info.append("--- DETALLE PRODUCTO ---\n");
        info.append("Codigo: ").append(this.codigo).append("\n");
        info.append("Nombre: ").append(this.nombre).append("\n");
        info.append("Precio: ").append(this.precio).append("\n");
        info.append("Categoria de precio: ").append(getCategoriaPrecio()).append("\n");
        info.append("Stock disponible: ").append(this.stock).append("\n");
        info.append("==============================\n");
        return info.toString();
    }

    /**
     * categoria de precio del producto
     * Evita el uso de numeros magicos
     */
    private String getCategoriaPrecio() {
        final double limitebajo = 50;
        final double limitemedio = 100;

        if (this.precio > limitemedio) return "ALTO";
        else if (this.precio > limitebajo) return "MEDIO";
        else return "BAJO";
    }

    // ===================== NUEVO METODO =====================
    /**
     * Resta la cantidad vendida del stock 
     * @param cantidad Numero de unidades a vender
     * @throws StockInsuficienteException Si no hay suficiente stock
     * @throws IllegalArgumentException Si la cantidad es 0 o negativa
     */
    public void vender(int cantidad) throws StockInsuficienteException, IllegalArgumentException {
        if (cantidad <= 0)
            throw new IllegalArgumentException("La cantidad a vender debe ser positiva.");
        if (cantidad > this.stock)
            throw new StockInsuficienteException("Stock insuficiente para " + this.nombre +
                    ". Disponibles: " + this.stock);
        this.stock -= cantidad;
    }

    /**
     * Retorna información base del producto.
     */
    protected String getDetalleBase() {
        return "Código: " + codigo + ", Nombre: " + nombre + ", Precio: $" + precio + ", Stock: " + stock;
    }
}
