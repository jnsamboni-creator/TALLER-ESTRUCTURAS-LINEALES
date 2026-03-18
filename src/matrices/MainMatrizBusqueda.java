package matrices;

import java.util.Scanner;

public class MainMatrizBusqueda {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        GeneradorMatriz generador = new GeneradorMatriz();
        BuscadorMatriz buscador = new BuscadorMatriz();
        ImpresorMatriz impresor = new ImpresorMatriz();

        // Pedir tamaño
        System.out.print("Ingrese número de filas: ");
        int filas = sc.nextInt();

        System.out.print("Ingrese número de columnas: ");
        int columnas = sc.nextInt();

        // Generar matriz
        int[][] matriz = generador.generarMatriz(filas, columnas, 1, 50);

        // Mostrar matriz
        System.out.println("\nMatriz generada:");
        impresor.imprimir(matriz);

        // Buscar número
        System.out.print("\nIngrese número a buscar: ");
        int numero = sc.nextInt();

        int[] posicion = buscador.buscarNumero(matriz, numero);

        if (posicion != null) {
            System.out.println("Número encontrado en la posición: fila " 
                + posicion[0] + ", columna " + posicion[1]);
        } else {
            System.out.println("El número no se encuentra en la matriz.");
        }

        sc.close();
    }
}