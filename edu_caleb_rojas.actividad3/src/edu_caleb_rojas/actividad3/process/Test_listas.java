package edu_caleb_rojas.actividad3.process;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class Test_listas {

    @Test
    void moverCerosDerecha_debeMoverCerosAlFinal() {
        List<Integer> entrada = Arrays.asList(0, 2, 1, 4, 0, 2);
        List<Integer> esperado = Arrays.asList(2, 1, 4, 2, 0, 0);

        List<Integer> resultado = Lista_ceros.moverCerosDerecha(entrada);

        assertEquals(esperado, resultado);
    }

    @Test
    void contarPares_debeContarParesCorrectamente() {
        List<Integer> entrada = Arrays.asList(3, 4, 5, 7, 6);

        int resultado = Lista_ceros.contarPares(entrada);

        assertEquals(2, resultado);   // {4, 6} son pares
    }
}
