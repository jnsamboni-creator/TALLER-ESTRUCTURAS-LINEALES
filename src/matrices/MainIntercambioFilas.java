package matrices;

import java.util.Scanner;

public class MainIntercambioFilas {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        GeneradorMatriz generador = new GeneradorMatriz();
        ImpresorMatriz impresor = new ImpresorMatriz();
        OperacionesMatriz operaciones = new OperacionesMatriz();

        
        System.out.print("Ingrese número de filas (m): ");
        int filas = sc.nextInt();

        System.out.print("Ingrese número de columnas (n): ");
        int columnas = sc.nextInt();

        
        int[][] matriz = generador.generarMatriz(filas, columnas, 0, 9);

        System.out.println("Matriz original:");
        impresor.imprimir(matriz);

        
        if (filas < 2) {
            System.out.println("No se pueden intercambiar filas (se necesitan al menos 2).");
        } else {
            
            operaciones.intercambiarFilas(matriz, 0, 1);

            System.out.println("Matriz después de intercambiar fila 1 y 2:");
            impresor.imprimir(matriz);
        }

        sc.close();
    }
}