package arreglos;

public class InversorNumeros {

    public int[] invertirNumeros(int[] numeros) {
        int[] invertidos = new int[numeros.length];

        for (int i = 0; i < numeros.length; i++) {
            invertidos[i] = invertirNumero(numeros[i]);
        }

        return invertidos;
    }

    private int invertirNumero(int num) {
        int invertido = 0;
        int numero = Math.abs(num); // para manejar negativos

        while (numero > 0) {
            int digito = numero % 10;
            invertido = invertido * 10 + digito;
            numero = numero / 10;
        }

        // devolver el signo original
        return num < 0 ? -invertido : invertido;
    }
}