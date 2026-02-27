import java.util.Random;

public class QuickSortEscenarios {

    public static void quickSort(int[] arr, int inicio, int fin, String tipoPivote) {
        if (inicio < fin) {
            int pivoteIndex = particionar(arr, inicio, fin, tipoPivote);
            quickSort(arr, inicio, pivoteIndex - 1, tipoPivote);
            quickSort(arr, pivoteIndex + 1, fin, tipoPivote);
        }
    }

    private static int particionar(int[] arr, int inicio, int fin, String tipoPivote) {
        int pivote;
        Random rand = new Random();

        switch (tipoPivote) {
            case "ultimo":
                pivote = arr[fin];
                break;
            case "medio":
                pivote = arr[(inicio + fin) / 2];
                break;
            case "aleatorio":
                pivote = arr[inicio + rand.nextInt(fin - inicio + 1)];
                break;
            default: // primer elemento
                pivote = arr[inicio];
        }

        int i = inicio - 1;
        for (int j = inicio; j < fin; j++) {
            if (arr[j] <= pivote) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[fin];
        arr[fin] = temp;
        return i + 1;
    }

    public static void main(String[] args) {
        int[] datosOriginal = {15, 22, 13, 27, 12, 10, 20, 25};
        String[] escenarios = {"primer", "ultimo", "medio", "aleatorio"};

        for (String escenario : escenarios) {
            int[] datos = datosOriginal.clone();
            long inicio = System.nanoTime();
            quickSort(datos, 0, datos.length - 1, escenario);
            long fin = System.nanoTime();
            double tiempoMs = (fin - inicio) / 1e6;

            System.out.print("Escenario " + escenario + ": " + tiempoMs + " ms | Resultado: ");
            for (int num : datos) {
                System.out.print(num + " ");
            }
            System.out.println();
        }
    }
}