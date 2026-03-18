package arraylist;

import java.util.ArrayList;

public class GeneradorPares {

    public ArrayList<Integer> generarPares() {
        ArrayList<Integer> lista = new ArrayList<>();

        for (int i = 0; i < 20; i++) {
            lista.add(i * 2);
        }

        return lista;
    }
}