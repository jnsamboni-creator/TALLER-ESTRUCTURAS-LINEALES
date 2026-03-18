package arraylist;

import java.util.ArrayList;

public class MainOrdenarSeparar {

    public static void main(String[] args) {

        GeneradorLista generador = new GeneradorLista();
        OperacionesListasAvanzadas operaciones = new OperacionesListasAvanzadas();
        ImpresorLista impresor = new ImpresorLista();

        
        ArrayList<Integer> lista = generador.generarLista(20, 1, 100);

        System.out.println("Lista original:");
        impresor.imprimirListaEnteros(lista);

        System.out.println("------------------------------------------------------------");

        
        operaciones.ordenarAscendente(lista);
        System.out.println("Orden ascendente:");
        impresor.imprimirListaEnteros(lista);

        System.out.println("------------------------------------------------------------");

        
        operaciones.ordenarDescendente(lista);
        System.out.println("Orden descendente:");
        impresor.imprimirListaEnteros(lista);

        System.out.println("------------------------------------------------------------");

        
        ArrayList<Integer> pares = operaciones.obtenerPares(lista);
        ArrayList<Integer> impares = operaciones.obtenerImpares(lista);

        System.out.println("Números pares:");
        impresor.imprimirListaEnteros(pares);

        System.out.println("------------------------------------------------------------");


        System.out.println("Números impares:");
        impresor.imprimirListaEnteros(impares);
    }
}