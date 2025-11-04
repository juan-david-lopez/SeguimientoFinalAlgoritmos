/**
 * SMALLER ELEMENTS COUNT - DIVIDE Y VENCERÁS
 * 
 * DESCRIPCIÓN:
 * Dado un arreglo de N elementos, por cada elemento A[i], cuenta cuántos 
 * elementos a la derecha son menores que A[i].
 * 
 * ESTRATEGIA: Divide y Vencerás (basado en Merge Sort)
 * - Dividir: Partir el arreglo en dos mitades
 * - Conquistar: Contar elementos menores en cada mitad recursivamente
 * - Combinar: Durante el merge, contar elementos de la derecha menores que los de la izquierda
 * 
 * COMPLEJIDAD:
 * - TEMPORAL: O(n log n)
 *   * Dividimos el arreglo en 2 mitades recursivamente: log n niveles
 *   * En cada nivel hacemos merge en tiempo lineal: O(n)
 *   * Total: O(n log n) - igual que Merge Sort
 * 
 * - ESPACIAL: O(n)
 *   * Arreglo temporal para merge: O(n)
 *   * Arreglo de índices: O(n)
 *   * Arreglo de resultados: O(n)
 *   * Pila de recursión: O(log n)
 *   * Total: O(n)
 * 
 * PRUEBA DE ESCRITORIO:
 * Ejemplo: [5, 2, 6, 1, 3]
 * Índices: [0, 1, 2, 3, 4]
 * 
 * Nivel 0: [5, 2, 6, 1, 3] con índices [0, 1, 2, 3, 4]
 *          └─ Dividir en [5, 2] (idx: [0, 1]) y [6, 1, 3] (idx: [2, 3, 4])
 * 
 * Nivel 1 - Izquierda: [5, 2] (idx: [0, 1])
 *          └─ Dividir en [5] (idx: [0]) y [2] (idx: [1])
 *             - Merge: 2 < 5, entonces count[0] += 1
 *             - Resultado ordenado: [2, 5] (idx: [1, 0])
 *             - Counts actuales: [1, 0, 0, 0, 0]
 * 
 * Nivel 1 - Derecha: [6, 1, 3] (idx: [2, 3, 4])
 *          └─ Dividir en [6] (idx: [2]) y [1, 3] (idx: [3, 4])
 *             - [1, 3] se divide en [1] y [3]
 *             - Merge [1, 3]: 1 < 3, ya ordenado
 *             - Merge [6] con [1, 3]:
 *               * 1 < 6, count[2] += 1
 *               * 3 < 6, count[2] += 1
 *             - Resultado ordenado: [1, 3, 6] (idx: [3, 4, 2])
 *             - Counts actuales: [1, 0, 2, 0, 0]
 * 
 * Nivel 0 - Combinar: [2, 5] con [1, 3, 6]
 *          - Merge proceso:
 *            * 1 < 2, procesar 1
 *            * 2 < 3, count[1] += 2 (quedan 3, 6), procesar 2
 *            * 3 < 5, count[0] += 2 (quedan 3, 6), procesar 3
 *            * 5 < 6, procesar 5
 *            * procesar 6
 *          - Counts finales: [3, 1, 2, 0, 0]
 * 
 * Resultado: [3, 1, 2, 0, 0] ✓
 */

public class SmallerElementsCount {
    
    // Arreglo para almacenar los conteos
    private static int[] counts;
    
    /**
     * Cuenta elementos menores a la derecha para cada posición
     * @param arr Arreglo de entrada
     * @return Arreglo con los conteos
     */
    public static int[] countSmallerElements(int[] arr) {
        if (arr == null || arr.length == 0) {
            return new int[0];
        }
        
        int n = arr.length;
        counts = new int[n];
        
        // Crear arreglo de índices para mantener posiciones originales
        int[] indices = new int[n];
        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }
        
        // Llamar a merge sort modificado
        mergeSortAndCount(arr, indices, 0, n - 1);
        
