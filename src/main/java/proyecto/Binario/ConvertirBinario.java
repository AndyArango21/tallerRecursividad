package proyecto.Binario;

public class ConvertirBinario {
    public static String decimalABinario(int n) {

        if (n == 0) {
            return "0";
        }


        if (n < 0) {
            return "-" + decimalABinario(-n);
        }


        if (n == 1) {
            return "1";
        }


        return decimalABinario(n / 2) + (n % 2);
    }


    public static String decimalABinarioConTracing(int n, int nivel) {
        String indent = "  ".repeat(nivel);
        System.out.println(indent + "Convirtiendo " + n);

        if (n == 0) {
            System.out.println(indent + "Caso base: retorna '0'");
            return "0";
        }

        if (n == 1) {
            System.out.println(indent + "Caso base: retorna '1'");
            return "1";
        }

        System.out.println(indent + n + " / 2 = " + (n/2) + ", resto = " + (n%2));
        String resultado = decimalABinarioConTracing(n / 2, nivel + 1) + (n % 2);
        System.out.println(indent + "Retorna: " + resultado);
        return resultado;
    }

    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 13: CONVERSIÓN DECIMAL A BINARIO ===");

        int[] numeros = {0, 1, 2, 5, 8, 10, 16, 25, 100, 255};

        for (int num : numeros) {
            String binario = decimalABinario(num);
            // Verificar con Integer.toBinaryString()
            String verificacion = Integer.toBinaryString(num);
            System.out.println(num + " en binario = " + binario +
                    " (verificación: " + verificacion + ")");
        }

        System.out.println("\n--- Números negativos ---");
        System.out.println("-5 en binario = " + decimalABinario(-5));
        System.out.println("-10 en binario = " + decimalABinario(-10));

        System.out.println("\n--- Tracing del algoritmo ---");
        System.out.println("Convirtiendo 10 a binario paso a paso:");
        decimalABinarioConTracing(10, 0);
    }
}
