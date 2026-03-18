package arreglos;

public class MainMinMax {

    public static void main(String[] args) {

        GeneradorNumeros generador = new GeneradorNumeros();
        ImpresorArreglo impresor = new ImpresorArreglo();
        BuscadorMinMax buscador = new BuscadorMinMax();

        
        int[] numeros = generador.generarNumeros(25, -50, 50);

        System.out.println("Números generados:");
        impresor.imprimir(numeros);

        int min = buscador.encontrarMin(numeros);
        int max = buscador.encontrarMax(numeros);

        System.out.println("Número menor: " + min);
        System.out.println("Número mayor: " + max);
    }
}