package matrices;

public class BuscadorMatriz {

    public int[] buscarNumero(int[][] matriz, int numero) {

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {

                if (matriz[i][j] == numero) {
                    return new int[]{i, j}; // primera aparición
                }
            }
        }

        return null; // no encontrado
    }
}