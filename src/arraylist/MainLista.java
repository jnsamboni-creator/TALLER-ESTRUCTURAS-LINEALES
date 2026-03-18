package arraylist;

import java.util.ArrayList;

public class MainLista {

    public static void main(String[] args) {

        GeneradorLista generador = new GeneradorLista();
        ProcesadorLista procesador = new ProcesadorLista();
        ImpresorLista impresor = new ImpresorLista();

        ArrayList<Integer> lista = generador.generarLista();

        System.out.println("Números generados:");
        impresor.imprimirListaEnteros(lista);

        int suma = procesador.calcularSuma(lista);
        double promedio = procesador.calcularPromedio(lista);

        System.out.println("Suma: " + suma);
        System.out.println("Promedio: " + promedio);
    }
}