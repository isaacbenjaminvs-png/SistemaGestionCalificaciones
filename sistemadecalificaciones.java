import java.util.Scanner;

public class SistemaGestionCalificaciones {

    // Método para mostrar el arreglo
    public static void mostrar(int[] arreglo) {
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print(arreglo[i] + " ");
        }
        System.out.println();
    }

    // Método Burbuja
    public static int[] burbuja(int[] arreglo) {
        int[] a = arreglo.clone();

        for (int i = 0; i < a.length - 1; i++) {
            for (int j = 0; j < a.length - 1 - i; j++) {
                if (a[j] > a[j + 1]) {
                    int aux = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = aux;
                }
            }
        }
        return a;
    }

    // Método Selección
    public static int[] seleccion(int[] arreglo) {
        int[] a = arreglo.clone();

        for (int i = 0; i < a.length - 1; i++) {
            int menor = i;

            for (int j = i + 1; j < a.length; j++) {
                if (a[j] < a[menor]) {
                    menor = j;
                }
            }

            int aux = a[i];
            a[i] = a[menor];
            a[menor] = aux;
        }
        return a;
    }

    // Método Inserción
    public static int[] insercion(int[] arreglo) {
        int[] a = arreglo.clone();

        for (int i = 1; i < a.length; i++) {
            int actual = a[i];
            int j = i - 1;

            while (j >= 0 && a[j] > actual) {
                a[j + 1] = a[j];
                j--;
            }

            a[j + 1] = actual;
        }

        return a;
    }

    // Búsqueda Secuencial
    public static int busquedaSecuencial(int[] arreglo, int valor) {
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i] == valor) {
                return i;
            }
        }
        return -1;
    }

    // Búsqueda Binaria
    public static int busquedaBinaria(int[] arreglo, int valor) {
        int inicio = 0;
        int fin = arreglo.length - 1;

        while (inicio <= fin) {
            int medio = (inicio + fin) / 2;

            if (arreglo[medio] == valor) {
                return medio;
            } else if (valor < arreglo[medio]) {
                fin = medio - 1;
            } else {
                inicio = medio + 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            int[] calificaciones = new int[10];
            
            // Ingreso de calificaciones
            System.out.println("=== SISTEMA DE GESTIÓN DE CALIFICACIONES ===");
            
            for (int i = 0; i < calificaciones.length; i++) {
                System.out.print("Ingrese la calificación " + (i + 1) + ": ");
                calificaciones[i] = sc.nextInt();
            }
            
            // Mostrar originales
            System.out.println("\nCalificaciones originales:");
            mostrar(calificaciones);
            
            // Ordenamiento
            int[] burbuja = burbuja(calificaciones);
            int[] seleccion = seleccion(calificaciones);
            int[] insercion = insercion(calificaciones);
            
            System.out.println("\nOrdenadas por Burbuja:");
            mostrar(burbuja);
            
            System.out.println("\nOrdenadas por Selección:");
            mostrar(seleccion);
            
            System.out.println("\nOrdenadas por Inserción:");
            mostrar(insercion);
            
            // Comparación
            System.out.println("\nComparación de resultados:");
            System.out.println("Los tres algoritmos producen el mismo arreglo ordenado.");
            System.out.println("La diferencia está en la forma y eficiencia con la que ordenan los datos.");
            
            // Búsqueda
            System.out.print("\nIngrese la calificación que desea buscar: ");
            int buscar = sc.nextInt();
            
            int posSec = busquedaSecuencial(calificaciones, buscar);
            
            if (posSec != -1) {
                System.out.println("Búsqueda Secuencial: encontrada en la posición " + posSec);
            } else {
                System.out.println("Búsqueda Secuencial: la calificación no existe.");
            }
            
            int posBin = busquedaBinaria(insercion, buscar);
            
            if (posBin != -1) {
                System.out.println("Búsqueda Binaria: encontrada en la posición " + posBin + " del arreglo ordenado.");
            } else {
                System.out.println("Búsqueda Binaria: la calificación no existe.");
            }
        }
    }
}