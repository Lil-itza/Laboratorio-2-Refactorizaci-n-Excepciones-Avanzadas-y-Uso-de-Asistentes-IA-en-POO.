import java.util.InputMismatchException;
import java.util.Scanner;

/*
 * Clase principal del sistema de inventario.
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            System.out.println("\n===== SISTEMA DE INVENTARIO =====");
            System.out.println("1. Registrar producto alimenticio");
            System.out.println("2. Registrar producto electronico");
            System.out.println("3. Mostrar total de productos");
            System.out.println("4. Simular venta de producto");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");

            int opcion = 0;
            try {
                opcion = scanner.nextInt();
                scanner.nextLine(); // limpiar buffer
            } catch (InputMismatchException e) {
                System.out.println("Debe ingresar un numero valido.");
                scanner.nextLine();
                continue;
            }

            switch (opcion) {
                case 1:
                    registrarProductoAlimenticio(scanner);
                    break;
                case 2:
                    registrarProductoElectronico(scanner);
                    break;
                case 3:
                    System.out.println("Total de productos creados: " + Producto.getContadorProductos());
                    break;
                case 4:
                    simularVenta(scanner);
                    break;
                case 5:
                    salir = true;
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        }

        scanner.close();
        System.out.println("Programa finalizado...");
    }

    private static void registrarProductoAlimenticio(Scanner scanner) {
        try {
            ProductoAlimenticio producto = new ProductoAlimenticio("temp", "temp", 0, 0, "2025-01-01");

            System.out.print("Codigo: ");
            producto.setCodigo(scanner.nextLine());

            System.out.print("Nombre: ");
            producto.setNombre(scanner.nextLine());

            System.out.print("Precio: ");
            producto.setPrecio(scanner.nextDouble());

            System.out.print("Stock: ");
            producto.setStock(scanner.nextInt());
            scanner.nextLine();

            System.out.print("Fecha de caducidad (YYYY-MM-DD): ");
            producto.setFechaCaducidad(scanner.nextLine());

            System.out.println("Producto registrado correctamente.");
            System.out.println(producto);

        } catch (InventarioException e) {
            System.out.println("Error de negocio: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error de validacion: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Dato invalido. Ingrese correctamente los valores.");
            scanner.nextLine();
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }
    }

    private static void registrarProductoElectronico(Scanner scanner) {
        try {
            ProductoElectronico producto = new ProductoElectronico("temp", "temp", 0, 0, 0);

            System.out.print("Codigo: ");
            producto.setCodigo(scanner.nextLine());

            System.out.print("Nombre: ");
            producto.setNombre(scanner.nextLine());

            System.out.print("Precio: ");
            producto.setPrecio(scanner.nextDouble());

            System.out.print("Stock: ");
            producto.setStock(scanner.nextInt());

            System.out.print("Meses de garantia: ");
            producto.setMesesGarantia(scanner.nextInt());
            scanner.nextLine();

            System.out.println("Producto registrado correctamente.");
            System.out.println(producto);

        } catch (IllegalArgumentException e) {
            System.out.println("Error de validacion: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Dato invalido. Ingrese correctamente los valores.");
            scanner.nextLine();
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }
    }

    private static void simularVenta(Scanner scanner) {
        try {
            ProductoElectronico producto = new ProductoElectronico("E001", "Laptop", 850.0, 5, 12);

            System.out.println("Producto disponible: " + producto.getNombre());
            System.out.println("Stock actual: " + producto.getStock());
            System.out.print("Ingrese cantidad a vender: ");
            int cantidad = scanner.nextInt();

            producto.vender(cantidad);
            System.out.println("Venta exitosa. Nuevo stock: " + producto.getStock());

        } catch (StockInsuficienteException e) {
            System.out.println("Error de stock: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error de validacion: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Dato invalido. Ingrese correctamente los valores.");
            scanner.nextLine();
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }
    }
}
