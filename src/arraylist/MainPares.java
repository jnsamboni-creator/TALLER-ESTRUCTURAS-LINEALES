package arraylist;

import java.util.ArrayList;
import java.util.Scanner;

public class MainPares {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        GeneradorPares generador = new GeneradorPares();
        OperacionesLista operaciones = new OperacionesLista();
        ImpresorLista impresor = new ImpresorLista();

        ArrayList<Integer> lista = generador.generarPares();

        
        System.out.println("Lista inicial:");
        impresor.imprimirListaEnteros(lista);

        
        System.out.print("Ingrese un número para insertar: ");
        int numeroInsertar = scanner.nextInt();

        operaciones.insertarOrdenado(lista, numeroInsertar);

        System.out.println("Lista después de insertar:");
        impresor.imprimirListaEnteros(lista);

        

        System.out.print("Ingrese un número para eliminar: ");
        int numeroEliminar = scanner.nextInt();

        boolean eliminado = operaciones.eliminarNumero(lista, numeroEliminar);

        if (eliminado) {
            System.out.println("Número eliminado correctamente.");
        } else {
            System.out.println("El número no se encontró.");
        }

        

        System.out.println("Lista final:");
        impresor.imprimirListaEnteros(lista);

        scanner.close();
    }
}