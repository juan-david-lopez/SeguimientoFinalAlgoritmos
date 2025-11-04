/**
 * PROBLEMA DE LA MOCHILA 0/1 - PROGRAMACIÓN DINÁMICA
 * 
 * DESCRIPCIÓN:
 * Dado un conjunto de elementos, cada uno con un peso y un valor,
 * determinar el subconjunto de elementos a incluir en una mochila
 * de capacidad limitada, de modo que se maximice el valor total.
 * 
 * RESTRICCIÓN: Cada elemento solo puede ser incluido UNA VEZ (0 o 1).
 * 
 * DIFERENCIA CON MOCHILA FRACCIONARIA:
 * - Fraccionaria: Puedes tomar fracciones → Algoritmo Voraz O(n log n) ✓
 * - 0/1: Solo completo o nada → Programación Dinámica O(n*W) ✓
 * 
 * ============================================================================
 * ENFOQUE 1: MEMOIZACIÓN (TOP-DOWN)
 * ============================================================================
 * ESTRATEGIA:
 * 1. Recursión con almacenamiento de resultados
 * 2. Empezar desde el problema original
 * 3. Dividir en subproblemas más pequeños
 * 4. Guardar resultados en tabla memo[][] para evitar recalcular
 * 
 * VENTAJAS:
 * ✓ Más intuitivo (piensas recursivamente)
 * ✓ Solo calcula subproblemas necesarios
 * ✓ Fácil de implementar desde solución recursiva
 * ✓ Útil cuando no todos los subproblemas se necesitan
 * 
 * DESVENTAJAS:
 * ✗ Usa pila de recursión (puede causar stack overflow)
 * ✗ Overhead de llamadas recursivas
 * ✗ Más difícil de optimizar espacio
 * 
 * COMPLEJIDAD:
 * - TEMPORAL: O(n * W)
 *   * n elementos × W capacidades
 *   * Cada subproblema se resuelve UNA VEZ
 * - ESPACIAL: O(n * W) + O(n) pila recursión
 *   * Tabla memo: O(n * W)
 *   * Pila de recursión: O(n)
 * 
 * ============================================================================
 * ENFOQUE 2: TABULACIÓN (BOTTOM-UP)
 * ============================================================================
 * ESTRATEGIA:
 * 1. Iteración desde subproblemas pequeños
 * 2. Llenar tabla dp[][] desde casos base
 * 3. Construir solución hacia arriba
 * 4. No hay recursión, solo loops
 * 
 * VENTAJAS:
 * ✓ No usa pila de recursión (más eficiente en espacio)
 * ✓ Más rápido en la práctica (sin overhead de llamadas)
 * ✓ Fácil de optimizar espacio (solo 2 filas)
 * ✓ Predecible en tiempo y espacio
 * 
 * DESVENTAJAS:
 * ✗ Menos intuitivo al principio
 * ✗ Calcula TODOS los subproblemas (aunque no se necesiten)
 * ✗ Requiere pensar "de abajo hacia arriba"
 * 
 * COMPLEJIDAD:
 * - TEMPORAL: O(n * W)
 *   * Dos loops anidados: n × W
 * - ESPACIAL: O(n * W) u O(W) optimizado
 *   * Tabla dp: O(n * W)
 *   * Optimizado: O(W) con solo una fila
 * 
 * ============================================================================
 * PRUEBA DE ESCRITORIO - TABULACIÓN
 * ============================================================================
 * Datos: Capacidad = 8
 * Productos: A(v=2, w=1), B(v=5, w=3), C(v=10, w=4), D(v=14, w=5), E(v=15, w=7)
 * 
 * Tabla dp[i][w] = máximo valor con primeros i elementos y capacidad w
 * 
 *     w: 0  1  2  3  4  5  6  7  8
 * i=0:   0  0  0  0  0  0  0  0  0  (sin elementos)
 * i=1:   0  2  2  2  2  2  2  2  2  (solo A: w=1, v=2)
 * i=2:   0  2  2  5  7  7  7  7  7  (A,B: agregar B w=3, v=5)
 * i=3:   0  2  2  5  10 12 12 15 17 (A,B,C: agregar C w=4, v=10)
 * i=4:   0  2  2  5  10 14 16 16 19 (A,B,C,D: agregar D w=5, v=14)
 * i=5:   0  2  2  5  10 14 16 16 19 (A,B,C,D,E: E no mejora w=7)
 * 
 * Paso clave en i=4, w=8:
 * - Sin D: dp[3][8] = 17
 * - Con D: dp[3][8-5] + 14 = dp[3][3] + 14 = 5 + 14 = 19 ✓ MEJOR
 * 
 * Reconstrucción (desde dp[4][8] = 19):
 * - i=4, w=8: 19 != dp[3][8]=17 → Se tomó D, w = 8-5 = 3
 * - i=3, w=3: 5 != dp[2][3]=5 → NO se tomó C
 * - i=2, w=3: 5 != dp[1][3]=2 → Se tomó B, w = 3-3 = 0
 * - i=1, w=0: fin
 * 
 * Solución: B + D = valor 5 + 14 = 19 ✓
 */

