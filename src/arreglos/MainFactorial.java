package arreglos;

public class MainFactorial {

    public static void main(String[] args) {

        GeneradorNumeros generador = new GeneradorNumeros();
        CalculadoraFactorial calculadora = new CalculadoraFactorial();
        ImpresorArreglo impresor = new ImpresorArreglo();

        int[] numeros = generador.generarNumeros(5,1,10);
        int[] factoriales = calculadora.calcularFactoriales(numeros);

        System.out.println("Números generados:");
        impresor.imprimir(numeros);

        System.out.println("-----------------------------------------------------------------------");

        System.out.println("Factoriales:");
        impresor.imprimir(factoriales);
    }
}