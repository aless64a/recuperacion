package bibliotecas;

public class Texto {

    public static String mayusculas(String texto) {
        return texto.toUpperCase();
    }

    public static String minusculas(String texto) {
        return texto.toLowerCase();
    }

    public static int contarCaracteres(String texto) {
        return texto.length();
    }

    public static String invertir(String texto) {
        return new StringBuilder(texto).reverse().toString();
    }

    // ---------------- MÉTODOS NUEVOS ----------------

    // Dice si un texto se lee igual al derecho y al revés (ignora espacios y mayúsculas).
    // Usa replace y toLowerCase de String, y charAt para comparar. Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html
    public static boolean esPalindromo(String t) {
        String limpio = t.replace(" ", "").toLowerCase();
        int izquierda = 0;
        int derecha = limpio.length() - 1;
        while (izquierda < derecha) {
            if (limpio.charAt(izquierda) != limpio.charAt(derecha)) {
                return false;
            }
            izquierda++;
            derecha--;
        }
        return true;
    }

    // Cuenta cuántas palabras tiene un texto (separadas por uno o más espacios).
    // Usa trim y split de String. Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html
    public static int contarPalabras(String t) {
        String limpio = t.trim();
        if (limpio.length() == 0) {
            return 0;
        }
        String[] palabras = limpio.split("\\s+");
        return palabras.length;
    }
}
