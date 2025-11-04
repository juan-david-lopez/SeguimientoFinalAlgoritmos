/**
 * MOCHILA FRACCIONARIA - ALGORITMOS VORACES
 * 
 * DESCRIPCIÓN:
 * Una empresa de exportaciones necesita llenar un container con objetos
 * sin exceder el peso máximo, maximizando el valor. Los objetos pueden fraccionarse.
 * 
 * ESTRATEGIA: Algoritmos Voraces (Greedy)
 * Se implementan 3 heurísticas diferentes:
 * 1. Mayor valor por unidad de peso (vi/wi) - ÓPTIMA
 * 2. Mayor valor absoluto (vi)
 * 3. Menor peso (wi)
 * 
 * COMPLEJIDAD:
 * - TEMPORAL: O(n log n)
 *   * Ordenamiento de objetos: O(n log n)
 *   * Selección voraz: O(n)
 *   * Total: O(n log n)
 * 
 * - ESPACIAL: O(n)
 *   * Arreglos para almacenar objetos y solución: O(n)
 *   * Variables auxiliares: O(1)
 *   * Total: O(n)
 * 
 * PRUEBA DE ESCRITORIO (Heurística 1: Mayor v/w):
 * Datos: Peso máximo = 520 toneladas
 * 
 * Objeto | q | w   | v  | v/w      | Total w | Total v
 * -------|---|-----|----|---------|---------|---------
 * 5      | 3 | 80  | 92 | 1.1500  | 240     | 276
 * 4      | 5 | 40  | 55 | 1.3750  | 440     | 551
 * 3      | 4 | 150 | 20 | 0.1333  | 440     | 551 (no cabe completo)
 * 
 * Paso a paso:
 * 1. Ordenar por v/w descendente: [4, 5, 2, 3, 1]
 *    Objeto 4: v/w = 55/40 = 1.3750
 *    Objeto 5: v/w = 92/80 = 1.1500
 *    Objeto 2: v/w = 50/230 = 0.2174
 *    Objeto 3: v/w = 20/150 = 0.1333
 *    Objeto 1: v/w = 15/210 = 0.0714
 * 
 * 2. Seleccionar objetos:
 *    - Objeto 4: peso = 5×40 = 200, valor = 5×55 = 275
 *      Capacidad restante: 520 - 200 = 320
 *    - Objeto 5: peso = 3×80 = 240, valor = 3×92 = 276
 *      Capacidad restante: 320 - 240 = 80
 *    - Objeto 2: peso = 2×230 = 460 > 80, tomar fracción
 *      Fracción: 80/230 = 0.3478 de un objeto
 *      Valor: 0.3478 × 50 = 17.39
 *      Capacidad restante: 0
 * 
 * Resultado: Valor total = 275 + 276 + 17.39 = 568.39
 */

import java.util.*;

public class MochilaFraccionaria {
    
    /**
     * Clase para representar un objeto
     */
    static class Objeto {
        int id;
        int cantidad;
        double peso;
        double valor;
        double valorPorPeso;
        
        public Objeto(int id, int cantidad, double peso, double valor) {
            this.id = id;
            this.cantidad = cantidad;
            this.peso = peso;
            this.valor = valor;
            this.valorPorPeso = valor / peso;
        }
        
        @Override
        public String toString() {
            return String.format("Objeto %d (q=%d, w=%.0f, v=%.0f, v/w=%.4f)", 
                id, cantidad, peso, valor, valorPorPeso);
        }
    }
    
    /**
     * Clase para representar un objeto seleccionado en la solución
     */
    static class ObjetoSeleccionado {
        int id;
        double cantidadSeleccionada;
        double pesoTotal;
        double valorTotal;
        
        public ObjetoSeleccionado(int id, double cantidad, double peso, double valor) {
            this.id = id;
            this.cantidadSeleccionada = cantidad;
            this.pesoTotal = peso;
            this.valorTotal = valor;
        }
        
        @Override
        public String toString() {
            if (cantidadSeleccionada == (int)cantidadSeleccionada) {
                return String.format("  Objeto %d: %.0f unidades, Peso: %.2f, Valor: %.2f", 
                    id, cantidadSeleccionada, pesoTotal, valorTotal);
            } else {
                return String.format("  Objeto %d: %.4f unidades (fracción), Peso: %.2f, Valor: %.2f", 
                    id, cantidadSeleccionada, pesoTotal, valorTotal);
            }
        }
    }
    
