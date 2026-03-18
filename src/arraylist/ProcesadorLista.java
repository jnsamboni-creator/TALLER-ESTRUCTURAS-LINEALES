package arraylist;

import java.util.ArrayList;

public class ProcesadorLista {

    public int calcularSuma(ArrayList<Integer> lista) {
        int suma = 0;

        for (int num : lista) {
            suma += num;
        }

        return suma;
    }

    public double calcularPromedio(ArrayList<Integer> lista) {
        int suma = calcularSuma(lista);
        return (double) suma / lista.size();
    }
}