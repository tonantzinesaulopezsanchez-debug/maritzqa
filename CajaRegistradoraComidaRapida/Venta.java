import java.util.HashMap;
import java.util.Map;

/*
* Descripción: Clase que representa una venta.
* Análisis: Esta clase se encarga de gestionar los productos de una venta.
* Autor: Jules
* Fecha: 2025-11-08
*/

public class Venta {

    private Map<Producto, Integer> productosVendidos;
    private double totalVenta;

    public Venta() {
        productosVendidos = new HashMap<>();
        totalVenta = 0.0;
    }

    public void agregarProducto(Producto producto, int cantidad) {
        if (cantidad > 0) {
            int cantidadActual = productosVendidos.getOrDefault(producto, 0);
            productosVendidos.put(producto, cantidadActual + cantidad);
            calcularTotal();
        }
    }

    public void calcularTotal() {
        this.totalVenta = 0;
        for (Map.Entry<Producto, Integer> entry : productosVendidos.entrySet()) {
            totalVenta += entry.getKey().getPrecio() * entry.getValue();
        }
    }

    public void mostrarVenta() {
        System.out.println("--- Detalle de la Venta ---");
        if (productosVendidos.isEmpty()) {
            System.out.println("No hay productos en esta venta.");
        } else {
            for (Map.Entry<Producto, Integer> entry : productosVendidos.entrySet()) {
                Producto p = entry.getKey();
                int cantidad = entry.getValue();
                System.out.printf("%d x %s - $%.2f (Subtotal: $%.2f)\n",
                        cantidad, p.getNombre(), p.getPrecio(), (p.getPrecio() * cantidad));
            }
        }
        System.out.printf("Total de la venta: $%.2f\n", getTotalVenta());
        System.out.println("-------------------------");
    }


    public Map<Producto, Integer> getProductosVendidos() {
        return productosVendidos;
    }

    public void setProductosVendidos(Map<Producto, Integer> productosVendidos) {
        this.productosVendidos = productosVendidos;
        calcularTotal();
    }

    public double getTotalVenta() {
        return totalVenta;
    }

    public void setTotalVenta(double totalVenta) {
        this.totalVenta = totalVenta;
    }
}
