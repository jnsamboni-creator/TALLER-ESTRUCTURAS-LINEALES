package arraylist;

import java.util.ArrayList;
import java.util.Collections;

public class OperacionesListasAvanzadas {

    // Orden ascendente
    public void ordenarAscendente(ArrayList<Integer> lista) {
        Collections.sort(lista);
    }

    // Orden descendente
    public void ordenarDescendente(ArrayList<Integer> lista) {
        Collections.sort(lista);
        Collections.reverse(lista);
    }

    // Obtener pares
    public ArrayList<Integer> obtenerPares(ArrayList<Integer> lista) {
        ArrayList<Integer> pares = new ArrayList<>();

        for (int numero : lista) {
            if (numero % 2 == 0) {
                pares.add(numero);
            }
        }

        return pares;
    }

    // Obtener impares
    public ArrayList<Integer> obtenerImpares(ArrayList<Integer> lista) {
        ArrayList<Integer> impares = new ArrayList<>();

        for (int numero : lista) {
            if (numero % 2 != 0) {
                impares.add(numero);
            }
        }

        return impares;
    }
}