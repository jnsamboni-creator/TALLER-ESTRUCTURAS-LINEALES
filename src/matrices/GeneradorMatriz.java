package matrices;

import java.util.Random;

public class GeneradorMatriz {

    public int[][] generarMatriz(int filas, int columnas, int min, int max) {

        Random random = new Random();
        int[][] matriz = new int[filas][columnas];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                matriz[i][j] = random.nextInt(max - min + 1) + min;
            }
        }

        return matriz;
    }
}