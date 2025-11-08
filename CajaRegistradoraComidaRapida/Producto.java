/*
* Descripción: Clase que representa un producto con nombre y precio.
* Análisis: Esta clase encapsula los datos de un producto y proporciona
* métodos para acceder y modificar estos datos.
* Autor: Jules
* Fecha: 2025-11-08
*/

public class Producto {
    private String nombre;
    private double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
}
