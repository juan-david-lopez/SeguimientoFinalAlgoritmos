/**
 * PROBLEMA DEL CAMINO MÍNIMO - PROGRAMACIÓN DINÁMICA
 * 
 * DESCRIPCIÓN:
 * Tenemos una matriz de tamaño m × n, donde cada celda matriz[i][j]
 * representa un costo (por ejemplo, la energía necesaria para moverse por ese punto).
 * 
 * OBJETIVO:
 * Encontrar el costo mínimo total para ir desde la celda superior izquierda (0,0)
 * hasta la celda inferior derecha (m-1, n-1) solo moviéndose hacia la DERECHA o hacia ABAJO.
 * 
 * FÓRMULA DE RECURRENCIA:
 * dp[i][j] = matriz[i][j] + min(dp[i-1][j], dp[i][j-1])
 * 
 * Donde:
 * - dp[i][j] = costo mínimo para llegar a la celda (i,j)
 * - dp[i-1][j] = costo desde arriba
 * - dp[i][j-1] = costo desde la izquierda
 * 
 * ============================================================================
 * SOLUCIÓN ESTÁNDAR: O(m × n) espacio
 * ============================================================================
 * Usa una tabla dp[m][n] completa para almacenar todos los costos mínimos.
 * 
 * COMPLEJIDAD:
 * - TEMPORAL: O(m × n) - visitar cada celda una vez
 * - ESPACIAL: O(m × n) - tabla completa
 * 
 * ============================================================================
 * SOLUCIÓN OPTIMIZADA: O(n) espacio ✓ REQUERIDA
 * ============================================================================
 * OBSERVACIÓN CLAVE:
 * Para calcular dp[i][j], solo necesitamos:
 * - La fila actual (dp[i])
 * - La celda anterior en la misma fila (dp[i][j-1])
 * - La celda de arriba (dp[i-1][j])
 * 
 * OPTIMIZACIÓN:
 * En lugar de guardar toda la matriz m×n, solo guardamos:
 * - Un arreglo de tamaño n (la fila actual)
 * - Reutilizamos el mismo arreglo actualizándolo fila por fila
 * 
 * COMPLEJIDAD:
 * - TEMPORAL: O(m × n) - sin cambios
 * - ESPACIAL: O(n) - solo una fila ✓
 * 
 * ============================================================================
 * PRUEBA DE ESCRITORIO
 * ============================================================================
 * Matriz de entrada:
 * [1, 3, 1]
 * [1, 5, 1]
 * [4, 2, 1]
 * 
 * Proceso de llenado (solución estándar):
 * 
 * Paso 1: Inicializar primera celda
 * dp[0][0] = 1
 * 
 * Paso 2: Primera fila (solo puede venir de la izquierda)
 * dp[0][1] = 1 + 3 = 4
 * dp[0][2] = 4 + 1 = 5
 * 
 * Resultado parcial:
 * [1, 4, 5]
 * [?, ?, ?]
 * [?, ?, ?]
 * 
 * Paso 3: Primera columna (solo puede venir de arriba)
 * dp[1][0] = 1 + 1 = 2
 * dp[2][0] = 2 + 4 = 6
 * 
 * Resultado parcial:
 * [1, 4, 5]
 * [2, ?, ?]
 * [6, ?, ?]
 * 
 * Paso 4: Resto de celdas (mínimo de arriba o izquierda)
 * dp[1][1] = 5 + min(4, 2) = 5 + 2 = 7
 * dp[1][2] = 1 + min(5, 7) = 1 + 5 = 6
 * dp[2][1] = 2 + min(6, 7) = 2 + 6 = 8
 * dp[2][2] = 1 + min(6, 8) = 1 + 6 = 7
 * 
 * Tabla DP completa:
 * [1, 4, 5]
 * [2, 7, 6]
 * [6, 8, 7]
 * 
 * Camino mínimo: 1 → 3 → 1 → 1 → 1 = 7 ✓
 * Ruta: (0,0) → (0,1) → (0,2) → (1,2) → (2,2)
 * 
 * ============================================================================
 * OPTIMIZACIÓN ESPACIAL - Paso a paso
 * ============================================================================
 * En lugar de matriz completa, usamos arreglo dp[] de tamaño 3:
 * 
 * Inicialmente: dp = [1, 4, 5] (primera fila)
 * 
 * Procesando fila 1 [1, 5, 1]:
 * - dp[0] = 1 + 2 = 2 (viene de arriba: dp[0]=1)
 * - dp[1] = 5 + min(dp[1]=4, dp[0]=2) = 5 + 2 = 7
 * - dp[2] = 1 + min(dp[2]=5, dp[1]=7) = 1 + 5 = 6
 * Resultado: dp = [2, 7, 6]
 * 
 * Procesando fila 2 [4, 2, 1]:
 * - dp[0] = 4 + 2 = 6 (viene de arriba: dp[0]=2)
 * - dp[1] = 2 + min(dp[1]=7, dp[0]=6) = 2 + 6 = 8
 * - dp[2] = 1 + min(dp[2]=6, dp[1]=8) = 1 + 6 = 7
 * Resultado: dp = [6, 8, 7]
 * 
 * Respuesta: dp[n-1] = 7 ✓
 */

