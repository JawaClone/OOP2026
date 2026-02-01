package edu_caleb_rojas.actividad3.process;
/**
 * En esta clase hace que todos los codigos enfocados en listas de numeros myeva los ceros y cuente los pares.
 */

import java.util.ArrayList;
import java.util.List;

public class Lista_ceros {
    public static List<Integer> moverCerosDerecha(List<Integer> lista) {
        List<Integer> noCeros = new ArrayList<>();
        int countCeros = 0;
        for (int n : lista) {
            if (n != 0) {
                noCeros.add(n);
            } else {
                countCeros++;
            }
        }
        for (int i = 0; i < countCeros; i++) {
            noCeros.add(0);
        }
        return noCeros;
    }

    public static int contarPares(List<Integer> lista) {
        int pares = 0;
        for (int n : lista) {
            if (n % 2 == 0) {
                pares++;
            }
        }
        return pares;
    }
}