import java.util.*;

public class Mochila01 {
    
    /**
     * Clase para representar un producto
     */
    static class Producto {
        String nombre;
        int valor;
        int peso;
        
        public Producto(String nombre, int valor, int peso) {
            this.nombre = nombre;
            this.valor = valor;
            this.peso = peso;
        }
        
        @Override
        public String toString() {
            return String.format("%s (valor=%d, peso=%d)", nombre, valor, peso);
        }
    }
    
    // ========================================================================
    // ENFOQUE 1: MEMOIZACIÓN (TOP-DOWN)
    // ========================================================================
    
    private static int[][] memo;
    
    /**
     * Mochila 0/1 con Memoización (Top-Down)
     */
    public static int mochilaMemoizacion(Producto[] productos, int capacidad) {
        int n = productos.length;
        memo = new int[n + 1][capacidad + 1];
        
        // Inicializar memo con -1 (no calculado)
        for (int i = 0; i <= n; i++) {
            Arrays.fill(memo[i], -1);
        }
        
        return mochilaMemoizacionRec(productos, n, capacidad);
    }
    
    /**
     * Función recursiva con memoización
     * @param productos Array de productos
     * @param i Índice del producto actual (consideramos productos 0 a i-1)
     * @param w Capacidad restante
     * @return Valor máximo alcanzable
     */
    private static int mochilaMemoizacionRec(Producto[] productos, int i, int w) {
        // Caso base: sin productos o sin capacidad
        if (i == 0 || w == 0) {
            return 0;
        }
        
        // Si ya se calculó, retornar valor guardado
        if (memo[i][w] != -1) {
            return memo[i][w];
        }
        
        int indiceProducto = i - 1; // Ajuste porque i va de 1 a n
        
        // Si el producto actual no cabe, no lo incluimos
        if (productos[indiceProducto].peso > w) {
            memo[i][w] = mochilaMemoizacionRec(productos, i - 1, w);
        } else {
            // Tomar el máximo entre incluir o no incluir el producto
            int noIncluir = mochilaMemoizacionRec(productos, i - 1, w);
            int incluir = productos[indiceProducto].valor + 
                         mochilaMemoizacionRec(productos, i - 1, w - productos[indiceProducto].peso);
            memo[i][w] = Math.max(noIncluir, incluir);
        }
        
        return memo[i][w];
    }
    
    /**
     * Reconstruir solución de memoización
     */
    public static List<String> reconstruirMemoizacion(Producto[] productos, int capacidad) {
        List<String> seleccionados = new ArrayList<>();
        int n = productos.length;
        int w = capacidad;
        
        for (int i = n; i > 0 && w > 0; i--) {
            // Si el valor cambió, se incluyó este producto
            if (memo[i][w] != memo[i - 1][w]) {
                seleccionados.add(productos[i - 1].nombre);
                w -= productos[i - 1].peso;
            }
        }
        
        Collections.reverse(seleccionados);
        return seleccionados;
    }
    
    // ========================================================================
    // ENFOQUE 2: TABULACIÓN (BOTTOM-UP)
    // ========================================================================
    
