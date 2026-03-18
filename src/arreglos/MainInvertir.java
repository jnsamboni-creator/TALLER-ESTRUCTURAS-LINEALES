package arreglos;

public class MainInvertir {

    public static void main(String[] args) {

        GeneradorNumeros generador = new GeneradorNumeros();
        ImpresorArreglo impresor = new ImpresorArreglo();
        InversorNumeros inversor = new InversorNumeros();

        int[] numeros = generador.generarNumeros(20, -100, 100);

        int[] invertidos = inversor.invertirNumeros(numeros);

        System.out.println("Números originales:");
        impresor.imprimir(numeros);

        System.out.println("Números invertidos:");
        impresor.imprimir(invertidos);
    }
}