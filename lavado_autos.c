#include <stdio.h>
#include <stdlib.h>
#include <string.h>

// Estructura para almacenar los datos de un auto
struct Auto {
    char placas[20];
    char color[20];
    char marca[20];
    char modelo[20];
    char tipoServicio[20];
};

// Nodo de la lista doblemente enlazada
struct Nodo {
    struct Auto autoInfo;
    struct Nodo* siguiente;
    struct Nodo* anterior;
};

// Estructura de la cola
struct Cola {
    struct Nodo* frente;
    struct Nodo* final;
};

// Prototipos de funciones
void agregarServicio(struct Cola* cola);
void asignarServicio(struct Cola* cola);
void mostrarListaEspera(struct Cola* cola);
void verSiguiente(struct Cola* cola);
void limpiarCola(struct Cola* cola);
void menu(struct Cola* cola);

int main() {
    struct Cola cola = { NULL, NULL };
    menu(&cola);
    return 0;
}

// Función para leer una línea de texto de forma segura
void leerLinea(char* buffer, int longitud) {
    fgets(buffer, longitud, stdin);
    buffer[strcspn(buffer, "\n")] = 0;
}

// Función para limpiar el buffer de entrada
void limpiarBuffer() {
    int c;
    while ((c = getchar()) != '\n' && c != EOF);
}

// Función para agregar un auto a la cola
void agregarServicio(struct Cola* cola) {
    struct Nodo* nuevoNodo = (struct Nodo*)malloc(sizeof(struct Nodo));
    if (nuevoNodo == NULL) {
        printf("Error: No se pudo asignar memoria.\n");
        return;
    }

    printf("Ingrese los datos del auto:\n");
    printf("Placas: ");
    leerLinea(nuevoNodo->autoInfo.placas, sizeof(nuevoNodo->autoInfo.placas));
    printf("Color: ");
    leerLinea(nuevoNodo->autoInfo.color, sizeof(nuevoNodo->autoInfo.color));
    printf("Marca: ");
    leerLinea(nuevoNodo->autoInfo.marca, sizeof(nuevoNodo->autoInfo.marca));
    printf("Modelo: ");
    leerLinea(nuevoNodo->autoInfo.modelo, sizeof(nuevoNodo->autoInfo.modelo));
    printf("Tipo de servicio (sencillo, aspirado, premium): ");
    leerLinea(nuevoNodo->autoInfo.tipoServicio, sizeof(nuevoNodo->autoInfo.tipoServicio));

    nuevoNodo->siguiente = NULL;
    nuevoNodo->anterior = cola->final;

    if (cola->final == NULL) {
        cola->frente = nuevoNodo;
    } else {
        cola->final->siguiente = nuevoNodo;
    }
    cola->final = nuevoNodo;
    printf("Auto agregado a la lista de espera.\n");
}

// Función para asignar un servicio y eliminar el auto de la cola
void asignarServicio(struct Cola* cola) {
    if (cola->frente == NULL) {
        printf("No hay autos en la lista de espera.\n");
        return;
    }

    struct Nodo* nodoEliminar = cola->frente;
    printf("Asignando servicio al siguiente auto:\n");
    printf("Placas: %s\n", nodoEliminar->autoInfo.placas);
    printf("Color: %s\n", nodoEliminar->autoInfo.color);
    printf("Marca: %s\n", nodoEliminar->autoInfo.marca);
    printf("Modelo: %s\n", nodoEliminar->autoInfo.modelo);
    printf("Tipo de servicio: %s\n", nodoEliminar->autoInfo.tipoServicio);

    cola->frente = cola->frente->siguiente;
    if (cola->frente == NULL) {
        cola->final = NULL;
    } else {
        cola->frente->anterior = NULL;
    }

    free(nodoEliminar);
    printf("Servicio asignado y auto eliminado de la lista.\n");
}

// Función para mostrar todos los autos en la lista de espera
void mostrarListaEspera(struct Cola* cola) {
    if (cola->frente == NULL) {
        printf("No hay autos en la lista de espera.\n");
        return;
    }

    printf("\n--- Lista de Espera ---\n");
    struct Nodo* actual = cola->frente;
    while (actual != NULL) {
        printf("Placas: %s, Color: %s, Marca: %s, Modelo: %s, Servicio: %s\n",
               actual->autoInfo.placas, actual->autoInfo.color,
               actual->autoInfo.marca, actual->autoInfo.modelo,
               actual->autoInfo.tipoServicio);
        actual = actual->siguiente;
    }
}

// Función para ver el siguiente auto en la lista
void verSiguiente(struct Cola* cola) {
    if (cola->frente == NULL) {
        printf("No hay autos en la lista de espera.\n");
        return;
    }

    printf("El siguiente auto en la lista es:\n");
    printf("Placas: %s\n", cola->frente->autoInfo.placas);
    printf("Color: %s\n", cola->frente->autoInfo.color);
    printf("Marca: %s\n", cola->frente->autoInfo.marca);
    printf("Modelo: %s\n", cola->frente->autoInfo.modelo);
    printf("Tipo de servicio: %s\n", cola->frente->autoInfo.tipoServicio);
}

// Función para limpiar la cola
void limpiarCola(struct Cola* cola) {
    while (cola->frente != NULL) {
        struct Nodo* nodoEliminar = cola->frente;
        cola->frente = cola->frente->siguiente;
        free(nodoEliminar);
    }
    cola->final = NULL;
}

void menu(struct Cola* cola) {
    int opcion;
    do {
        printf("\n--- Lavado de Autos ---\n");
        printf("1. Agregar servicio\n");
        printf("2. Asignacion del servicio\n");
        printf("3. Mostrar lista de espera\n");
        printf("4. Ver siguiente\n");
        printf("5. Salir\n");
        printf("Seleccione una opcion: ");
        scanf("%d", &opcion);
        limpiarBuffer();

        switch (opcion) {
            case 1:
                agregarServicio(cola);
                break;
            case 2:
                asignarServicio(cola);
                break;
            case 3:
                mostrarListaEspera(cola);
                break;
            case 4:
                verSiguiente(cola);
                break;
            case 5:
                limpiarCola(cola);
                printf("Programa terminado.\n");
                break;
            default:
                printf("Opcion no valida. Intente de nuevo.\n");
        }
    } while (opcion != 5);
}