import java.util.*;

public class CaminoMinimo {
    
    /**
     * Solución estándar con O(m × n) espacio
     * Usa tabla DP completa
     */
    public static int[][] caminoMinimoEstandar(int[][] matriz) {
        int m = matriz.length;
        int n = matriz[0].length;
        
        int[][] dp = new int[m][n];
        
        // Inicializar primera celda
        dp[0][0] = matriz[0][0];
        
        // Llenar primera fila (solo puede venir de la izquierda)
        for (int j = 1; j < n; j++) {
            dp[0][j] = dp[0][j - 1] + matriz[0][j];
        }
        
        // Llenar primera columna (solo puede venir de arriba)
        for (int i = 1; i < m; i++) {
            dp[i][0] = dp[i - 1][0] + matriz[i][0];
        }
        
        // Llenar el resto de la tabla
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[i][j] = matriz[i][j] + Math.min(dp[i - 1][j], dp[i][j - 1]);
            }
        }
        
        return dp;
    }
    
    /**
     * Solución optimizada con O(n) espacio ✓
     * Solo usa un arreglo de tamaño n
     */
    public static int caminoMinimoOptimizado(int[][] matriz) {
        int m = matriz.length;
        int n = matriz[0].length;
        
        // Solo necesitamos un arreglo de tamaño n
        int[] dp = new int[n];
        
        // Inicializar primera fila
        dp[0] = matriz[0][0];
        for (int j = 1; j < n; j++) {
            dp[j] = dp[j - 1] + matriz[0][j];
        }
        
        // Procesar resto de filas
        for (int i = 1; i < m; i++) {
            // Primera columna solo puede venir de arriba
            dp[0] = dp[0] + matriz[i][0];
            
            // Resto de columnas: mínimo de arriba o izquierda
            for (int j = 1; j < n; j++) {
                // dp[j] ya contiene el valor de arriba (fila anterior)
                // dp[j-1] contiene el valor de la izquierda (ya actualizado en esta fila)
                dp[j] = matriz[i][j] + Math.min(dp[j], dp[j - 1]);
            }
        }
        
        return dp[n - 1];
    }
    
    /**
     * Reconstruir el camino mínimo
     */
    public static List<String> reconstruirCamino(int[][] matriz, int[][] dp) {
        List<String> camino = new ArrayList<>();
        int m = matriz.length;
        int n = matriz[0].length;
        
        int i = m - 1;
        int j = n - 1;
        
        // Lista para almacenar coordenadas en orden inverso
        Stack<String> pila = new Stack<>();
        
        // Reconstruir desde el final hasta el inicio
        while (i > 0 || j > 0) {
            pila.push("(" + i + "," + j + ")");
            
            if (i == 0) {
                // Solo podemos ir a la izquierda
                j--;
            } else if (j == 0) {
                // Solo podemos ir arriba
                i--;
            } else {
                // Elegir el camino de menor costo
                if (dp[i - 1][j] < dp[i][j - 1]) {
                    i--;
                } else {
                    j--;
                }
            }
        }
        
        pila.push("(0,0)");
        
        // Invertir para obtener orden correcto
        while (!pila.isEmpty()) {
            camino.add(pila.pop());
        }
        
        return camino;
    }
    
    /**
     * Obtener valores del camino
     */
    public static List<Integer> obtenerValoresCamino(int[][] matriz, List<String> camino) {
        List<Integer> valores = new ArrayList<>();
        
        for (String coord : camino) {
            // Parsear coordenadas (i,j)
            String[] partes = coord.replace("(", "").replace(")", "").split(",");
            int i = Integer.parseInt(partes[0]);
            int j = Integer.parseInt(partes[1]);
            valores.add(matriz[i][j]);
        }
        
        return valores;
    }
    
    /**
     * Imprime la matriz de forma visual
     */
    public static void imprimirMatriz(int[][] matriz, String titulo) {
        System.out.println("\n" + titulo);
        for (int i = 0; i < matriz.length; i++) {
            System.out.print("[");
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.printf("%2d", matriz[i][j]);
                if (j < matriz[i].length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");
        }
    }
    
    /**
     * Imprime el camino de forma visual en la matriz
     */
    public static void imprimirMatrizConCamino(int[][] matriz, List<String> camino) {
        System.out.println("\nMatriz con el camino marcado (*):");
        
        // Crear conjunto de coordenadas del camino
        Set<String> caminoSet = new HashSet<>(camino);
        
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                String coord = "(" + i + "," + j + ")";
                if (caminoSet.contains(coord)) {
                    System.out.printf("[%2d*]", matriz[i][j]);
                } else {
                    System.out.printf(" %2d  ", matriz[i][j]);
                }
            }
            System.out.println();
        }
    }
    
    /**
     * Método principal
     */
    public static void main(String[] args) {
        System.out.println("=".repeat(70));
        System.out.println("PROBLEMA DEL CAMINO MÍNIMO - PROGRAMACIÓN DINÁMICA");
        System.out.println("=".repeat(70));
        
        // Matriz del ejemplo
        int[][] matriz = {
            {1, 3, 1},
            {1, 5, 1},
            {4, 2, 1}
        };
        
        System.out.println("\nPROBLEMA:");
        System.out.println("Encontrar el costo mínimo para ir desde (0,0) hasta (" + 
                          (matriz.length-1) + "," + (matriz[0].length-1) + ")");
        System.out.println("Solo se puede mover hacia la DERECHA o hacia ABAJO");
        
        imprimirMatriz(matriz, "Matriz de costos:");
        
        // ====================================================================
        // SOLUCIÓN ESTÁNDAR: O(m × n) espacio
        // ====================================================================
        System.out.println("\n" + "=".repeat(70));
        System.out.println("SOLUCIÓN ESTÁNDAR - O(m × n) espacio");
        System.out.println("=".repeat(70));
        
        long inicioEstandar = System.nanoTime();
        int[][] dp = caminoMinimoEstandar(matriz);
        long finEstandar = System.nanoTime();
        
        int costoMinEstandar = dp[matriz.length - 1][matriz[0].length - 1];
        
        imprimirMatriz(dp, "Tabla DP completa:");
        
        List<String> camino = reconstruirCamino(matriz, dp);
        List<Integer> valores = obtenerValoresCamino(matriz, camino);
        
        System.out.println("\nCosto mínimo: " + costoMinEstandar);
        System.out.println("Camino: " + camino);
        System.out.println("Valores: " + valores);
        System.out.println("Suma: " + valores.stream().mapToInt(Integer::intValue).sum());
        System.out.println("Tiempo de ejecución: " + (finEstandar - inicioEstandar) / 1000 + " microsegundos");
        
        imprimirMatrizConCamino(matriz, camino);
        
        // ====================================================================
        // SOLUCIÓN OPTIMIZADA: O(n) espacio ✓
        // ====================================================================
        System.out.println("\n" + "=".repeat(70));
        System.out.println("SOLUCIÓN OPTIMIZADA - O(n) espacio ✓");
        System.out.println("=".repeat(70));
        
        long inicioOptimizado = System.nanoTime();
        int costoMinOptimizado = caminoMinimoOptimizado(matriz);
        long finOptimizado = System.nanoTime();
        
        System.out.println("\nCosto mínimo: " + costoMinOptimizado);
        System.out.println("Tiempo de ejecución: " + (finOptimizado - inicioOptimizado) / 1000 + " microsegundos");
        
        System.out.println("\n✓ Ambas soluciones encuentran el mismo costo mínimo: " + costoMinEstandar);
        System.out.println("✓ La solución optimizada usa solo O(n) = O(" + matriz[0].length + ") espacio");
        System.out.println("✓ En lugar de O(m×n) = O(" + (matriz.length * matriz[0].length) + ") espacio");
        
        // ====================================================================
        // COMPARACIÓN
        // ====================================================================
        System.out.println("\n" + "=".repeat(70));
        System.out.println("COMPARACIÓN DE ENFOQUES");
        System.out.println("=".repeat(70));
        
        System.out.println("\n┌─────────────────────┬─────────────────┬─────────────────┐");
        System.out.println("│ Característica      │   Estándar      │   Optimizada    │");
        System.out.println("├─────────────────────┼─────────────────┼─────────────────┤");
        System.out.println("│ Complejidad Tiempo  │ O(m × n)        │ O(m × n)        │");
        System.out.println("│ Complejidad Espacio │ O(m × n)        │ O(n) ✓          │");
        System.out.println("│ Tabla completa      │ Sí              │ No              │");
        System.out.println("│ Reconstruir camino  │ Fácil           │ Difícil*        │");
        System.out.println("│ Espacio usado       │ " + String.format("%-15s", (matriz.length * matriz[0].length) + " celdas") + " │ " + String.format("%-15s", matriz[0].length + " celdas") + " │");
        System.out.println("│ Mejor para          │ Análisis        │ Producción      │");
        System.out.println("└─────────────────────┴─────────────────┴─────────────────┘");
        
        System.out.println("\n* Para reconstruir el camino en O(n) espacio, necesitarías");
        System.out.println("  guardar las decisiones durante el proceso.");
        
        // ====================================================================
        // ANÁLISIS DE COMPLEJIDAD
        // ====================================================================
        System.out.println("\n" + "=".repeat(70));
        System.out.println("ANÁLISIS DE COMPLEJIDAD");
        System.out.println("=".repeat(70));
        
        int m = matriz.length;
        int n = matriz[0].length;
        
        System.out.println("\nSOLUCIÓN ESTÁNDAR:");
        System.out.println("  Complejidad Temporal: O(m × n)");
        System.out.println("    - Visitamos cada celda una vez: " + m + " × " + n + " = " + (m*n) + " operaciones");
        System.out.println("  Complejidad Espacial: O(m × n)");
        System.out.println("    - Tabla DP completa: " + m + " × " + n + " = " + (m*n) + " enteros");
        System.out.println("    - Memoria: ~" + (m*n*4) + " bytes");
        
        System.out.println("\nSOLUCIÓN OPTIMIZADA:");
        System.out.println("  Complejidad Temporal: O(m × n)");
        System.out.println("    - Visitamos cada celda una vez: " + m + " × " + n + " = " + (m*n) + " operaciones");
        System.out.println("  Complejidad Espacial: O(n) ✓");
        System.out.println("    - Solo un arreglo: " + n + " enteros");
        System.out.println("    - Memoria: ~" + (n*4) + " bytes");
        System.out.println("    - Ahorro: " + String.format("%.1f", (1 - (double)n/(m*n)) * 100) + "% menos espacio");
        
        System.out.println("\n💡 VENTAJA DE O(n):");
        System.out.println("  Para una matriz 1000×1000:");
        System.out.println("  - O(m×n): 1,000,000 enteros ≈ 4 MB");
        System.out.println("  - O(n):       1,000 enteros ≈ 4 KB");
        System.out.println("  - Ahorro: 99.9% menos memoria");
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("APLICACIONES PRÁCTICAS");
        System.out.println("=".repeat(70));
        System.out.println("Este algoritmo se usa en:");
        System.out.println("  • Navegación GPS (encontrar ruta más corta)");
        System.out.println("  • Videojuegos (pathfinding con costos)");
        System.out.println("  • Robótica (planificación de movimientos)");
        System.out.println("  • Logística (optimizar rutas de entrega)");
        System.out.println("  • Procesamiento de imágenes (seam carving)");
        System.out.println("=".repeat(70));
    }
}
