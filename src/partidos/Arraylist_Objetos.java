package partidos;

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class Arraylist_Objetos {

    private static final String NOMBREFICHERO = "src/partidos/PartidoLiga.txt";

    public static void main(String[] args) {

        ArrayList<PartidoFutbol> partidos = new ArrayList<>();

        File fichero = new File(NOMBREFICHERO);
        Scanner s = null;

        try {
            s = new Scanner(fichero);

            while (s.hasNext()) {

                String linea = s.nextLine();
                String[] cortarString = linea.split("::");

                PartidoFutbol partido = new PartidoFutbol();

                partido.setEquipoLocal(cortarString[0]);
                partido.setEquipoVisitante(cortarString[1]);
                partido.setGolesLocal(Integer.parseInt(cortarString[2]));
                partido.setGolesVisitante(Integer.parseInt(cortarString[3]));

                partidos.add(partido);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("*** Resultados de los partidos ***");
        for (PartidoFutbol partido : partidos) {
            System.out.println(partido);
        }

       
        System.out.println("--- Partidos donde ganó el visitante ---");
        for (PartidoFutbol p : partidos) {
            if (p.getGolesVisitante() > p.getGolesLocal()) {
                System.out.println(p);
            }
        }

        
        int contadorBarcelona = 0;
        for (PartidoFutbol p : partidos) {

            if (p.getEquipoLocal().equalsIgnoreCase("Barcelona") &&
                p.getGolesLocal() > p.getGolesVisitante()) {
                contadorBarcelona++;
            }

            if (p.getEquipoVisitante().equalsIgnoreCase("Barcelona") &&
                p.getGolesVisitante() > p.getGolesLocal()) {
                contadorBarcelona++;
            }
        }

        System.out.println("\nBarcelona ganó: " + contadorBarcelona + " veces");

        
        int contadorLocal = 0;
        for (PartidoFutbol p : partidos) {
            if (p.getGolesLocal() > p.getGolesVisitante()) {
                contadorLocal++;
            }
        }

        System.out.println("Victorias del equipo local: " + contadorLocal);

       
        partidos.removeIf(p -> !p.esEmpate());

        System.out.println("--- Partidos que son empate ---");
        for (PartidoFutbol p : partidos) {
            System.out.println(p);
        }
    }
}