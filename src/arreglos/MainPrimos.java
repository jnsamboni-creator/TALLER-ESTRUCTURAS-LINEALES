package arreglos;

public class MainPrimos {

    public static void main(String[] args) {

        GeneradorPrimos generador = new GeneradorPrimos();
        ImpresorArreglo impresor = new ImpresorArreglo();

        int[] primos = generador.generarPrimos();

        System.out.println("Primeros 10 números primos:");
        impresor.imprimir(primos);
    }
}
