package arraylist;

import java.util.ArrayList;

public class MainFrecuencias {

    public static void main(String[] args) {

        GeneradorLista generador = new GeneradorLista();
        ContadorFrecuencias contador = new ContadorFrecuencias();
        ImpresorFrecuencias impresorFrecuencias = new ImpresorFrecuencias();
        ImpresorLista impresorLista = new ImpresorLista();

        
        ArrayList<Integer> lista = generador.generarLista(100, 1, 20);

        System.out.println("Lista generada:");
        impresorLista.imprimirListaEnteros(lista);

        int[] frecuencias = contador.contarFrecuencias(lista);

        System.out.println("Tabla de frecuencias:");
        impresorFrecuencias.imprimirTabla(frecuencias);

        int numeroMasFrecuente = contador.numeroMasFrecuente(frecuencias);

        System.out.println("Número más frecuente: " + numeroMasFrecuente);
    }
}