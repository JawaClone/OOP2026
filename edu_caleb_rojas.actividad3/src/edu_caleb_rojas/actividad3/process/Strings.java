package edu_caleb_rojas.actividad3.process;

/**
 * En esta clase se enfoca en los codigos en cadenas de texto los que son, palindromo, contar vocales, invertir cadenas y
 * demas.
 */
public class Strings {

    public static boolean esPalindromo(String s) {
        s = s.toLowerCase().replaceAll("[^a-z0-9]", "");
        int i = 0, j = s.length() - 1;
        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) return false;
            i++;
            j--;
        }
        return true;
    }

    public static int contarVocales(String s) {
        int vocales = 0;
        s = s.toLowerCase();
        for (char c : s.toCharArray()) {
            if (c=='a' || c=='e' || c=='i' || c=='o' || c=='u') vocales++;
        }
        return vocales;
    }

    public static String invertir(String s) {
        char[] arr = s.toCharArray();
        int i = 0, j = arr.length - 1;
        while (i < j) {
            char tmp = arr[i];
            arr[i] = arr[j];
            arr[j] = tmp;
            i++;
            j--;
        }
        return new String(arr);
    }


    public static int primeraPosicionChar(String s, char c) {
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == c) return i;
        }
        return -1;
    }
}