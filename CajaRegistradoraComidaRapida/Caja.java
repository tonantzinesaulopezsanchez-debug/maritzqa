import java.util.ArrayList;
import java.util.List;

/*
* Descripción: Clase que representa la caja del negocio.
* Análisis: Esta clase se encarga de gestionar el total de las ventas del día.
* Autor: Jules
* Fecha: 2025-11-08
*/

public class Caja {
    private List<Venta> ventasDelDia;
    private double totalGeneral;
    private int numeroDeVentas;

    public Caja() {
        ventasDelDia = new ArrayList<>();
        totalGeneral = 0.0;
        numeroDeVentas = 0;
    }

    public void agregarVenta(Venta venta) {
        if (venta.getTotalVenta() > 0) {
            ventasDelDia.add(venta);
            this.numeroDeVentas++;
            this.totalGeneral += venta.getTotalVenta();
        }
    }

    public void mostrarCorteDeCaja() {
        System.out.println("\n--- Corte de Caja ---");
        System.out.println("Ventas realizadas: " + getNumeroDeVentas());
        double subtotal = getTotalGeneral() / 1.16;
        double iva = getTotalGeneral() - subtotal;
        System.out.printf("Subtotal: $%.2f\n", subtotal);
        System.out.printf("IVA (16%%): $%.2f\n", iva);
        System.out.printf("Total de ventas: $%.2f\n", getTotalGeneral());
        System.out.println("---------------------");
    }

    public List<Venta> getVentasDelDia() {
        return ventasDelDia;
    }

    public void setVentasDelDia(List<Venta> ventasDelDia) {
        this.ventasDelDia = ventasDelDia;
    }

    public double getTotalGeneral() {
        return totalGeneral;
    }

    public void setTotalGeneral(double totalGeneral) {
        this.totalGeneral = totalGeneral;
    }

    public int getNumeroDeVentas() {
        return numeroDeVentas;
    }

    public void setNumeroDeVentas(int numeroDeVentas) {
        this.numeroDeVentas = numeroDeVentas;
    }
}
