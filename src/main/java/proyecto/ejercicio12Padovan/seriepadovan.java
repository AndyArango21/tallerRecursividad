package proyecto.ejercicio12Padovan;

import java.util.HashMap;
import java.util.Map;

public class seriepadovan {
    public static int padovan(int n) {

        if (n <= 2) {
            return 1;
        }


        return padovan(n - 2) + padovan(n - 3);
    }


    private static Map<Integer, Long> memoPadovan = new HashMap<>();

    public static long padovanOptimizado(int n) {
        if (n <= 2) return 1;

        if (memoPadovan.containsKey(n)) {
            return memoPadovan.get(n);
        }

        long resultado = padovanOptimizado(n - 2) + padovanOptimizado(n - 3);
        memoPadovan.put(n, resultado);
        return resultado;
    }

    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 12: SERIE DE PADOVAN ===");
        System.out.println("Primeros 10 números de Padovan:");

        for (int i = 0; i < 10; i++) {
            System.out.println("P(" + i + ") = " + padovan(i));
        }

        System.out.println("\n--- Comparación de eficiencia ---");
        long inicio = System.currentTimeMillis();
        System.out.println("P(25) normal = " + padovan(25));
        long tiempoNormal = System.currentTimeMillis() - inicio;

        inicio = System.currentTimeMillis();
        System.out.println("P(25) optimizado = " + padovanOptimizado(25));
        long tiempoOptimizado = System.currentTimeMillis() - inicio;

        System.out.println("Tiempo normal: " + tiempoNormal + "ms");
        System.out.println("Tiempo optimizado: " + tiempoOptimizado + "ms");

        System.out.println("\nCálculos grandes con memoización:");
        System.out.println("P(50) = " + padovanOptimizado(50));
    }
}
