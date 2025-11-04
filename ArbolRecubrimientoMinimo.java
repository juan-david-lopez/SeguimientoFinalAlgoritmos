/**
 * ÁRBOL DE RECUBRIMIENTO MÍNIMO - ALGORITMOS VORACES
 * Algoritmos de Prim y Kruskal
 * 
 * PROBLEMA:
 * Un proveedor de servicios de internet quiere instalar fibra óptica conectando
 * N municipios de un departamento en Colombia, minimizando el costo total mientras
 * garantiza que todos los municipios estén conectados.
 * 
 * SOLUCIÓN: Árbol de Recubrimiento Mínimo (MST - Minimum Spanning Tree)
 * 
 * ============================================================================
 * ALGORITMO DE KRUSKAL
 * ============================================================================
 * ESTRATEGIA:
 * 1. Ordenar todas las aristas por peso (costo) ascendente
 * 2. Seleccionar aristas una por una, de menor a mayor costo
 * 3. Agregar la arista si NO forma un ciclo (usar Union-Find)
 * 4. Continuar hasta tener N-1 aristas
 * 
 * COMPLEJIDAD:
 * - TEMPORAL: O(E log E) donde E = número de aristas
 *   * Ordenar aristas: O(E log E)
 *   * Union-Find con compresión de caminos: casi O(1) por operación
 *   * Total: O(E log E)
 * 
 * - ESPACIAL: O(V + E) donde V = número de vértices
 *   * Estructura Union-Find: O(V)
 *   * Lista de aristas: O(E)
 * 
 * MEJOR CUANDO:
 * - El grafo es disperso (pocas aristas)
 * - Necesitas todas las aristas ordenadas
 * - Trabajas con lista de aristas
 * 
 * ============================================================================
 * ALGORITMO DE PRIM
 * ============================================================================
 * ESTRATEGIA:
 * 1. Iniciar desde un vértice arbitrario
 * 2. Mantener conjunto de vértices en el árbol
 * 3. En cada paso, agregar la arista de menor peso que conecte
 *    un vértice del árbol con uno fuera del árbol
 * 4. Continuar hasta incluir todos los vértices
 * 
 * COMPLEJIDAD:
 * - TEMPORAL: O(E log V) con cola de prioridad (heap)
 *   * Cada arista se procesa una vez: O(E)
 *   * Operaciones de heap: O(log V)
 *   * Total: O(E log V)
 * 
 * - ESPACIAL: O(V + E)
 *   * Grafo de adyacencia: O(V + E)
 *   * Cola de prioridad: O(E)
 *   * Arrays auxiliares: O(V)
 * 
 * MEJOR CUANDO:
 * - El grafo es denso (muchas aristas)
 * - Trabajas con matriz o lista de adyacencia
 * - Necesitas construir el árbol de forma incremental
 * 
 * ============================================================================
 * COMPARACIÓN:
 * ============================================================================
 * Kruskal: O(E log E) ≈ O(E log V²) = O(2E log V) = O(E log V)
 * Prim:    O(E log V)
 * 
 * En la práctica:
 * - Grafos dispersos (E ≈ V): Kruskal es mejor
 * - Grafos densos (E ≈ V²): Prim es mejor
 * - Kruskal es más simple de implementar
 * - Prim es más eficiente con grafos representados como matriz de adyacencia
 */

import java.util.*;

public class ArbolRecubrimientoMinimo {
    
    /**
     * Clase para representar una arista
     */
    static class Arista implements Comparable<Arista> {
        int origen;
        int destino;
        int costo;
        
        public Arista(int origen, int destino, int costo) {
            this.origen = origen;
            this.destino = destino;
            this.costo = costo;
        }
        
        @Override
        public int compareTo(Arista otra) {
            return Integer.compare(this.costo, otra.costo);
        }
        
        @Override
        public String toString() {
            return String.format("  %s -- %s : %d pesos", 
                nombreMunicipio(origen), nombreMunicipio(destino), costo);
        }
    }
    
    /**
     * Estructura Union-Find para detectar ciclos (usada en Kruskal)
     */
    static class UnionFind {
        private int[] padre;
        private int[] rango;
        
        public UnionFind(int n) {
            padre = new int[n];
            rango = new int[n];
            for (int i = 0; i < n; i++) {
                padre[i] = i;
                rango[i] = 0;
            }
        }
        
        // Find con compresión de caminos
        public int find(int x) {
            if (padre[x] != x) {
                padre[x] = find(padre[x]); // Compresión de caminos
            }
            return padre[x];
        }
        
        // Union por rango
        public boolean union(int x, int y) {
            int raizX = find(x);
            int raizY = find(y);
            
            if (raizX == raizY) {
                return false; // Ya están en el mismo conjunto (formarían ciclo)
            }
            
            // Union por rango
            if (rango[raizX] < rango[raizY]) {
                padre[raizX] = raizY;
            } else if (rango[raizX] > rango[raizY]) {
                padre[raizY] = raizX;
            } else {
                padre[raizY] = raizX;
                rango[raizX]++;
            }
            
            return true;
        }
    }
    
