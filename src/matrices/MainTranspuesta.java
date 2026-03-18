package matrices;

public class MainTranspuesta {

    public static void main(String[] args) {

        MatrizPredeterminada creador = new MatrizPredeterminada();
        TranspuestaMatriz transpuestaCalc = new TranspuestaMatriz();
        ImpresorMatriz impresor = new ImpresorMatriz();

        
        int[][] matriz = creador.crearMatriz();

        System.out.println("Matriz original:");
        impresor.imprimir(matriz);

        
        int[][] transpuesta = transpuestaCalc.calcularTranspuesta(matriz);

        System.out.println("Matriz transpuesta:");
        impresor.imprimir(transpuesta);
    }
}