    /**
     * Heurística 1: Seleccionar objetos por mayor valor/peso (ÓPTIMA)
     */
    public static List<ObjetoSeleccionado> mochilaValorPorPeso(List<Objeto> objetos, double pesoMaximo) {
        List<ObjetoSeleccionado> solucion = new ArrayList<>();
        List<Objeto> objetosOrdenados = new ArrayList<>(objetos);
        
        // Ordenar por valor/peso descendente
        objetosOrdenados.sort((a, b) -> Double.compare(b.valorPorPeso, a.valorPorPeso));
        
        double pesoActual = 0;
        
        for (Objeto obj : objetosOrdenados) {
            if (pesoActual >= pesoMaximo) break;
            
            double pesoUnitario = obj.peso;
            double pesoDisponible = pesoMaximo - pesoActual;
            double pesoTotalObjeto = obj.cantidad * pesoUnitario;
            
            if (pesoTotalObjeto <= pesoDisponible) {
                // Tomar todos los objetos disponibles
                solucion.add(new ObjetoSeleccionado(
                    obj.id, 
                    obj.cantidad, 
                    pesoTotalObjeto, 
                    obj.cantidad * obj.valor
                ));
                pesoActual += pesoTotalObjeto;
            } else {
                // Tomar fracción
                double cantidadFraccion = pesoDisponible / pesoUnitario;
                double valorFraccion = cantidadFraccion * obj.valor;
                solucion.add(new ObjetoSeleccionado(
                    obj.id, 
                    cantidadFraccion, 
                    pesoDisponible, 
                    valorFraccion
                ));
                pesoActual = pesoMaximo;
                break;
            }
        }
        
        return solucion;
    }
    
    /**
     * Heurística 2: Seleccionar objetos por mayor valor absoluto
     */
    public static List<ObjetoSeleccionado> mochilaMayorValor(List<Objeto> objetos, double pesoMaximo) {
        List<ObjetoSeleccionado> solucion = new ArrayList<>();
        List<Objeto> objetosOrdenados = new ArrayList<>(objetos);
        
        // Ordenar por valor descendente
        objetosOrdenados.sort((a, b) -> Double.compare(b.valor, a.valor));
        
        double pesoActual = 0;
        
        for (Objeto obj : objetosOrdenados) {
            if (pesoActual >= pesoMaximo) break;
            
            double pesoUnitario = obj.peso;
            double pesoDisponible = pesoMaximo - pesoActual;
            double pesoTotalObjeto = obj.cantidad * pesoUnitario;
            
            if (pesoTotalObjeto <= pesoDisponible) {
                // Tomar todos los objetos disponibles
                solucion.add(new ObjetoSeleccionado(
                    obj.id, 
                    obj.cantidad, 
                    pesoTotalObjeto, 
                    obj.cantidad * obj.valor
                ));
                pesoActual += pesoTotalObjeto;
            } else {
                // Tomar fracción
                double cantidadFraccion = pesoDisponible / pesoUnitario;
                double valorFraccion = cantidadFraccion * obj.valor;
                solucion.add(new ObjetoSeleccionado(
                    obj.id, 
                    cantidadFraccion, 
                    pesoDisponible, 
                    valorFraccion
                ));
                pesoActual = pesoMaximo;
                break;
            }
        }
        
        return solucion;
    }
    
    /**
     * Heurística 3: Seleccionar objetos por menor peso
     */
    public static List<ObjetoSeleccionado> mochilaMenorPeso(List<Objeto> objetos, double pesoMaximo) {
        List<ObjetoSeleccionado> solucion = new ArrayList<>();
        List<Objeto> objetosOrdenados = new ArrayList<>(objetos);
        
        // Ordenar por peso ascendente
        objetosOrdenados.sort((a, b) -> Double.compare(a.peso, b.peso));
        
        double pesoActual = 0;
        
        for (Objeto obj : objetosOrdenados) {
            if (pesoActual >= pesoMaximo) break;
            
            double pesoUnitario = obj.peso;
            double pesoDisponible = pesoMaximo - pesoActual;
            double pesoTotalObjeto = obj.cantidad * pesoUnitario;
            
            if (pesoTotalObjeto <= pesoDisponible) {
                // Tomar todos los objetos disponibles
                solucion.add(new ObjetoSeleccionado(
                    obj.id, 
                    obj.cantidad, 
                    pesoTotalObjeto, 
                    obj.cantidad * obj.valor
                ));
                pesoActual += pesoTotalObjeto;
            } else {
                // Tomar fracción
                double cantidadFraccion = pesoDisponible / pesoUnitario;
                double valorFraccion = cantidadFraccion * obj.valor;
                solucion.add(new ObjetoSeleccionado(
                    obj.id, 
                    cantidadFraccion, 
                    pesoDisponible, 
                    valorFraccion
                ));
                pesoActual = pesoMaximo;
                break;
            }
        }
        
        return solucion;
    }
    
