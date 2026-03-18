package arreglos;

import java.util.Random;

public class GeneradorNumeros {

    public int[] generarNumeros(int cantidad, int min, int max) {
        Random random = new Random();
        int[] numeros = new int[cantidad];

        for (int i = 0; i < cantidad; i++) {
            numeros[i] = random.nextInt((max - min + 1)) + min;
        }

        return numeros;
    }
}