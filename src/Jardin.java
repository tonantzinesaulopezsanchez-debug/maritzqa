/*
 * Descripcion del problema: Realizar un control de estaturas del jardin de niños "Niños Felices",
 * el cual cuenta con 98 niños de los cuales se requiere la siguiente informacion:
 * Almacenar nombre, edad y estatura de cada niño. La edad de los niños es de 3 a 6 años,
 * la estatura se guardara en centimetros. (para cada dato se creara un vector,
 * siendo el numero de la posicion del arreglo el numero de registro del niño)
 *
 * Analisis: Se crearan dos clases, una para la logica del programa y otra para la interaccion
 * con el usuario. Se utilizaran arreglos para almacenar los datos de los niños.
 * Se implementaran metodos para agregar, mostrar, buscar y modificar los datos.
 *
 * Autor: Jules
 * Fecha: 2025-11-15
 */

import javax.swing.JOptionPane;

public class Jardin {

    private String[] nombres;
    private int[] edades;
    private int[] estaturas;
    private int contador;

    public Jardin() {
        nombres = new String[98];
        edades = new int[98];
        estaturas = new int[98];
        contador = 0;
    }

    public void agregarNiño(String nombre, int edad, int estatura) {
        if (contador < 98) {
            this.nombres[contador] = nombre;
            this.edades[contador] = edad;
            this.estaturas[contador] = estatura;
            contador++;
        } else {
            JOptionPane.showMessageDialog(null, "El jardín de niños está lleno.");
        }
    }

    public String mostrarNiños() {
        StringBuilder datos = new StringBuilder();
        for (int i = 0; i < contador; i++) {
            datos.append("Registro: ").append(i).append("\n");
            datos.append("Nombre: ").append(nombres[i]).append("\n");
            datos.append("Edad: ").append(edades[i]).append("\n");
            datos.append("Estatura: ").append(estaturas[i]).append(" cm\n\n");
        }
        return datos.toString();
    }

    public String buscarPorNombre(String nombre) {
        StringBuilder resultado = new StringBuilder();
        boolean encontrado = false;
        for (int i = 0; i < contador; i++) {
            if (nombres[i].equalsIgnoreCase(nombre)) {
                resultado.append("Registro: ").append(i).append("\n");
                resultado.append("Edad: ").append(edades[i]).append("\n");
                resultado.append("Estatura: ").append(estaturas[i]).append(" cm\n\n");
                encontrado = true;
            }
        }
        if (!encontrado) {
            return "No se encontraron niños con ese nombre.";
        }
        return resultado.toString();
    }

    public String mostrarPorEdad(int edad) {
        StringBuilder resultado = new StringBuilder();
        boolean encontrado = false;
        for (int i = 0; i < contador; i++) {
            if (edades[i] == edad) {
                resultado.append("Nombre: ").append(nombres[i]).append("\n");
                resultado.append("Estatura: ").append(estaturas[i]).append(" cm\n\n");
                encontrado = true;
            }
        }
        if (!encontrado) {
            return "No se encontraron niños con esa edad.";
        }
        return resultado.toString();
    }

    public String mostrarPorEstatura(int estatura) {
        StringBuilder resultado = new StringBuilder();
        boolean encontrado = false;
        for (int i = 0; i < contador; i++) {
            if (estaturas[i] == estatura) {
                resultado.append("Nombre: ").append(nombres[i]).append("\n");
                resultado.append("Edad: ").append(edades[i]).append("\n\n");
                encontrado = true;
            }
        }
        if (!encontrado) {
            return "No se encontraron niños con esa estatura.";
        }
        return resultado.toString();
    }

    public void modificarDato(int registro, int opcion, String nuevoDato) {
        try {
            if (registro >= 0 && registro < contador) {
                switch (opcion) {
                    case 1:
                        nombres[registro] = nuevoDato;
                        break;
                    case 2:
                        int nuevaEdad = Integer.parseInt(nuevoDato);
                        if (nuevaEdad >= 3 && nuevaEdad <= 6) {
                            edades[registro] = nuevaEdad;
                        } else {
                            JOptionPane.showMessageDialog(null, "Edad fuera de rango (3-6 años).");
                        }
                        break;
                    case 3:
                        estaturas[registro] = Integer.parseInt(nuevoDato);
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "Opción no válida.");
                }
            } else {
                JOptionPane.showMessageDialog(null, "Número de registro no válido.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Dato no válido. Ingrese un número.");
        }
    }

    public int getContador() {
        return contador;
    }
}
