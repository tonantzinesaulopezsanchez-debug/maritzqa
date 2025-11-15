/**
 * Descripción del problema: Crear un programa para el control de inventario de una tienda de CD's.
 * Análisis: La clase CD representa un único CD en el inventario. Contiene atributos para el título,
 * artista, género, precio y cantidad. Se incluyen métodos para obtener y establecer los valores de estos
 * atributos, permitiendo la manipulación segura de los datos.
 * Autor: Jules
 * Fecha: 15 de noviembre de 2025
 */
public class CD {
    private String titulo;
    private String artista;
    private String genero;
    private double precio;
    private int cantidad;

    // Constructor
    public CD(String titulo, String artista, String genero, double precio, int cantidad) {
        this.titulo = titulo;
        this.artista = artista;
        this.genero = genero;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    // Métodos Getter
    public String getTitulo() {
        return titulo;
    }

    public String getArtista() {
        return artista;
    }

    public String getGenero() {
        return genero;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    // Métodos Setter
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    @Override
    public String toString() {
        return "Título: " + titulo + "\n" +
               "Artista: " + artista + "\n" +
               "Género: " + genero + "\n" +
               "Precio: $" + precio + "\n" +
               "Cantidad: " + cantidad;
    }
}
