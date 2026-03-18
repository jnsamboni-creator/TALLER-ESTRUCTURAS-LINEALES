package arreglos;

public class BuscadorMinMax {

    public int encontrarMin(int[] arreglo) {
        int min = arreglo[0];

        for (int num : arreglo) {
            if (num < min) {
                min = num;
            }
        }

        return min;
    }

    public int encontrarMax(int[] arreglo) {
        int max = arreglo[0];

        for (int num : arreglo) {
            if (num > max) {
                max = num;
            }
        }

        return max;
    }
}