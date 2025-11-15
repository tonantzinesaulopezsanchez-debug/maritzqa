/*
 * Descripcion: Clase para representar un CD con sus atributos.
 * Analisis: Esta clase servira como modelo para la creacion de objetos CD,
 * contendra atributos como nombre, cantante, anio, precio y existencia.
 * Tambien incluira metodos para obtener y establecer los valores de estos
 * atributos.
 * Autor: Jules
 * Fecha: 15/11/2025
 */
public class CD {
    private String nombre;
    private String cantante;
    private int anio;
    private double precio;
    private int existencia;

    // Constructor
    public CD(String nombre, String cantante, int anio, double precio, int existencia) {
        this.nombre = nombre;
        this.cantante = cantante;
        this.anio = anio;
        this.precio = precio;
        this.existencia = existencia;
    }

    // Metodos obtener (getters)
    public String getNombre() {
        return nombre;
    }

    public String getCantante() {
        return cantante;
    }

    public int getAnio() {
        return anio;
    }

    public double getPrecio() {
        return precio;
    }

    public int getExistencia() {
        return existencia;
    }

    // Metodos establecer (setters)
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCantante(String cantante) {
        this.cantante = cantante;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setExistencia(int existencia) {
        this.existencia = existencia;
    }
}
