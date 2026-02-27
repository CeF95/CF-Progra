# METODO DE ORDENAMIENTO QUICK SORT 
# PROMPT

EN BASE A ESTE CODIGO 

public class BurbujaNormalConTiempo { public static void main(String[] args) { int[] datos = {10, 12, 13, 15, 20, 22, 25, 27};
    // Copia de la lista para aplicar el método
    int[] datosNormal = datos.clone();

    // Medición de tiempo con nanoTime
    long inicio = System.nanoTime();
    burbujaNormal(datosNormal);
    long fin = System.nanoTime();

    // Mostrar resultados
    System.out.println("Resultado Burbuja Normal:");
    imprimir(datosNormal);
    System.out.println("Tiempo Burbuja Normal: " + (fin - inicio) + " nanosegundos");
}

// Método burbuja normal
public static void burbujaNormal(int[] arr) {
    int n = arr.length;
    for (int i = 0; i < n - 1; i++) {
        for (int j = 0; j < n - 1; j++) {
            if (arr[j] > arr[j + 1]) {
                // Intercambio
                int temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
            }
        }
    }
}

// Método para imprimir el arreglo
public static void imprimir(int[] arr) {
    for (int num : arr) {
        System.out.print(num + " ");
    }
    System.out.println();
}
} 

CREAME UNA ALTERNATIVA PREFERIBLEMENTE CON EL METODO QUICK SORT EN JAVA