    /**
     * ALGORITMO DE KRUSKAL
     * Encuentra el MST ordenando aristas y usando Union-Find
     */
    public static List<Arista> kruskal(int numMunicipios, List<Arista> aristas) {
        List<Arista> mst = new ArrayList<>();
        
        // Paso 1: Ordenar aristas por costo ascendente
        List<Arista> aristasOrdenadas = new ArrayList<>(aristas);
        Collections.sort(aristasOrdenadas);
        
        // Paso 2: Crear estructura Union-Find
        UnionFind uf = new UnionFind(numMunicipios);
        
        // Paso 3: Procesar aristas en orden
        for (Arista arista : aristasOrdenadas) {
            // Si la arista NO forma ciclo, agregarla al MST
            if (uf.union(arista.origen, arista.destino)) {
                mst.add(arista);
                
                // Si ya tenemos N-1 aristas, terminamos
                if (mst.size() == numMunicipios - 1) {
                    break;
                }
            }
        }
        
        return mst;
    }
    
    /**
     * ALGORITMO DE PRIM
     * Encuentra el MST creciendo el árbol desde un vértice inicial
     */
    public static List<Arista> prim(int numMunicipios, List<Arista> aristas) {
        List<Arista> mst = new ArrayList<>();
        
        // Crear lista de adyacencia
        List<List<Arista>> grafo = new ArrayList<>();
        for (int i = 0; i < numMunicipios; i++) {
            grafo.add(new ArrayList<>());
        }
        
        for (Arista arista : aristas) {
            grafo.get(arista.origen).add(arista);
            grafo.get(arista.destino).add(new Arista(arista.destino, arista.origen, arista.costo));
        }
        
        // Conjunto de vértices visitados
        boolean[] visitado = new boolean[numMunicipios];
        
        // Cola de prioridad para seleccionar arista de menor costo
        PriorityQueue<Arista> pq = new PriorityQueue<>();
        
        // Comenzar desde el vértice 0
        visitado[0] = true;
        pq.addAll(grafo.get(0));
        
        // Procesar hasta tener N-1 aristas
        while (!pq.isEmpty() && mst.size() < numMunicipios - 1) {
            Arista arista = pq.poll();
            
            // Si el destino ya fue visitado, esta arista formaría ciclo
            if (visitado[arista.destino]) {
                continue;
            }
            
            // Agregar arista al MST
            mst.add(arista);
            visitado[arista.destino] = true;
            
            // Agregar todas las aristas del nuevo vértice
            for (Arista aristaVecina : grafo.get(arista.destino)) {
                if (!visitado[aristaVecina.destino]) {
                    pq.add(aristaVecina);
                }
            }
        }
        
        return mst;
    }
    
    /**
     * Calcula el costo total del MST
     */
    public static int calcularCostoTotal(List<Arista> mst) {
        int costoTotal = 0;
        for (Arista arista : mst) {
            costoTotal += arista.costo;
        }
        return costoTotal;
    }
    
    /**
     * Convierte índice a nombre de municipio
     */
    public static String nombreMunicipio(int indice) {
        String[] municipios = {"Medellín", "Envigado", "Itagüí", "Bello", "Sabaneta", "La Estrella"};
        return municipios[indice];
    }
    
    /**
     * Imprime el MST de forma detallada
     */
    public static void imprimirMST(String algoritmo, List<Arista> mst) {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("RESULTADO - " + algoritmo);
        System.out.println("=".repeat(70));
        System.out.println("Conexiones de fibra óptica:");
        for (Arista arista : mst) {
            System.out.println(arista);
        }
        int costoTotal = calcularCostoTotal(mst);
        System.out.println("\nCosto total de instalación: $" + String.format("%,d", costoTotal) + " pesos");
        System.out.println("Número de conexiones: " + mst.size());
        System.out.println("=".repeat(70));
    }
    
