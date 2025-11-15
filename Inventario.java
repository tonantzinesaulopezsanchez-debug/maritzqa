import javax.swing.JOptionPane;

/**
 * Descripción del problema: Crear un programa para el control de inventario de una tienda de CD's,
 * gestionando un máximo de 50 CDs.
 * Análisis: La clase Inventario contiene la lógica principal del programa. Utiliza un arreglo de objetos CD
 * para almacenar el inventario. Presenta un menú al usuario para interactuar con el inventario,
 * permitiendo agregar, mostrar, buscar y vender CDs. Toda la interacción se realiza a través de JOptionPane.
 * Se incluye manejo de excepciones para garantizar la robustez del programa.
 * Autor: Jules
 * Fecha: 15 de noviembre de 2025
 */
public class Inventario {
    private static final int TAMANO_MAXIMO = 50;
    private static CD[] cds = new CD[TAMANO_MAXIMO];
    private static int contadorCDs = 0;

    public static void main(String[] args) {
        mostrarMenu();
    }

    public static void mostrarMenu() {
        String opcionStr;
        int opcion;

        do {
            opcionStr = JOptionPane.showInputDialog(null,
                    "**MENÚ PRINCIPAL**\n\n" +
                    "1. Ingresar un nuevo CD\n" +
                    "2. Mostrar todos los CDs\n" +
                    "3. Mostrar por nombre del artista\n" +
                    "4. Venta\n" +
                    "5. Salir\n\n" +
                    "Digite su opción:",
                    "Control de Inventario de CDs",
                    JOptionPane.INFORMATION_MESSAGE);

            try {
                opcion = Integer.parseInt(opcionStr);

                switch (opcion) {
                    case 1:
                        ingresarNuevoCD();
                        break;
                    case 2:
                        mostrarCDs();
                        break;
                    case 3:
                        mostrarPorArtista();
                        break;
                    case 4:
                        realizarVenta();
                        break;
                    case 5:
                        JOptionPane.showMessageDialog(null, "Saliendo del programa. ¡Hasta pronto!", "Salida", JOptionPane.INFORMATION_MESSAGE);
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "Opción no válida. Intente de nuevo.", "Error", JOptionPane.ERROR_MESSAGE);
                        break;
                }
            } catch (NumberFormatException e) {
                if (opcionStr != null) { // Si no es null, el usuario ingresó texto
                    JOptionPane.showMessageDialog(null, "Error: Debe ingresar un número.", "Error de Entrada", JOptionPane.ERROR_MESSAGE);
                }
                opcion = 0; // Se asigna 0 para continuar en el bucle si se presiona "Cancelar"
            }
        } while (opcionStr != null && !opcionStr.equals("5"));
    }

    public static void ingresarNuevoCD() {
        if (contadorCDs < TAMANO_MAXIMO) {
            try {
                String titulo = JOptionPane.showInputDialog(null, "Ingrese el título del CD:", "Nuevo CD", JOptionPane.QUESTION_MESSAGE);
                String artista = JOptionPane.showInputDialog(null, "Ingrese el nombre del artista:", "Nuevo CD", JOptionPane.QUESTION_MESSAGE);
                String genero = JOptionPane.showInputDialog(null, "Ingrese el género musical:", "Nuevo CD", JOptionPane.QUESTION_MESSAGE);
                double precio = Double.parseDouble(JOptionPane.showInputDialog(null, "Ingrese el precio:", "Nuevo CD", JOptionPane.QUESTION_MESSAGE));
                int cantidad = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese la cantidad en stock:", "Nuevo CD", JOptionPane.QUESTION_MESSAGE));

                cds[contadorCDs] = new CD(titulo, artista, genero, precio, cantidad);
                contadorCDs++;
                JOptionPane.showMessageDialog(null, "CD agregado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Error: El precio y la cantidad deben ser números válidos.", "Error de Entrada", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(null, "El inventario está lleno. No se pueden agregar más CDs.", "Inventario Lleno", JOptionPane.WARNING_MESSAGE);
        }
    }

    public static void mostrarCDs() {
        if (contadorCDs == 0) {
            JOptionPane.showMessageDialog(null, "No hay CDs en el inventario.", "Inventario Vacío", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        StringBuilder listaCds = new StringBuilder("=== LISTA DE CDs EN INVENTARIO ===\n\n");
        for (int i = 0; i < contadorCDs; i++) {
            listaCds.append("CD #").append(i + 1).append(":\n");
            listaCds.append(cds[i].toString()).append("\n\n");
        }
        JOptionPane.showMessageDialog(null, listaCds.toString(), "Inventario Completo", JOptionPane.PLAIN_MESSAGE);
    }

    public static void mostrarPorArtista() {
        if (contadorCDs == 0) {
            JOptionPane.showMessageDialog(null, "No hay CDs en el inventario para buscar.", "Inventario Vacío", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String artistaBuscado = JOptionPane.showInputDialog(null, "Ingrese el nombre del artista a buscar:", "Búsqueda por Artista", JOptionPane.QUESTION_MESSAGE);
        if (artistaBuscado == null) return;

        StringBuilder resultado = new StringBuilder("CDs encontrados del artista '" + artistaBuscado + "':\n\n");
        boolean encontrado = false;
        for (int i = 0; i < contadorCDs; i++) {
            if (cds[i].getArtista().equalsIgnoreCase(artistaBuscado.trim())) {
                resultado.append(cds[i].toString()).append("\n\n");
                encontrado = true;
            }
        }

        if (encontrado) {
            JOptionPane.showMessageDialog(null, resultado.toString(), "Resultado de Búsqueda", JOptionPane.PLAIN_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "No se encontraron CDs del artista '" + artistaBuscado + "'.", "Búsqueda sin Éxito", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public static void realizarVenta() {
        if (contadorCDs == 0) {
            JOptionPane.showMessageDialog(null, "No hay CDs en el inventario para vender.", "Inventario Vacío", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String tituloBuscado = JOptionPane.showInputDialog(null, "Ingrese el título del CD a vender:", "Venta de CD", JOptionPane.QUESTION_MESSAGE);
        if (tituloBuscado == null) return;

        for (int i = 0; i < contadorCDs; i++) {
            if (cds[i].getTitulo().equalsIgnoreCase(tituloBuscado.trim())) {
                if (cds[i].getCantidad() > 0) {
                    cds[i].setCantidad(cds[i].getCantidad() - 1);
                    JOptionPane.showMessageDialog(null, "Venta realizada con éxito. Quedan " + cds[i].getCantidad() + " unidades.", "Venta Exitosa", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(null, "No hay stock disponible para el CD '" + cds[i].getTitulo() + "'.", "Sin Stock", JOptionPane.WARNING_MESSAGE);
                }
                return;
            }
        }
        JOptionPane.showMessageDialog(null, "No se encontró ningún CD con ese título.", "CD no Encontrado", JOptionPane.INFORMATION_MESSAGE);
    }
}
