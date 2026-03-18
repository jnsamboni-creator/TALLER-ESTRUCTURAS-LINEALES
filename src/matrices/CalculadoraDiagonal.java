package matrices;

public class CalculadoraDiagonal {

    public int sumaDiagonalSecundaria(int[][] matriz) {

        int suma = 0;
        int n = matriz.length;

        for (int i = 0; i < n; i++) {
            int j = n - 1 - i; // clave
            suma += matriz[i][j];
        }

        return suma;
    }
}