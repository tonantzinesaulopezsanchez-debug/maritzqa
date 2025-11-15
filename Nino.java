/*
 * Descripcion: Clase que representa a un niño con su nombre, edad y estatura.
 * Analisis: Esta clase servirá como modelo para almacenar los datos de cada niño
 * en el jardín de niños "Niños Felices". Contiene métodos para obtener y establecer
 * los valores de sus atributos.
 * Autor: Jules
 * Fecha: 15 de Noviembre de 2025
 */

public class Nino {

    private String nombre;
    private int edad;
    private double estatura;

    // Constructor
    public Nino(String nombre, int edad, double estatura) {
        this.nombre = nombre;
        this.edad = edad;
        this.estatura = estatura;
    }

    // Métodos getter y setter
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public double getEstatura() {
        return estatura;
    }

    public void setEstatura(double estatura) {
        this.estatura = estatura;
    }
}
