package matrices;

public class VerificadorMatriz {

    public boolean esSimetrica(int[][] matriz) {

        int n = matriz.length;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                if (matriz[i][j] != matriz[j][i]) {
                    return false;
                }
            }
        }

        return true;
    }

    public void imprimirEsquinas(int[][] matriz) {

        int n = matriz.length;

        System.out.println("\nEsquinas de la matriz:");

        System.out.println("Superior izquierda: " + matriz[0][0]);
        System.out.println("Superior derecha: " + matriz[0][n - 1]);
        System.out.println("Inferior izquierda: " + matriz[n - 1][0]);
        System.out.println("Inferior derecha: " + matriz[n - 1][n - 1]);
    }
}