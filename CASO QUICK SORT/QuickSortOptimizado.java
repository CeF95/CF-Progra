public class QuickSortOptimizado {

    public static void quickSort(int[] arr, int inicio, int fin) {
        if (inicio < fin) {
            int pivoteIndex = particionar(arr, inicio, fin);
            quickSort(arr, inicio, pivoteIndex - 1);
            quickSort(arr, pivoteIndex + 1, fin);
        }
    }

    private static int particionar(int[] arr, int inicio, int fin) {
        int pivote = arr[inicio];
        int izquierda = inicio + 1;
        int derecha = fin;

        while (izquierda <= derecha) {
            while (izquierda <= fin && arr[izquierda] <= pivote) {
                izquierda++;
            }
            while (derecha > inicio && arr[derecha] > pivote) {
                derecha--;
            }
            if (izquierda < derecha) {
                intercambiar(arr, izquierda, derecha);
            }
        }
        intercambiar(arr, inicio, derecha);
        return derecha;
    }

    private static void intercambiar(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        int[] datos = {15, 22, 13, 27, 12, 10, 20, 25};

        System.out.println("Arreglo original:");
        for (int num : datos) {
            System.out.print(num + " ");
        }

        // Medición de tiempo
        long inicioTiempo = System.nanoTime();
        quickSort(datos, 0, datos.length - 1);
        long finTiempo = System.nanoTime();

        System.out.println("\n\nArreglo ordenado:");
        for (int num : datos) {
            System.out.print(num + " ");
        }

        long tiempoTotal = finTiempo - inicioTiempo;
        System.out.println("\n\nTiempo de ejecución: " + tiempoTotal + " nanosegundos");
    }
}