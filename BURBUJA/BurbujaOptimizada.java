public class BurbujaOptimizada {
    public static void main(String[] args) {
        int[] datos = {10, 12, 13, 15, 20, 22, 25, 27};

        // Mostrar arreglo original
        System.out.println("Arreglo original:");
        imprimirArreglo(datos);

        // Medir tiempo inicial
        long inicio = System.nanoTime();

        // Ordenamiento burbuja optimizado
        burbujaOptimizada(datos);

        // Medir tiempo final
        long fin = System.nanoTime();

        // Mostrar arreglo ordenado
        System.out.println("\nArreglo ordenado:");
        imprimirArreglo(datos);

        // Mostrar tiempo de ejecución
        long tiempo = fin - inicio;
        System.out.println("\nTiempo de ejecución (nanosegundos): " + tiempo);
    }

    public static void burbujaOptimizada(int[] arr) {
        boolean intercambio;
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            intercambio = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Intercambiar
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    intercambio = true;
                }
            }
            // Si no hubo intercambio, el arreglo ya está ordenado
            if (!intercambio) break;
        }
    }

    public static void imprimirArreglo(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}