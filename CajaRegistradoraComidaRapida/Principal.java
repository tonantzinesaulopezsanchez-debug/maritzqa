import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/*
* Descripción: Clase principal que contiene el menú de la aplicación.
* Análisis: Esta clase se encarga de gestionar la interacción con el usuario.
* Autor: Jules
* Fecha: 2025-11-08
*/

public class Principal {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Caja caja = new Caja();
        List<Producto> menuProductos = inicializarProductos();
        boolean salir = false;

        while (!salir) {
            mostrarMenuPrincipal();
            try {
                int opcion = scanner.nextInt();
                switch (opcion) {
                    case 1:
                        menuVenta(scanner, caja, menuProductos);
                        break;
                    case 2:
                        caja.mostrarCorteDeCaja();
                        break;
                    case 3:
                        salir = true;
                        System.out.println("Gracias por usar el sistema. ¡Hasta luego!");
                        break;
                    default:
                        System.out.println("Opción no válida. Por favor, intente de nuevo.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Debe ingresar un número. Intente de nuevo.");
                scanner.next();
            }
        }
        scanner.close();
    }

    private static void mostrarMenuPrincipal() {
        System.out.println("\n--- Menú Principal ---");
        System.out.println("1. Venta");
        System.out.println("2. Corte de caja");
        System.out.println("3. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static void menuVenta(Scanner scanner, Caja caja, List<Producto> menuProductos) {
        Venta ventaActual = new Venta();
        boolean ventaTerminada = false;

        while (!ventaTerminada) {
            mostrarMenuVenta(menuProductos);
            try {
                int opcion = scanner.nextInt();
                if (opcion >= 1 && opcion <= menuProductos.size()) {
                    System.out.print("Ingrese la cantidad: ");
                    int cantidad = scanner.nextInt();
                    if (cantidad < 0) {
                        System.out.println("Error: No se pueden ingresar números negativos.");
                    } else {
                        ventaActual.agregarProducto(menuProductos.get(opcion - 1), cantidad);
                        System.out.println("Producto agregado a la venta.");
                    }
                } else if (opcion == menuProductos.size() + 1) {
                    ventaActual.mostrarVenta();
                } else if (opcion == menuProductos.size() + 2) {
                    caja.agregarVenta(ventaActual);
                    System.out.println("Iniciando una nueva venta...");
                    ventaActual = new Venta();
                } else if (opcion == menuProductos.size() + 3) {
                    caja.agregarVenta(ventaActual);
                    ventaTerminada = true;
                    System.out.println("Regresando al menú principal...");
                } else {
                    System.out.println("Opción no válida.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Debe ingresar un número. Intente de nuevo.");
                scanner.next();
            }
        }
    }

    private static void mostrarMenuVenta(List<Producto> menuProductos) {
        System.out.println("\n--- Menú de Venta ---");
        for (int i = 0; i < menuProductos.size(); i++) {
            Producto p = menuProductos.get(i);
            System.out.printf("%d. %s - $%.2f\n", i + 1, p.getNombre(), p.getPrecio());
        }
        System.out.println((menuProductos.size() + 1) + ". Mostrar total de la venta");
        System.out.println((menuProductos.size() + 2) + ". Nueva venta");
        System.out.println((menuProductos.size() + 3) + ". Regresar al menú principal");
        System.out.print("Seleccione un producto o una opción: ");
    }

    private static List<Producto> inicializarProductos() {
        List<Producto> productos = new ArrayList<>();
        productos.add(new Producto("Refresco", 15.00));
        productos.add(new Producto("Hamburguesa de Pollo", 45.00));
        productos.add(new Producto("Hamburguesa de Res", 55.00));
        productos.add(new Producto("Hot dog", 30.00));
        productos.add(new Producto("Agua Fresca", 12.00));
        productos.add(new Producto("Papas Fritas", 20.00));
        return productos;
    }
}
