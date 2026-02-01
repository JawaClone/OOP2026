package edu_caleb_rojas.actividad3.process;

import edu_caleb_rojas.actividad3.models.Empleado;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class Test_lista_empleados {

    private List<Empleado> crearEmpleadosDemo() {
        return Arrays.asList(
                new Empleado("Ana", 25, 30000, "sistemas"),
                new Empleado("Bob", 30, 40000, "RRHH"),
                new Empleado("Luis", 25, 26000, "sistemas"),
                new Empleado("Carla", 35, 50000, "sistemas"),
                new Empleado("Diana", 20, 20000, "ventas")
        );
    }

    @Test
    void maxSalario_debeEncontrarEmpleadoConMayorSalario() {
        List<Empleado> empleados = crearEmpleadosDemo();

        Empleado resultado = Lista_empleados.maxSalario(empleados);

        assertNotNull(resultado);
        assertEquals(50000, resultado.getSalario(), 0.001);
        assertEquals("Carla", resultado.getNombre());
    }

    @Test
    void edadMasComun_debeEncontrarEdadMasRepetida() {
        List<Empleado> empleados = crearEmpleadosDemo();

        int resultado = Lista_empleados.edadMasComun(empleados);

        assertEquals(25, resultado);
    }

    @Test
    void promedioEdad_debeCalcularPromedioCorrecto() {
        List<Empleado> empleados = crearEmpleadosDemo();

        double resultado = Lista_empleados.promedioEdad(empleados);

        // edades: 25,30,25,35,20  -> promedio = 27
        assertEquals(27.0, resultado, 0.001);
    }

    @Test
    void promedioSalario_debeCalcularPromedioCorrecto() {
        List<Empleado> empleados = crearEmpleadosDemo();

        double resultado = Lista_empleados.promedioSalario(empleados);

        // salarios: 30000 + 40000 + 26000 + 50000 + 20000 = 166000 / 5 = 33200
        assertEquals(33200.0, resultado, 0.001);
    }

    @Test
    void promedioEdadMas25K_debeCalcularSoloMayoresA25K() {
        List<Empleado> empleados = crearEmpleadosDemo();

        double resultado = Lista_empleados.promedioEdadMas25K(empleados);

        // >25K: Ana(25), Bob(30), Luis(25), Carla(35) -> promedio edad = 28.75
        assertEquals(28.75, resultado, 0.001);
    }

    @Test
    void menoresDe25_debeFiltrarMenoresDe25() {
        List<Empleado> empleados = crearEmpleadosDemo();

        List<Empleado> resultado = Lista_empleados.menoresDe25(empleados);

        // menores de 25: Luis(25 no entra), Diana(20)
        assertEquals(1, resultado.size());
        assertEquals("Diana", resultado.get(0).getNombre());
    }

    @Test
    void contarDeptoSistemas_debeContarSoloSistemas() {
        List<Empleado> empleados = crearEmpleadosDemo();

        int resultado = Lista_empleados.contarDeptoSistemas(empleados);

        // Ana, Luis, Carla -> 3
        assertEquals(3, resultado);
    }

    @Test
    void maxSalarioMayor30_debeEncontrarMayorSalarioConMasDe30() {
        List<Empleado> empleados = crearEmpleadosDemo();

        Empleado resultado = Lista_empleados.maxSalarioMayor30(empleados);

        assertNotNull(resultado);
        assertEquals("Carla", resultado.getNombre());
        assertEquals(50000, resultado.getSalario(), 0.001);
    }

    @Test
    void menorSalarioEdadMenosComun_debeEncontrarCorrecto() {
        List<Empleado> empleados = crearEmpleadosDemo();

        Empleado resultado = Lista_empleados.menorSalarioEdadMenosComun(empleados);

        // Edades: 25(x2), 30, 35, 20 -> menos comunes: 30,35,20 (freq 1)
        // salarios de esas edades: 40000(Bob-30), 50000(Carla-35), 20000(Diana-20) -> menor salario = Diana
        assertNotNull(resultado);
        assertEquals("Diana", resultado.getNombre());
        assertEquals(20000, resultado.getSalario(), 0.001);
    }
}