        return counts;
    }
    
    /**
     * Merge sort modificado que cuenta elementos menores a la derecha
     * @param arr Arreglo original
     * @param indices Arreglo de índices
     * @param left Índice izquierdo
     * @param right Índice derecho
     */
    private static void mergeSortAndCount(int[] arr, int[] indices, int left, int right) {
        if (left >= right) {
            return;
        }
        
        // DIVIDIR
        int mid = left + (right - left) / 2;
        
        // CONQUISTAR
        mergeSortAndCount(arr, indices, left, mid);
        mergeSortAndCount(arr, indices, mid + 1, right);
        
        // COMBINAR
        merge(arr, indices, left, mid, right);
    }
    
    /**
     * Combina dos subarreglos ordenados y cuenta elementos menores
     * @param arr Arreglo original
     * @param indices Arreglo de índices
     * @param left Inicio del primer subarreglo
     * @param mid Final del primer subarreglo
     * @param right Final del segundo subarreglo
     */
    private static void merge(int[] arr, int[] indices, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        
        // Crear arreglos temporales
        int[] leftIndices = new int[n1];
        int[] rightIndices = new int[n2];
        
        for (int i = 0; i < n1; i++) {
            leftIndices[i] = indices[left + i];
        }
        for (int i = 0; i < n2; i++) {
            rightIndices[i] = indices[mid + 1 + i];
        }
        
        int i = 0, j = 0, k = left;
        int rightCount = 0; // Contador de elementos del lado derecho ya procesados
        
        // Merge y contar
        while (i < n1 && j < n2) {
            if (arr[rightIndices[j]] < arr[leftIndices[i]]) {
                // Elemento derecho es menor
                indices[k++] = rightIndices[j++];
                rightCount++;
            } else {
                // Elemento izquierdo es menor o igual
                // Todos los elementos ya procesados del lado derecho son menores
                counts[leftIndices[i]] += rightCount;
                indices[k++] = leftIndices[i++];
            }
        }
        
        // Copiar elementos restantes de la izquierda
        while (i < n1) {
            counts[leftIndices[i]] += rightCount;
            indices[k++] = leftIndices[i++];
        }
        
        // Copiar elementos restantes de la derecha
        while (j < n2) {
            indices[k++] = rightIndices[j++];
        }
    }
    
    /**
     * Imprime un arreglo de forma visual
     */
    private static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
    
    /**
     * Verifica si dos arreglos son iguales
     */
    private static boolean arraysEqual(int[] arr1, int[] arr2) {
        if (arr1.length != arr2.length) return false;
        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i] != arr2[i]) return false;
        }
        return true;
    }
    
    /**
     * Método principal para pruebas
     */
    public static void main(String[] args) {
        System.out.println("=".repeat(70));
        System.out.println("SMALLER ELEMENTS COUNT - DIVIDE Y VENCERÁS");
        System.out.println("=".repeat(70));
        System.out.println();
        
        // Caso de prueba 1: Ejemplo dado
        System.out.println("CASO DE PRUEBA 1:");
        int[] arr1 = {5, 2, 6, 1, 3};
        System.out.print("Arreglo: ");
        printArray(arr1);
        int[] result1 = countSmallerElements(arr1);
        System.out.print("Resultado: ");
        printArray(result1);
        int[] expected1 = {3, 1, 2, 0, 0};
        System.out.print("Esperado:  ");
        printArray(expected1);
        System.out.println("Resultado: " + (arraysEqual(result1, expected1) ? "✓ CORRECTO" : "✗ INCORRECTO"));
        System.out.println();
        
        System.out.println("=".repeat(70));
        System.out.println("ANÁLISIS DE COMPLEJIDAD");
        System.out.println("=".repeat(70));
        System.out.println("Complejidad Temporal: O(n log n)");
        System.out.println("  - Dividimos el problema en 2 mitades: log n niveles de recursión");
        System.out.println("  - En cada nivel hacemos merge en tiempo lineal: O(n)");
        System.out.println("  - Total: O(n) × O(log n) = O(n log n)");
        System.out.println("  - Similar a Merge Sort estándar");
        System.out.println();
        System.out.println("Complejidad Espacial: O(n)");
        System.out.println("  - Arreglo de conteos: O(n)");
        System.out.println("  - Arreglo de índices: O(n)");
        System.out.println("  - Arreglos temporales en merge: O(n)");
        System.out.println("  - Pila de recursión: O(log n)");
        System.out.println("  - Total: O(n)");
        System.out.println("=".repeat(70));
    }
}
