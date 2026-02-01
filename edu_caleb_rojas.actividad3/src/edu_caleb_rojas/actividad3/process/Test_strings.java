package edu_caleb_rojas.actividad3.process;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Test_strings {

    @Test
    void esPalindromo_debeDetectarNoPalindromo() {
        boolean resultado = Strings.esPalindromo("hola mundo");
        assertFalse(resultado);
    }

    @Test
    void esPalindromo_debeDetectarPalindromoSimple() {
        boolean resultado = Strings.esPalindromo("ana");
        assertTrue(resultado);
    }

    @Test
    void contarVocales_debeContarVocalesCorrectamente() {
        int resultado = Strings.contarVocales("hola");
        assertEquals(2, resultado); // 'o' y 'a'
    }

    @Test
    void invertir_debeInvertirCadena() {
        String resultado = Strings.invertir("hola");
        assertEquals("aloh", resultado);
    }

    @Test
    void primeraPosicionChar_debeEncontrarPosicion() {
        int resultado = Strings.primeraPosicionChar("hola", 'o');
        assertEquals(1, resultado); // h(0) o(1) l(2) a(3)
    }

    @Test
    void primeraPosicionChar_debeDevolverMenosUnoSiNoExiste() {
        int resultado = Strings.primeraPosicionChar("hola", 'r');
        assertEquals(-1, resultado);
    }
}
