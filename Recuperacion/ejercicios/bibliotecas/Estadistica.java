package bibliotecas;

import java.util.Arrays;
import java.util.Random;

public class Estadistica {

   
    public static int[] generarNotas(int cantidad) {
        Random azar = new Random();
        int[] notas = new int[cantidad];
        for (int i = 0; i < cantidad; i++) {
            notas[i] = azar.nextInt(21); 
        }
        return notas;
    }

    public static double promedio(int[] notas) {
        int suma = 0;
        for (int nota : notas) {
            suma += nota;
        }
        return (double) suma / notas.length;
    }

 
    public static int maximo(int[] notas) {
        int[] ordenadas = ordenar(notas);
        return ordenadas[ordenadas.length - 1];
    }


    public static int minimo(int[] notas) {
        int[] ordenadas = ordenar(notas);
        return ordenadas[0];
    }

    public static int aprobados(int[] notas) {
        int contador = 0;
        for (int nota : notas) {
            if (nota >= 14) {
                contador++;
            }
        }
        return contador;
    }

    public static int[] ordenar(int[] notas) {
        int[] copia = Arrays.copyOf(notas, notas.length);
        Arrays.sort(copia);
        return copia;
    }

    
    public static int rango(int[] notas) {
        return maximo(notas) - minimo(notas);
    }

    
    public static boolean existeNota(int[] notas, int nota) {
        int[] ordenadas = ordenar(notas);
        int posicion = Arrays.binarySearch(ordenadas, nota);
        return posicion >= 0;
    }
}
