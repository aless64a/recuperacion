package bibliotecas;

public class Matematicas {

    public static double sumar(double a, double b) {
        return a + b;
    }

    public static double restar(double a, double b) {
        return a - b;
    }

    public static double multiplicar(double a, double b) {
        return a * b;
    }

    public static double dividir(double a, double b) {
        if (b == 0) {
            return 0;
        }
        return a / b;
    }

    public static double potencia(double base, double exponente) {
        return Math.pow(base, exponente);
    }

    public static double raiz(double numero) {
        return Math.sqrt(numero);
    }

    // ---------------- MÉTODOS NUEVOS ----------------

    // Redondea un número decimal al entero más cercano (2.5 pasa a 3).
    // Usa Math.round. Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html
    public static long redondear(double n) {
        return Math.round(n);
    }

    // Calcula el factorial de un número (5! = 5 x 4 x 3 x 2 x 1 = 120).
    // Se resuelve con lógica: un for que va multiplicando. No usa método estándar.
    public static long factorial(int n) {
        long resultado = 1;
        for (int i = 2; i <= n; i++) {
            resultado = resultado * i;
        }
        return resultado;
    }
}
