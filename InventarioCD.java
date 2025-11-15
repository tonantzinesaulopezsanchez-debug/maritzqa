/*
 * Descripcion: Programa para gestionar un inventario de CDs.
 * Analisis: Este programa utiliza un menu interactivo para permitir al
 * usuario realizar operaciones como agregar, mostrar y vender CDs.
 * La interaccion se realiza a traves de JOptionPane y se manejan
 * excepciones para entradas invalidas.
 * Autor: Jules
 * Fecha: 15/11/2025
 */

import javax.swing.JOptionPane;

public class InventarioCD {

    private static CD[] inventario = new CD[50];
    private static int contadorCDs = 0;

    public static void main(String[] args) {
        mostrarMenu();
    }

    public static void mostrarMenu() {
        String opcion;
        do {
            opcion = JOptionPane.showInputDialog(
                "** Menu de Inventario de CD's **\n" +
                "1. Ingresar un nuevo CD\n" +
                "2. Mostrar todos los CD's\n" +
                "3. Mostrar por nombre del artista\n" +
                "4. Venta\n" +
                "5. Salir"
            );

            if (opcion != null) {
                switch (opcion) {
                    case "1":
                        ingresarCD();
                        break;
                    case "2":
                        mostrarTodosLosCDs();
                        break;
                    case "3":
                        mostrarPorArtista();
                        break;
                    case "4":
                        realizarVenta();
                        break;
                    case "5":
                        JOptionPane.showMessageDialog(null, "Saliendo del programa...");
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "Opcion no valida. Intente de nuevo.");
                }
            }
        } while (opcion != null && !opcion.equals("5"));
    }

    public static void ingresarCD() {
        if (contadorCDs < inventario.length) {
            try {
                String nombre = JOptionPane.showInputDialog("Ingrese el nombre del CD:");
                String cantante = JOptionPane.showInputDialog("Ingrese el nombre del cantante:");
                int anio = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el anio del CD:"));
                double precio = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el precio del CD:"));
                int existencia = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la cantidad en existencia:"));

                inventario[contadorCDs] = new CD(nombre, cantante, anio, precio, existencia);
                contadorCDs++;
                JOptionPane.showMessageDialog(null, "CD agregado exitosamente.");
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Error: Ingrese un valor numerico valido para anio, precio o existencia.");
            }
        } else {
            JOptionPane.showMessageDialog(null, "Inventario lleno. No se pueden agregar mas CD's.");
        }
    }

    public static void mostrarTodosLosCDs() {
        if (contadorCDs == 0) {
            JOptionPane.showMessageDialog(null, "No hay CD's en el inventario.");
            return;
        }

        StringBuilder listaCDs = new StringBuilder("--- Lista de CD's ---\n");
        for (int i = 0; i < contadorCDs; i++) {
            listaCDs.append("CD ").append(i + 1).append(":\n");
            listaCDs.append("  Nombre: ").append(inventario[i].getNombre()).append("\n");
            listaCDs.append("  Cantante: ").append(inventario[i].getCantante()).append("\n");
            listaCDs.append("  Anio: ").append(inventario[i].getAnio()).append("\n");
            listaCDs.append("  Precio: $").append(inventario[i].getPrecio()).append("\n");
            listaCDs.append("  Existencia: ").append(inventario[i].getExistencia()).append("\n\n");
        }
        JOptionPane.showMessageDialog(null, listaCDs.toString());
    }

    public static void mostrarPorArtista() {
        if (contadorCDs == 0) {
            JOptionPane.showMessageDialog(null, "No hay CD's en el inventario.");
            return;
        }

        String artista = JOptionPane.showInputDialog("Ingrese el nombre del artista a buscar:");
        if (artista == null || artista.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Busqueda cancelada o nombre de artista vacio.");
            return;
        }

        StringBuilder cdsEncontrados = new StringBuilder();
        boolean encontrado = false;
        for (int i = 0; i < contadorCDs; i++) {
            if (inventario[i].getCantante().equalsIgnoreCase(artista)) {
                cdsEncontrados.append("Nombre: ").append(inventario[i].getNombre()).append("\n");
                cdsEncontrados.append("Anio: ").append(inventario[i].getAnio()).append("\n");
                cdsEncontrados.append("Precio: $").append(inventario[i].getPrecio()).append("\n");
                cdsEncontrados.append("Existencia: ").append(inventario[i].getExistencia()).append("\n\n");
                encontrado = true;
            }
        }

        if (encontrado) {
            JOptionPane.showMessageDialog(null, "CD's encontrados del artista '" + artista + "':\n" + cdsEncontrados.toString());
        } else {
            JOptionPane.showMessageDialog(null, "No se encontraron CD's del artista '" + artista + "'.");
        }
    }

    public static void realizarVenta() {
        if (contadorCDs == 0) {
            JOptionPane.showMessageDialog(null, "No hay CD's para vender.");
            return;
        }

        String nombreCD = JOptionPane.showInputDialog("Ingrese el nombre del CD a vender:");
        if (nombreCD == null || nombreCD.trim().isEmpty()) {
             JOptionPane.showMessageDialog(null, "Venta cancelada o nombre de CD vacio.");
             return;
        }

        int cdIndex = -1;
        for (int i = 0; i < contadorCDs; i++) {
            if (inventario[i].getNombre().equalsIgnoreCase(nombreCD)) {
                cdIndex = i;
                break;
            }
        }

        if (cdIndex != -1) {
            try {
                int cantidad = Integer.parseInt(JOptionPane.showInputDialog("CD: " + inventario[cdIndex].getNombre() + "\nExistencia: " + inventario[cdIndex].getExistencia() + "\n\nIngrese la cantidad a comprar:"));

                if (cantidad > 0 && cantidad <= inventario[cdIndex].getExistencia()) {
                    double total = cantidad * inventario[cdIndex].getPrecio();
                    double pago = Double.parseDouble(JOptionPane.showInputDialog("Total a pagar: $" + total + "\nIngrese el monto del pago:"));

                    if (pago >= total) {
                        inventario[cdIndex].setExistencia(inventario[cdIndex].getExistencia() - cantidad);
                        double cambio = pago - total;
                        JOptionPane.showMessageDialog(null, "Venta exitosa.\nSu cambio es: $" + String.format("%.2f", cambio));
                    } else {
                        JOptionPane.showMessageDialog(null, "El monto del pago es insuficiente.");
                    }
                } else if (cantidad <= 0) {
                    JOptionPane.showMessageDialog(null, "La cantidad debe ser mayor que cero.");
                } else {
                    JOptionPane.showMessageDialog(null, "No hay suficientes existencias del CD.");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Error: Ingrese un valor numerico valido para cantidad o pago.");
            }
        } else {
            JOptionPane.showMessageDialog(null, "No se encontro el CD con el nombre '" + nombreCD + "'.");
        }
    }
}
