package matrices;

import java.util.Scanner;

public class MainSimetrica {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        GeneradorMatriz generador = new GeneradorMatriz();
        ImpresorMatriz impresor = new ImpresorMatriz();
        VerificadorMatriz verificador = new VerificadorMatriz();

        System.out.print("Ingrese tamaño de la matriz (n x n): ");
        int n = sc.nextInt();

        
        int[][] matriz = generador.generarMatriz(n, n, -10, 10);

        
        System.out.println("Matriz generada:");
        impresor.imprimir(matriz);

        
        if (verificador.esSimetrica(matriz)) {
            System.out.println("La matriz es SIMÉTRICA");
        } else {
            System.out.println("La matriz NO es simétrica");
        }

        
        verificador.imprimirEsquinas(matriz);

        sc.close();
    }
}