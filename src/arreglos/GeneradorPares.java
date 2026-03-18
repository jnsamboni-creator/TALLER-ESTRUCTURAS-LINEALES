package arreglos;

public class GeneradorPares {

    public int[] generarPares(int cantidad) {
        int[] pares = new int[cantidad];

        for (int i = 0; i < cantidad; i++) {
            pares[i] = (i + 1) * 2;
        }

        return pares;
    }
}