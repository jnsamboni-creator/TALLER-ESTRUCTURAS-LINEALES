package arreglos;

public class CalculadoraFactorial {

    public int[] calcularFactoriales(int[] numeros) {
        int[] factoriales = new int[numeros.length];

        for (int i = 0; i < numeros.length; i++) {
            factoriales[i] = factorial(numeros[i]);
        }

        return factoriales;
    }

    private int factorial(int num) {
        int resultado = 1;

        for (int i = 1; i <= num; i++) {
            resultado *= i;
        }

        return resultado;
    }
}