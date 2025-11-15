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

public class Principal {

    public static void main(String[] args) {
        Jardin jardin = new Jardin();
        String menu = "Control de Estaturas - Jardín de Niños 'Niños Felices'\n" +
                "1. Agregar niño\n" +
                "2. Mostrar todos los datos\n" +
                "3. Buscar por nombre\n" +
                "4. Mostrar por edad\n" +
                "5. Mostrar por estatura\n" +
                "6. Modificar dato\n" +
                "7. Salir";

        int opcion = 0;
        do {
            try {
                opcion = Integer.parseInt(JOptionPane.showInputDialog(menu));
                switch (opcion) {
                    case 1:
                        agregarNiño(jardin);
                        break;
                    case 2:
                        JOptionPane.showMessageDialog(null, jardin.mostrarNiños());
                        break;
                    case 3:
                        buscarPorNombre(jardin);
                        break;
                    case 4:
                        mostrarPorEdad(jardin);
                        break;
                    case 5:
                        mostrarPorEstatura(jardin);
                        break;
                    case 6:
                        modificarDato(jardin);
                        break;
                    case 7:
                        JOptionPane.showMessageDialog(null, "Saliendo del programa.");
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "Opción no válida.");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Ingrese un número válido.");
            }
        } while (opcion != 7);
    }

    public static void agregarNiño(Jardin jardin) {
        try {
            String nombre = JOptionPane.showInputDialog("Ingrese el nombre del niño:");
            int edad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la edad del niño (3-6):"));
            if (edad < 3 || edad > 6) {
                JOptionPane.showMessageDialog(null, "Edad fuera de rango.");
                return;
            }
            int estatura = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la estatura del niño (cm):"));
            jardin.agregarNiño(nombre, edad, estatura);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Dato no válido. Ingrese un número.");
        }
    }

    public static void buscarPorNombre(Jardin jardin) {
        String nombre = JOptionPane.showInputDialog("Ingrese el nombre a buscar:");
        JOptionPane.showMessageDialog(null, jardin.buscarPorNombre(nombre));
    }

    public static void mostrarPorEdad(Jardin jardin) {
        try {
            int edad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la edad a buscar (3-6):"));
            if (edad < 3 || edad > 6) {
                JOptionPane.showMessageDialog(null, "Edad fuera de rango.");
                return;
            }
            JOptionPane.showMessageDialog(null, jardin.mostrarPorEdad(edad));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Dato no válido. Ingrese un número.");
        }
    }

    public static void mostrarPorEstatura(Jardin jardin) {
        try {
            int estatura = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la estatura a buscar (cm):"));
            JOptionPane.showMessageDialog(null, jardin.mostrarPorEstatura(estatura));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Dato no válido. Ingrese un número.");
        }
    }

    public static void modificarDato(Jardin jardin) {
        try {
            int registro = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el número de registro a modificar:"));
            if (registro < 0 || registro >= jardin.getContador()) {
                JOptionPane.showMessageDialog(null, "Registro no válido.");
                return;
            }
            String menuModificar = "Seleccione el dato a modificar:\n" +
                    "1. Nombre\n" +
                    "2. Edad\n" +
                    "3. Estatura";
            int opcion = Integer.parseInt(JOptionPane.showInputDialog(menuModificar));
            String nuevoDato = JOptionPane.showInputDialog("Ingrese el nuevo dato:");
            jardin.modificarDato(registro, opcion, nuevoDato);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Dato no válido. Ingrese un número.");
        }
    }
}