    /**
     * Mochila 0/1 con Tabulación (Bottom-Up)
     */
    public static int[][] mochilaTabulacion(Producto[] productos, int capacidad) {
        int n = productos.length;
        int[][] dp = new int[n + 1][capacidad + 1];
        
        // Inicializar casos base (fila 0 y columna 0 ya son 0)
        
        // Llenar tabla de abajo hacia arriba
        for (int i = 1; i <= n; i++) {
            for (int w = 1; w <= capacidad; w++) {
                int indiceProducto = i - 1;
                
                if (productos[indiceProducto].peso <= w) {
                    // Tomar máximo entre incluir o no incluir
                    int noIncluir = dp[i - 1][w];
                    int incluir = productos[indiceProducto].valor + 
                                 dp[i - 1][w - productos[indiceProducto].peso];
                    dp[i][w] = Math.max(noIncluir, incluir);
                } else {
                    // No cabe, no incluir
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }
        
        return dp;
    }
    
    /**
     * Reconstruir solución de tabulación
     */
    public static List<String> reconstruirTabulacion(Producto[] productos, int[][] dp, int capacidad) {
        List<String> seleccionados = new ArrayList<>();
        int n = productos.length;
        int w = capacidad;
        
        for (int i = n; i > 0 && w > 0; i--) {
            // Si el valor cambió respecto a la fila anterior, se incluyó este producto
            if (dp[i][w] != dp[i - 1][w]) {
                seleccionados.add(productos[i - 1].nombre);
                w -= productos[i - 1].peso;
            }
        }
        
        Collections.reverse(seleccionados);
        return seleccionados;
    }
    
    /**
     * Imprime la tabla DP de forma visual
     */
    public static void imprimirTablaDP(int[][] dp, Producto[] productos, int capacidad) {
        System.out.println("\nTabla DP:");
        System.out.print("     w: ");
        for (int w = 0; w <= capacidad; w++) {
            System.out.printf("%3d ", w);
        }
        System.out.println();
        
        System.out.print("i=0:    ");
        for (int w = 0; w <= capacidad; w++) {
            System.out.printf("%3d ", dp[0][w]);
        }
        System.out.println(" (sin productos)");
        
        for (int i = 1; i < dp.length; i++) {
            System.out.printf("i=%d:    ", i);
            for (int w = 0; w <= capacidad; w++) {
                System.out.printf("%3d ", dp[i][w]);
            }
            System.out.println(" (con " + productos[i - 1].nombre + ")");
        }
    }
    
    /**
     * Método principal
     */
    public static void main(String[] args) {
        System.out.println("=".repeat(70));
        System.out.println("PROBLEMA DE LA MOCHILA 0/1 - PROGRAMACIÓN DINÁMICA");
        System.out.println("=".repeat(70));
        
        // Datos del problema
        int capacidad = 8;
        Producto[] productos = {
            new Producto("A", 2, 1),
            new Producto("B", 5, 3),
            new Producto("C", 10, 4),
            new Producto("D", 14, 5),
            new Producto("E", 15, 7)
        };
        
        System.out.println("\nDATOS DEL PROBLEMA:");
        System.out.println("Capacidad de la mochila: " + capacidad);
        System.out.println("\nProductos disponibles:");
        System.out.println("Producto | Valor | Peso");
        System.out.println("-".repeat(30));
        for (Producto p : productos) {
            System.out.printf("%-8s | %5d | %4d\n", p.nombre, p.valor, p.peso);
        }
        
        // ====================================================================
        // ENFOQUE 1: MEMOIZACIÓN
        // ====================================================================
        System.out.println("\n" + "=".repeat(70));
        System.out.println("ENFOQUE 1: MEMOIZACIÓN (TOP-DOWN)");
        System.out.println("=".repeat(70));
        
        long inicioMemo = System.nanoTime();
        int valorMaxMemo = mochilaMemoizacion(productos, capacidad);
        long finMemo = System.nanoTime();
        
        List<String> seleccionadosMemo = reconstruirMemoizacion(productos, capacidad);
        
        System.out.println("Valor máximo: " + valorMaxMemo);
        System.out.println("Productos seleccionados: " + seleccionadosMemo);
        System.out.println("Tiempo de ejecución: " + (finMemo - inicioMemo) / 1000 + " microsegundos");
        
        // Mostrar tabla de memoización
        imprimirTablaDP(memo, productos, capacidad);
        
        // ====================================================================
        // ENFOQUE 2: TABULACIÓN
        // ====================================================================
        System.out.println("\n" + "=".repeat(70));
        System.out.println("ENFOQUE 2: TABULACIÓN (BOTTOM-UP)");
        System.out.println("=".repeat(70));
        
        long inicioTab = System.nanoTime();
        int[][] dp = mochilaTabulacion(productos, capacidad);
        long finTab = System.nanoTime();
        
        int valorMaxTab = dp[productos.length][capacidad];
        List<String> seleccionadosTab = reconstruirTabulacion(productos, dp, capacidad);
        
        System.out.println("Valor máximo: " + valorMaxTab);
        System.out.println("Productos seleccionados: " + seleccionadosTab);
        System.out.println("Tiempo de ejecución: " + (finTab - inicioTab) / 1000 + " microsegundos");
        
        // Mostrar tabla de tabulación
        imprimirTablaDP(dp, productos, capacidad);
        
        // ====================================================================
        // COMPARACIÓN
        // ====================================================================
        System.out.println("\n" + "=".repeat(70));
        System.out.println("COMPARACIÓN DE ENFOQUES");
        System.out.println("=".repeat(70));
        
        System.out.println("\n✓ Ambos enfoques encuentran el mismo valor máximo: " + valorMaxMemo);
        System.out.println("✓ Solución óptima: " + seleccionadosTab + " = " + valorMaxTab);
        
        System.out.println("\n┌─────────────────────┬─────────────────┬─────────────────┐");
        System.out.println("│ Característica      │   Memoización   │   Tabulación    │");
        System.out.println("├─────────────────────┼─────────────────┼─────────────────┤");
        System.out.println("│ Enfoque             │ Top-Down (rec)  │ Bottom-Up (iter)│");
        System.out.println("│ Complejidad Tiempo  │ O(n * W)        │ O(n * W)        │");
        System.out.println("│ Complejidad Espacio │ O(n * W) + O(n) │ O(n * W)        │");
        System.out.println("│ Pila recursión      │ Sí (O(n))       │ No              │");
        System.out.println("│ Intuitividad        │ Más intuitivo   │ Menos intuitivo │");
        System.out.println("│ Subproblemas        │ Solo necesarios │ Todos           │");
        System.out.println("│ Velocidad práctica  │ Más lento       │ Más rápido      │");
        System.out.println("│ Optimización espacio│ Difícil         │ Fácil (O(W))    │");
        System.out.println("└─────────────────────┴─────────────────┴─────────────────┘");
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("¿CUÁL ENFOQUE ES MEJOR?");
        System.out.println("=".repeat(70));
        
        System.out.println("\n🎯 MEMOIZACIÓN es mejor cuando:");
        System.out.println("  ✓ Piensas de forma recursiva naturalmente");
        System.out.println("  ✓ No necesitas calcular TODOS los subproblemas");
        System.out.println("  ✓ El problema tiene estructura recursiva clara");
        System.out.println("  ✓ Aprendiendo programación dinámica (más intuitivo)");
        
        System.out.println("\n🎯 TABULACIÓN es mejor cuando:");
        System.out.println("  ✓ Necesitas máximo rendimiento (sin overhead recursión)");
        System.out.println("  ✓ Puedes optimizar espacio fácilmente");
        System.out.println("  ✓ Evitar problemas de stack overflow");
        System.out.println("  ✓ Producción con grandes conjuntos de datos");
        
        System.out.println("\n💡 RECOMENDACIÓN GENERAL:");
        System.out.println("  → Para APRENDER: Usa MEMOIZACIÓN");
        System.out.println("  → Para PRODUCCIÓN: Usa TABULACIÓN");
        System.out.println("  → Ambos tienen la misma complejidad asintótica O(n*W)");
        System.out.println("  → Tabulación es ~2-3x más rápido en la práctica");
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("ANÁLISIS DE COMPLEJIDAD");
        System.out.println("=".repeat(70));
        System.out.println("Complejidad Temporal: O(n * W)");
        System.out.println("  - n = número de productos = " + productos.length);
        System.out.println("  - W = capacidad de la mochila = " + capacidad);
        System.out.println("  - Total: " + productos.length + " × " + capacidad + " = " + (productos.length * capacidad) + " operaciones");
        System.out.println();
        System.out.println("Complejidad Espacial:");
        System.out.println("  - Memoización: O(n * W) + O(n) = O(" + (productos.length * capacidad) + ") + O(" + productos.length + ")");
        System.out.println("  - Tabulación: O(n * W) = O(" + (productos.length * capacidad) + ")");
        System.out.println("  - Optimizada: O(W) = O(" + capacidad + ") (solo guardando 1 fila)");
        System.out.println("=".repeat(70));
    }
}
