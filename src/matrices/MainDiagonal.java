package matrices;

import java.util.Scanner;

public class MainDiagonal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        GeneradorMatriz generador = new GeneradorMatriz();
        ImpresorMatriz impresor = new ImpresorMatriz();
        CalculadoraDiagonal calculadora = new CalculadoraDiagonal();

        
        System.out.print("Ingrese el tamaño de la matriz (n x n): ");
        int n = sc.nextInt();

        
        int[][] matriz = generador.generarMatriz(n, n, -50, 50);

        
        System.out.println("Matriz generada:");
        impresor.imprimir(matriz);

        
        int suma = calculadora.sumaDiagonalSecundaria(matriz);

        System.out.println("Suma de la diagonal secundaria: " + suma);

        sc.close();
    }
}