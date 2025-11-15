/*
 * Descripcion: Programa para la gestión de estaturas en el jardín de niños "Niños Felices".
 * Analisis: Este programa permite almacenar y gestionar los datos de hasta 98 niños,
 * incluyendo su nombre, edad (entre 3 y 6 años) y estatura (en cm). Ofrece un menú
 * interactivo para realizar las siguientes operaciones:
 *  - Registrar los datos de todos los niños.
 *  - Mostrar un listado completo de los niños registrados.
 *  - Buscar niños por su nombre.
 *  - Filtrar y mostrar niños por una edad específica.
 *  - Filtrar y mostrar niños por una estatura específica.
 *  - Modificar los datos (nombre, edad o estatura) de un niño a través de su número de registro.
 *  La interacción con el usuario se realiza a través de JOptionPane.
 * Autor: Jules
 * Fecha: 15 de Noviembre de 2025
 */

import javax.swing.JOptionPane;

public class GestionJardin {

    private Nino[] ninos;
    private int contadorNinos;

    public GestionJardin() {
        ninos = new Nino[98];
        contadorNinos = 0;
    }

    public void mostrarMenu() {
        String opcion = "";
        do {
            try {
                opcion = JOptionPane.showInputDialog(null,
                        "-------------------------------------------------\n" +
                        "Jardín de niños \"Niños Felices\"\n" +
                        "-------------------------------------------------\n" +
                        "1. Almacenar información de los niños\n" +
                        "2. Mostrar todos los datos\n" +
                        "3. Buscar por nombre\n" +
                        "4. Mostrar por edad\n" +
                        "5. Mostrar por estatura\n" +
                        "6. Modificar datos\n" +
                        "7. Salir\n" +
                        "-------------------------------------------------\n\n" +
                        "Elige una opción:",
                        "Menú Principal", JOptionPane.INFORMATION_MESSAGE);

                if (opcion == null) {
                    break;
                }

                switch (opcion) {
                    case "1":
                        almacenarInformacion();
                        break;
                    case "2":
                        mostrarTodos();
                        break;
                    case "3":
                        buscarPorNombre();
                        break;
                    case "4":
                        mostrarPorEdad();
                        break;
                    case "5":
                        mostrarPorEstatura();
                        break;
                    case "6":
                        modificarDatos();
                        break;
                    case "7":
                        JOptionPane.showMessageDialog(null, "¡Hasta luego!", "Salida",
                                JOptionPane.INFORMATION_MESSAGE);
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "Opción no válida. Inténtalo de nuevo.", "Error",
                                JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Ha ocurrido un error inesperado.", "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        } while (opcion == null || !opcion.equals("7"));
    }

    public void almacenarInformacion() {
        if (contadorNinos >= 98) {
            JOptionPane.showMessageDialog(null, "El registro está lleno.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            String nombre = JOptionPane.showInputDialog(null, "Introduce el nombre del niño:", "Registro",
                    JOptionPane.QUESTION_MESSAGE);
            if (nombre == null || nombre.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "El nombre no puede estar vacío.", "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            int edad = Integer.parseInt(JOptionPane.showInputDialog(null, "Introduce la edad del niño (3-6 años):",
                    "Registro", JOptionPane.QUESTION_MESSAGE));
            if (edad < 3 || edad > 6) {
                JOptionPane.showMessageDialog(null, "La edad debe estar entre 3 y 6 años.", "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            double estatura = Double.parseDouble(JOptionPane.showInputDialog(null,
                    "Introduce la estatura del niño (en cm):", "Registro", JOptionPane.QUESTION_MESSAGE));
            if (estatura <= 0) {
                JOptionPane.showMessageDialog(null, "La estatura debe ser un número positivo.", "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            ninos[contadorNinos] = new Nino(nombre, edad, estatura);
            contadorNinos++;
            JOptionPane.showMessageDialog(null, "Niño registrado con éxito.", "Registro",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Por favor, introduce un número válido para la edad y la estatura.",
                    "Error de formato", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void mostrarTodos() {
        if (contadorNinos == 0) {
            JOptionPane.showMessageDialog(null, "No hay niños registrados.", "Información",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        StringBuilder lista = new StringBuilder("--- Lista de Niños ---\n");
        for (int i = 0; i < contadorNinos; i++) {
            lista.append("Registro ").append(i).append(":\n");
            lista.append("  Nombre: ").append(ninos[i].getNombre()).append("\n");
            lista.append("  Edad: ").append(ninos[i].getEdad()).append(" años\n");
            lista.append("  Estatura: ").append(ninos[i].getEstatura()).append(" cm\n\n");
        }
        JOptionPane.showMessageDialog(null, lista.toString(), "Datos de los Niños",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public void buscarPorNombre() {
        if (contadorNinos == 0) {
            JOptionPane.showMessageDialog(null, "No hay niños registrados.", "Información",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String nombreBusqueda = JOptionPane.showInputDialog(null, "Introduce el nombre a buscar:", "Búsqueda",
                JOptionPane.QUESTION_MESSAGE);
        if (nombreBusqueda == null || nombreBusqueda.trim().isEmpty()) {
            return;
        }

        StringBuilder resultado = new StringBuilder();
        boolean encontrado = false;
        for (int i = 0; i < contadorNinos; i++) {
            if (ninos[i].getNombre().equalsIgnoreCase(nombreBusqueda)) {
                resultado.append("Registro ").append(i).append(":\n");
                resultado.append("  Edad: ").append(ninos[i].getEdad()).append(" años\n");
                resultado.append("  Estatura: ").append(ninos[i].getEstatura()).append(" cm\n\n");
                encontrado = true;
            }
        }

        if (encontrado) {
            JOptionPane.showMessageDialog(null, resultado.toString(), "Resultados de la Búsqueda",
                    JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "No se encontraron niños con ese nombre.", "Búsqueda",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public void mostrarPorEdad() {
        if (contadorNinos == 0) {
            JOptionPane.showMessageDialog(null, "No hay niños registrados.", "Información",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        try {
            int edadBusqueda = Integer.parseInt(JOptionPane.showInputDialog(null,
                    "Introduce la edad a buscar (3-6 años):", "Búsqueda por Edad", JOptionPane.QUESTION_MESSAGE));
            if (edadBusqueda < 3 || edadBusqueda > 6) {
                JOptionPane.showMessageDialog(null, "La edad debe estar entre 3 y 6 años.", "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            StringBuilder resultado = new StringBuilder();
            boolean encontrado = false;
            for (int i = 0; i < contadorNinos; i++) {
                if (ninos[i].getEdad() == edadBusqueda) {
                    resultado.append("Nombre: ").append(ninos[i].getNombre()).append("\n");
                    resultado.append("  Estatura: ").append(ninos[i].getEstatura()).append(" cm\n\n");
                    encontrado = true;
                }
            }

            if (encontrado) {
                JOptionPane.showMessageDialog(null, resultado.toString(), "Niños de " + edadBusqueda + " años",
                        JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "No se encontraron niños con esa edad.", "Búsqueda por Edad",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Por favor, introduce un número válido para la edad.",
                    "Error de formato", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void mostrarPorEstatura() {
        if (contadorNinos == 0) {
            JOptionPane.showMessageDialog(null, "No hay niños registrados.", "Información",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        try {
            double estaturaBusqueda = Double.parseDouble(JOptionPane.showInputDialog(null,
                    "Introduce la estatura a buscar (en cm):", "Búsqueda por Estatura",
                    JOptionPane.QUESTION_MESSAGE));
            if (estaturaBusqueda <= 0) {
                JOptionPane.showMessageDialog(null, "La estatura debe ser un número positivo.", "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            StringBuilder resultado = new StringBuilder();
            boolean encontrado = false;
            for (int i = 0; i < contadorNinos; i++) {
                if (ninos[i].getEstatura() == estaturaBusqueda) {
                    resultado.append("Nombre: ").append(ninos[i].getNombre()).append("\n");
                    resultado.append("  Edad: ").append(ninos[i].getEdad()).append(" años\n\n");
                    encontrado = true;
                }
            }

            if (encontrado) {
                JOptionPane.showMessageDialog(null, resultado.toString(), "Niños con " + estaturaBusqueda + " cm",
                        JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "No se encontraron niños con esa estatura.",
                        "Búsqueda por Estatura", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Por favor, introduce un número válido para la estatura.",
                    "Error de formato", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void modificarDatos() {
        if (contadorNinos == 0) {
            JOptionPane.showMessageDialog(null, "No hay niños registrados.", "Información",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        try {
            int registro = Integer.parseInt(JOptionPane.showInputDialog(null,
                    "Introduce el número de registro a modificar (0-" + (contadorNinos - 1) + "):", "Modificar Datos",
                    JOptionPane.QUESTION_MESSAGE));

            if (registro < 0 || registro >= contadorNinos) {
                JOptionPane.showMessageDialog(null, "Número de registro no válido.", "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            String campo = JOptionPane.showInputDialog(null,
                    "¿Qué dato deseas modificar?\n1. Nombre\n2. Edad\n3. Estatura", "Seleccionar Campo",
                    JOptionPane.QUESTION_MESSAGE);

            if (campo == null)
                return;

            switch (campo) {
                case "1":
                    String nuevoNombre = JOptionPane.showInputDialog(null, "Introduce el nuevo nombre:",
                            "Modificar Nombre", JOptionPane.QUESTION_MESSAGE);
                    if (nuevoNombre != null && !nuevoNombre.trim().isEmpty()) {
                        ninos[registro].setNombre(nuevoNombre);
                        JOptionPane.showMessageDialog(null, "Nombre modificado con éxito.", "Modificación Exitosa",
                                JOptionPane.INFORMATION_MESSAGE);
                    }
                    break;
                case "2":
                    int nuevaEdad = Integer.parseInt(JOptionPane.showInputDialog(null,
                            "Introduce la nueva edad (3-6 años):", "Modificar Edad", JOptionPane.QUESTION_MESSAGE));
                    if (nuevaEdad >= 3 && nuevaEdad <= 6) {
                        ninos[registro].setEdad(nuevaEdad);
                        JOptionPane.showMessageDialog(null, "Edad modificada con éxito.", "Modificación Exitosa",
                                JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(null, "La edad debe estar entre 3 y 6 años.", "Error",
                                JOptionPane.ERROR_MESSAGE);
                    }
                    break;
                case "3":
                    double nuevaEstatura = Double.parseDouble(JOptionPane.showInputDialog(null,
                            "Introduce la nueva estatura (en cm):", "Modificar Estatura",
                            JOptionPane.QUESTION_MESSAGE));
                    if (nuevaEstatura > 0) {
                        ninos[registro].setEstatura(nuevaEstatura);
                        JOptionPane.showMessageDialog(null, "Estatura modificada con éxito.", "Modificación Exitosa",
                                JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(null, "La estatura debe ser un número positivo.", "Error",
                                JOptionPane.ERROR_MESSAGE);
                    }
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida.", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Por favor, introduce un número válido.", "Error de formato",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        GestionJardin gestion = new GestionJardin();
        gestion.mostrarMenu();
    }
}
