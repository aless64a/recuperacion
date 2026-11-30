import bibliotecas.Matematicas;
import bibliotecas.Texto;
import bibliotecas.Estadistica;
import bibliotecas.Fechas;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println();
            System.out.println("******** MENÚ DE BIBLIOTECAS ********");
            System.out.println("[1] Matematicas");
            System.out.println("[2] Texto");
            System.out.println("[3] Estadistica");
            System.out.println("[4] Fechas");
            System.out.println("[0] Salir");
            opcion = pedirEntero(sc, "Opción: ", 0, 4);

            switch (opcion) {
                case 1:
                    menuMatematicas(sc);
                    break;
                case 2:
                    menuTexto(sc);
                    break;
                case 3:
                    menuEstadistica(sc);
                    break;
                case 4:
                    menuFechas(sc);
                    break;
                case 0:
                    System.out.println("Programa terminado.");
                    break;
            }
        } while (opcion != 0);

        sc.close();
    }

    // ===== Opción 1: Matematicas =====
    public static void menuMatematicas(Scanner sc) {
        System.out.println("\n== Matematicas ==");

        double decimal = pedirDecimal(sc, "Escribe un número decimal para redondear: ");
        System.out.println("Redondeado: " + Matematicas.redondear(decimal));

        // El factorial de 21 ya no cabe en un long, por eso el límite es 20.
        int n = pedirEntero(sc, "Escribe un entero de 0 a 20 para su factorial: ", 0, 20);
        System.out.println(n + "! = " + Matematicas.factorial(n));
    }

    // ===== Opción 2: Texto =====
    public static void menuTexto(Scanner sc) {
        System.out.println("\n== Texto ==");

        String texto = pedirTexto(sc, "Escribe una frase: ");

        if (Texto.esPalindromo(texto)) {
            System.out.println("Es un palíndromo.");
        } else {
            System.out.println("No es un palíndromo.");
        }
        System.out.println("Cantidad de palabras: " + Texto.contarPalabras(texto));
    }

    // ===== Opción 3: Estadistica =====
    public static void menuEstadistica(Scanner sc) {
        System.out.println("\n== Estadistica ==");

        int cantidad = pedirEntero(sc, "Cantidad de notas a generar (1 a 30): ", 1, 30);
        int[] notas = Estadistica.generarNotas(cantidad);
        System.out.println("Notas: " + Arrays.toString(notas));

        System.out.println("Rango (máxima - mínima): " + Estadistica.rango(notas));

        int buscada = pedirEntero(sc, "¿Qué nota quieres buscar? (0 a 20): ", 0, 20);
        if (Estadistica.existeNota(notas, buscada)) {
            System.out.println("La nota " + buscada + " SÍ está en la lista.");
        } else {
            System.out.println("La nota " + buscada + " NO está en la lista.");
        }
    }

    // ===== Opción 4: Fechas =====
    public static void menuFechas(Scanner sc) {
        System.out.println("\n== Fechas ==");

        System.out.println("Escribe una fecha:");
        LocalDate fecha = pedirFecha(sc);

        int meses = pedirEntero(sc, "¿Cuántos meses quieres sumar? (-120 a 120): ", -120, 120);
        LocalDate nueva = Fechas.sumarMeses(fecha, meses);
        System.out.println("La fecha " + Fechas.formatear(fecha) + " más " + meses
                + " meses es " + Fechas.formatear(nueva));

        System.out.println("El mes de la fecha original es: " + Fechas.nombreMes(fecha));
    }

    // ===== Métodos para pedir datos y validarlos =====

    public static int pedirEntero(Scanner sc, String mensaje, int min, int max) {
        int valor;
        while (true) {
            System.out.print(mensaje);
            String entrada = sc.nextLine().trim();
            try {
                valor = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Dato inválido: escribe un número entero.");
                continue;
            }
            if (valor < min || valor > max) {
                System.out.println("Dato inválido: debe estar entre " + min + " y " + max + ".");
            } else {
                return valor;
            }
        }
    }

    public static double pedirDecimal(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = sc.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Dato inválido: escribe un número (ejemplo 3.7).");
            }
        }
    }

    public static String pedirTexto(Scanner sc, String mensaje) {
        String texto;
        do {
            System.out.print(mensaje);
            texto = sc.nextLine().trim();
            if (texto.isEmpty()) {
                System.out.println("Dato inválido: no puede estar vacío.");
            }
        } while (texto.isEmpty());
        return texto;
    }

    // Valida que el mes sea de 1 a 12 y que el día exista en ese mes.
    public static LocalDate pedirFecha(Scanner sc) {
        int anio = pedirEntero(sc, "  Año (1900 a 2100): ", 1900, 2100);
        int mes = pedirEntero(sc, "  Mes (1 a 12): ", 1, 12);
        int ultimoDia = LocalDate.of(anio, mes, 1).lengthOfMonth();
        int dia = pedirEntero(sc, "  Día (1 a " + ultimoDia + "): ", 1, ultimoDia);
        return LocalDate.of(anio, mes, dia);
    }
}
