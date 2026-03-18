package arraylist;

public class ImpresorFrecuencias {

    public void imprimirTabla(int[] frecuencias) {
        System.out.println("Número | Frecuencia");

        for (int i = 1; i < frecuencias.length; i++) {
            System.out.println(i + "      | " + frecuencias[i]);
        }
    }
}