package arraylist;

import java.util.ArrayList;
import java.util.Random;

public class GeneradorLista {

    public ArrayList<Integer> generarLista(int cantidad, int min, int max) {
        ArrayList<Integer> lista = new ArrayList<>();
        Random random = new Random();

        for (int i = 0; i < cantidad; i++) {
            int numero = random.nextInt((max - min + 1)) + min;
            lista.add(numero);
        }

        return lista;
    }
}