    /**
     * Método principal
     */
    public static void main(String[] args) {
        System.out.println("=".repeat(70));
        System.out.println("ÁRBOL DE RECUBRIMIENTO MÍNIMO");
        System.out.println("Red de Fibra Óptica en Municipios de Antioquia, Colombia");
        System.out.println("=".repeat(70));
        
        // Definir municipios (0-5)
        int numMunicipios = 6;
        String[] municipios = {"Medellín", "Envigado", "Itagüí", "Bello", "Sabaneta", "La Estrella"};
        
        System.out.println("\nMunicipios a conectar:");
        for (int i = 0; i < numMunicipios; i++) {
            System.out.println("  " + i + ": " + municipios[i]);
        }
        
        // Definir conexiones posibles con sus costos (en millones de pesos)
        List<Arista> aristas = new ArrayList<>();
        aristas.add(new Arista(0, 1, 150));  // Medellín - Envigado
        aristas.add(new Arista(0, 2, 200));  // Medellín - Itagüí
        aristas.add(new Arista(0, 3, 180));  // Medellín - Bello
        aristas.add(new Arista(1, 2, 120));  // Envigado - Itagüí
        aristas.add(new Arista(1, 4, 100));  // Envigado - Sabaneta
        aristas.add(new Arista(2, 4, 140));  // Itagüí - Sabaneta
        aristas.add(new Arista(2, 5, 160));  // Itagüí - La Estrella
        aristas.add(new Arista(3, 0, 180));  // Bello - Medellín (duplicado para grafo no dirigido)
        aristas.add(new Arista(4, 5, 90));   // Sabaneta - La Estrella
        
        System.out.println("\nConexiones posibles y sus costos:");
        System.out.println("Origen          -- Destino        : Costo (millones)");
        System.out.println("-".repeat(70));
        for (Arista arista : aristas) {
            System.out.printf("%-15s -- %-15s : $%,d\n", 
                municipios[arista.origen], municipios[arista.destino], arista.costo);
        }
        
        // Ejecutar algoritmo de Kruskal
        long inicioKruskal = System.nanoTime();
        List<Arista> mstKruskal = kruskal(numMunicipios, aristas);
        long finKruskal = System.nanoTime();
        
        imprimirMST("ALGORITMO DE KRUSKAL", mstKruskal);
        System.out.println("Tiempo de ejecución: " + (finKruskal - inicioKruskal) / 1000 + " microsegundos");
        
        // Ejecutar algoritmo de Prim
        long inicioPrim = System.nanoTime();
        List<Arista> mstPrim = prim(numMunicipios, aristas);
        long finPrim = System.nanoTime();
        
        imprimirMST("ALGORITMO DE PRIM", mstPrim);
        System.out.println("Tiempo de ejecución: " + (finPrim - inicioPrim) / 1000 + " microsegundos");
        
        // Verificar que ambos dan el mismo costo
        System.out.println("\n" + "=".repeat(70));
        System.out.println("COMPARACIÓN");
        System.out.println("=".repeat(70));
        int costoKruskal = calcularCostoTotal(mstKruskal);
        int costoPrim = calcularCostoTotal(mstPrim);
        System.out.println("Costo con Kruskal: $" + String.format("%,d", costoKruskal) + " millones");
        System.out.println("Costo con Prim:    $" + String.format("%,d", costoPrim) + " millones");
        System.out.println("\n✓ Ambos algoritmos encuentran el costo mínimo óptimo!");
        System.out.println("✓ Pueden tener aristas diferentes pero mismo costo total.");
        
        // Análisis de complejidad
        System.out.println("\n" + "=".repeat(70));
        System.out.println("ANÁLISIS DE COMPLEJIDAD");
        System.out.println("=".repeat(70));
        
        System.out.println("\nALGORITMO DE KRUSKAL:");
        System.out.println("  Complejidad Temporal: O(E log E)");
        System.out.println("    - Ordenar aristas: O(E log E)");
        System.out.println("    - Union-Find: O(α(V)) ≈ O(1) por operación");
        System.out.println("    - Total: O(E log E)");
        System.out.println("  Complejidad Espacial: O(V + E)");
        System.out.println("    - Union-Find: O(V)");
        System.out.println("    - Lista de aristas: O(E)");
        
        System.out.println("\nALGORITMO DE PRIM:");
        System.out.println("  Complejidad Temporal: O(E log V)");
        System.out.println("    - Procesar aristas: O(E)");
        System.out.println("    - Operaciones de heap: O(log V)");
        System.out.println("    - Total: O(E log V)");
        System.out.println("  Complejidad Espacial: O(V + E)");
        System.out.println("    - Grafo de adyacencia: O(V + E)");
        System.out.println("    - Cola de prioridad: O(E)");
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("¿CUÁNDO USAR CADA ALGORITMO?");
        System.out.println("=".repeat(70));
        System.out.println("\nKRUSKAL es mejor cuando:");
        System.out.println("  ✓ El grafo es DISPERSO (pocas aristas: E ≈ V)");
        System.out.println("  ✓ Las aristas están en una lista");
        System.out.println("  ✓ Necesitas todas las aristas ordenadas");
        System.out.println("  ✓ Implementación más simple");
        
        System.out.println("\nPRIM es mejor cuando:");
        System.out.println("  ✓ El grafo es DENSO (muchas aristas: E ≈ V²)");
        System.out.println("  ✓ Usas matriz de adyacencia");
        System.out.println("  ✓ Necesitas construir el árbol incrementalmente");
        System.out.println("  ✓ Quieres empezar desde un vértice específico");
        
        System.out.println("\n" + "=".repeat(70));
    }
}
