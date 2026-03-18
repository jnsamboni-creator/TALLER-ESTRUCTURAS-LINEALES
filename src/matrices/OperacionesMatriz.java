package matrices;

public class OperacionesMatriz {

    public void intercambiarFilas(int[][] matriz, int fila1, int fila2) {

        
        if (fila1 >= matriz.length || fila2 >= matriz.length) {
            System.out.println("Filas inválidas");
            return;
        }

        
        for (int j = 0; j < matriz[0].length; j++) {

            int temp = matriz[fila1][j];
            matriz[fila1][j] = matriz[fila2][j];
            matriz[fila2][j] = temp;
        }
    }
}