/**
 * MAJORITY ELEMENT - DIVIDE Y VENCERÁS
 * 
 * DESCRIPCIÓN:
 * Dado un arreglo de N elementos, encuentra si existe un número que aparece 
 * más de la mitad de las veces. Si existe, retórnelo, de lo contrario retorne -1.
 * 
 * ESTRATEGIA: Divide y Vencerás
 * - Dividir: Partir el arreglo en dos mitades
 * - Conquistar: Encontrar el elemento mayoritario en cada mitad recursivamente
 * - Combinar: Verificar cuál de los candidatos es realmente mayoritario en todo el arreglo
 * 
 * COMPLEJIDAD:
 * - TEMPORAL: O(n log n)
 *   * Dividimos el arreglo en 2 mitades recursivamente: log n niveles
 *   * En cada nivel contamos ocurrencias: O(n) en total por nivel
 *   * Total: O(n log n)
 * 
 * - ESPACIAL: O(log n)
 *   * Pila de recursión tiene profundidad log n
 *   * No usamos estructuras de datos adicionales proporcionales a n
 * 
 * PRUEBA DE ESCRITORIO:
 * Ejemplo: [2, 2, 1, 1, 1, 2, 2]
 * 
 * Nivel 0: [2, 2, 1, 1, 1, 2, 2]
 *          └─ Dividir en [2, 2, 1] y [1, 1, 2, 2]
 * 
 * Nivel 1 - Izquierda: [2, 2, 1]
 *          └─ Dividir en [2] y [2, 1]
 *             - [2] retorna 2
 *             - [2, 1] se divide en [2] y [1]
 *               * [2] retorna 2
 *               * [1] retorna 1
 *               * Contar: 2 aparece 1 vez, 1 aparece 1 vez → ninguno es mayoría → retorna -1
 *             - Candidatos: 2 y -1
 *             - Contar en [2, 2, 1]: 2 aparece 2 veces (> 3/2=1.5) → retorna 2
 * 
 * Nivel 1 - Derecha: [1, 1, 2, 2]
 *          └─ Dividir en [1, 1] y [2, 2]
 *             - [1, 1] retorna 1
 *             - [2, 2] retorna 2
 *             - Candidatos: 1 y 2
 *             - Contar en [1, 1, 2, 2]: 1 aparece 2 veces (= 4/2, NO > 2) → retorna -1
 * 
 * Nivel 0 - Combinar:
 *          - Candidatos: 2 (izquierda) y -1 (derecha)
 *          - Contar en [2, 2, 1, 1, 1, 2, 2]:
 *            * 2 aparece 4 veces (> 7/2=3.5) → retorna 2
 * 
 * Resultado: 2 ✓
 */

public class MajorityElement {
    
    /**
     * Encuentra el elemento mayoritario usando Divide y Vencerás
     * @param arr Arreglo de entrada
     * @return El elemento mayoritario o -1 si no existe
     */
    public static int findMajorityElement(int[] arr) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        return majorityElementRec(arr, 0, arr.length - 1);
    }
    
    /**
     * Función recursiva que implementa divide y vencerás
     * @param arr Arreglo original
     * @param left Índice izquierdo del subarreglo
     * @param right Índice derecho del subarreglo
     * @return Elemento mayoritario en el rango [left, right] o -1
     */
    private static int majorityElementRec(int[] arr, int left, int right) {
        // Caso base: un solo elemento es siempre mayoritario en sí mismo
        if (left == right) {
            return arr[left];
        }
        
        // DIVIDIR: Partir el arreglo en dos mitades
        int mid = left + (right - left) / 2;
        
        // CONQUISTAR: Encontrar mayoría en cada mitad
        int leftMajority = majorityElementRec(arr, left, mid);
        int rightMajority = majorityElementRec(arr, mid + 1, right);
        
        // Si ambas mitades tienen el mismo elemento mayoritario
        if (leftMajority == rightMajority) {
            return leftMajority;
        }
        
        // COMBINAR: Contar ocurrencias de ambos candidatos en el rango completo
        int leftCount = countInRange(arr, leftMajority, left, right);
        int rightCount = countInRange(arr, rightMajority, left, right);
        
        // Verificar si alguno es mayoritario (más de la mitad)
        int rangeSize = right - left + 1;
        if (leftCount > rangeSize / 2) {
            return leftMajority;
        }
        if (rightCount > rangeSize / 2) {
            return rightMajority;
        }
        
        // Ninguno es mayoritario en este rango
        return -1;
    }
    
    /**
     * Cuenta las ocurrencias de un elemento en un rango específico
     * @param arr Arreglo
     * @param element Elemento a contar
     * @param left Índice inicial
     * @param right Índice final
     * @return Número de ocurrencias
     */
    private static int countInRange(int[] arr, int element, int left, int right) {
        int count = 0;
        for (int i = left; i <= right; i++) {
            if (arr[i] == element) {
                count++;
            }
        }
        return count;
    }
    
    /**
     * Imprime el arreglo de forma visual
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
     * Método principal para pruebas
     */
    public static void main(String[] args) {
        System.out.println("=".repeat(70));
        System.out.println("MAJORITY ELEMENT - DIVIDE Y VENCERÁS");
        System.out.println("=".repeat(70));
        System.out.println();
        
        // Caso de prueba 1: Ejemplo dado
        System.out.println("CASO DE PRUEBA 1:");
        int[] arr1 = {2, 2, 1, 1, 1, 2, 2};
        System.out.print("Arreglo: ");
        printArray(arr1);
        int result1 = findMajorityElement(arr1);
        System.out.println("Elemento mayoritario: " + result1);
        System.out.println("Esperado: 2");
        System.out.println("Resultado: " + (result1 == 2 ? "✓ CORRECTO" : "✗ INCORRECTO"));
        System.out.println();
        
        System.out.println("=".repeat(70));
        System.out.println("ANÁLISIS DE COMPLEJIDAD");
        System.out.println("=".repeat(70));
        System.out.println("Complejidad Temporal: O(n log n)");
        System.out.println("  - Dividimos el problema en 2 mitades: log n niveles de recursión");
        System.out.println("  - En cada nivel contamos elementos: O(n) operaciones");
        System.out.println("  - Total: O(n) × O(log n) = O(n log n)");
        System.out.println();
        System.out.println("Complejidad Espacial: O(log n)");
        System.out.println("  - Pila de recursión: log n llamadas en profundidad");
        System.out.println("  - Variables locales constantes en cada llamada");
        System.out.println("  - No se usan estructuras adicionales proporcionales a n");
        System.out.println("=".repeat(70));
    }
}
