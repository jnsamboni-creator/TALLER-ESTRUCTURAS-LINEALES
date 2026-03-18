package arreglos;

public class MainPares {

    public static void main(String[] args) {

        GeneradorPares generador = new GeneradorPares();
        ImpresorPares impresor = new ImpresorPares();

        int[] pares = generador.generarPares(100);

        System.out.println("En una sola línea:");
        impresor.imprimirUnaLinea(pares);

        System.out.println("------------------------------------------------------------");

        System.out.println("En 10 líneas:");
        impresor.imprimirEnLineas(pares);
    }
}