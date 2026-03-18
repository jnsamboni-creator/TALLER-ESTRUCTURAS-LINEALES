package arreglos;

public class ImpresorPares {

    
    public void imprimirUnaLinea(int[] arreglo) {
        for (int num : arreglo) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    
    public void imprimirEnLineas(int[] arreglo) {
        int linea = 1;

        for (int i = 0; i < arreglo.length; i++) {

            if (i % 10 == 0) {
                System.out.print("\nLínea " + linea + ": ");
                linea++;
            }

            System.out.print(arreglo[i] + " ");
        }
        System.out.println();
    }
}