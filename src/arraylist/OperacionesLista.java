package arraylist;

import java.util.ArrayList;

public class OperacionesLista {

    public void insertarOrdenado(ArrayList<Integer> lista, int numero) {
        int i = 0;

        while (i < lista.size() && lista.get(i) < numero) {
            i++;
        }

        lista.add(i, numero);
    }

    public boolean eliminarNumero(ArrayList<Integer> lista, int numero) {
        return lista.remove(Integer.valueOf(numero));
    }
}