    /**
     * Calcula el valor total de una solución
     */
    public static double calcularValorTotal(List<ObjetoSeleccionado> solucion) {
        double total = 0;
        for (ObjetoSeleccionado obj : solucion) {
            total += obj.valorTotal;
        }
        return total;
    }
    
    /**
     * Calcula el peso total de una solución
     */
    public static double calcularPesoTotal(List<ObjetoSeleccionado> solucion) {
        double total = 0;
        for (ObjetoSeleccionado obj : solucion) {
            total += obj.pesoTotal;
        }
        return total;
    }
    
    /**
     * Imprime la solución de forma detallada
     */
    public static void imprimirSolucion(String heuristica, List<ObjetoSeleccionado> solucion, double pesoMaximo) {
        System.out.println("\n" + heuristica);
        System.out.println("-".repeat(70));
        System.out.println("Objetos seleccionados:");
        for (ObjetoSeleccionado obj : solucion) {
            System.out.println(obj);
        }
        double pesoTotal = calcularPesoTotal(solucion);
        double valorTotal = calcularValorTotal(solucion);
        System.out.println("\nPeso total: " + String.format("%.2f", pesoTotal) + " / " + pesoMaximo);
        System.out.println("Valor total de la carga: " + String.format("%.2f", valorTotal));
        System.out.println("-".repeat(70));
    }
    
    /**
     * Método principal
     */
    public static void main(String[] args) {
        System.out.println("=".repeat(70));
        System.out.println("MOCHILA FRACCIONARIA - ALGORITMOS VORACES");
        System.out.println("=".repeat(70));
        
        // Datos del problema
        double pesoMaximo = 520; // toneladas
        
        // Crear lista de objetos
        List<Objeto> objetos = new ArrayList<>();
        objetos.add(new Objeto(1, 3, 210, 15));
        objetos.add(new Objeto(2, 2, 230, 50));
        objetos.add(new Objeto(3, 4, 150, 20));
        objetos.add(new Objeto(4, 5, 40, 55));
        objetos.add(new Objeto(5, 3, 80, 92));
        
        System.out.println("\nDATOS DEL PROBLEMA:");
        System.out.println("Peso máximo del container: " + pesoMaximo + " toneladas");
        System.out.println("\nObjetos disponibles:");
        System.out.println("ID | Cantidad | Peso | Valor | Valor/Peso");
        System.out.println("-".repeat(50));
        for (Objeto obj : objetos) {
            System.out.printf("%2d | %8d | %4.0f | %5.0f | %.4f\n", 
                obj.id, obj.cantidad, obj.peso, obj.valor, obj.valorPorPeso);
        }
        
        // Heurística 1: Mayor valor/peso
        List<ObjetoSeleccionado> solucion1 = mochilaValorPorPeso(objetos, pesoMaximo);
        imprimirSolucion("HEURÍSTICA 1: Mayor Valor/Peso (v/w) - ÓPTIMA", solucion1, pesoMaximo);
        
        // Heurística 2: Mayor valor
        List<ObjetoSeleccionado> solucion2 = mochilaMayorValor(objetos, pesoMaximo);
        imprimirSolucion("HEURÍSTICA 2: Mayor Valor Absoluto (v)", solucion2, pesoMaximo);
        
        // Heurística 3: Menor peso
        List<ObjetoSeleccionado> solucion3 = mochilaMenorPeso(objetos, pesoMaximo);
        imprimirSolucion("HEURÍSTICA 3: Menor Peso (w)", solucion3, pesoMaximo);
        
        // Comparación de resultados
        System.out.println("\n" + "=".repeat(70));
        System.out.println("COMPARACIÓN DE HEURÍSTICAS");
        System.out.println("=".repeat(70));
        System.out.printf("Heurística 1 (v/w): Valor = %.2f\n", calcularValorTotal(solucion1));
        System.out.printf("Heurística 2 (v):   Valor = %.2f\n", calcularValorTotal(solucion2));
        System.out.printf("Heurística 3 (w):   Valor = %.2f\n", calcularValorTotal(solucion3));
        System.out.println("\n¡La Heurística 1 (Mayor v/w) es la ÓPTIMA para mochila fraccionaria!");
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("ANÁLISIS DE COMPLEJIDAD");
        System.out.println("=".repeat(70));
        System.out.println("Complejidad Temporal: O(n log n)");
        System.out.println("  - Ordenamiento de objetos: O(n log n)");
        System.out.println("  - Selección voraz iterativa: O(n)");
        System.out.println("  - Total: O(n log n)");
        System.out.println();
        System.out.println("Complejidad Espacial: O(n)");
        System.out.println("  - Lista de objetos y solución: O(n)");
        System.out.println("  - Variables auxiliares: O(1)");
        System.out.println("  - Total: O(n)");
        System.out.println("=".repeat(70));
    }
}
