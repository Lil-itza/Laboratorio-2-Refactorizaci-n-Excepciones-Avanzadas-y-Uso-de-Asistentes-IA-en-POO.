/**
 * Clase hija que representa productos electrónicos.
 */
public class ProductoElectronico extends Producto {

    private int mesesGarantia;

    public ProductoElectronico(String codigo, String nombre, double precio, int stock, int mesesGarantia) {
        super(codigo, nombre, precio, stock);
        setMesesGarantia(mesesGarantia);
    }

    public int getMesesGarantia() { return mesesGarantia; }

    public void setMesesGarantia(int mesesGarantia) {
        if (mesesGarantia < 0)
            throw new IllegalArgumentException("Los meses de garantía no pueden ser negativos.");
        this.mesesGarantia = mesesGarantia;
    }

    @Override
    public String toString() {
        return getDetalleBase() + ", Garantía: " + mesesGarantia + " meses";
    }
}
