package arraylist;

import java.util.ArrayList;

public class ContadorFrecuencias {

    public int[] contarFrecuencias(ArrayList<Integer> lista) {
        int[] frecuencias = new int[21]; 

        for (int numero : lista) {
            frecuencias[numero]++;
        }

        return frecuencias;
    }

    public int numeroMasFrecuente(int[] frecuencias) {
        int maxFrecuencia = 0;
        int numeroMasFrecuente = 0;

        for (int i = 1; i < frecuencias.length; i++) {
            if (frecuencias[i] > maxFrecuencia) {
                maxFrecuencia = frecuencias[i];
                numeroMasFrecuente = i;
            }
        }

        return numeroMasFrecuente;
    }
}