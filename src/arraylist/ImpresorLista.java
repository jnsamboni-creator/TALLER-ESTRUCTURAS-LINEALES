package arraylist;

import java.util.ArrayList;

public class ImpresorLista {

    public void imprimirListaEnteros(ArrayList<Integer> lista) {
        for (int numero : lista) {
            System.out.print(numero + " ");
        }
        System.out.println();
    }
}