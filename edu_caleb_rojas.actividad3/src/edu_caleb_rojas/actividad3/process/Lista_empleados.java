package edu_caleb_rojas.actividad3.process;
import edu_caleb_rojas.actividad3.models.Empleado;
import java.util.*;

/**
 * Se enfoca esta clase en todos los codigos que estan enfocados en las listas de empleados
 */
public class Lista_empleados {

    public static Empleado maxSalario(List<Empleado> empleados) {
        if (empleados.isEmpty()) return null;
        Empleado max = empleados.get(0);
        for (Empleado e : empleados) {
            if (e.getSalario() > max.getSalario()) max = e;
        }
        return max;
    }

    public static int edadMasComun(List<Empleado> empleados) {
        Map<Integer,Integer> freq = new HashMap<>();
        for (Empleado e : empleados) {
            freq.put(e.getEdad(), freq.getOrDefault(e.getEdad(), 0) + 1);
        }
        int mejorEdad = -1, maxF = 0;
        for (Map.Entry<Integer,Integer> entry : freq.entrySet()) {
            if (entry.getValue() > maxF) {
                maxF = entry.getValue();
                mejorEdad = entry.getKey();
            }
        }
        return mejorEdad;
    }

    public static double promedioEdad(List<Empleado> empleados) {
        if (empleados.isEmpty()) return 0;
        int suma = 0;
        for (Empleado e : empleados) suma += e.getEdad();
        return (double) suma / empleados.size();
    }

    public static double promedioSalario(List<Empleado> empleados) {
        if (empleados.isEmpty()) return 0;
        double suma = 0;
        for (Empleado e : empleados) suma += e.getSalario();
        return suma / empleados.size();
    }

    public static double promedioEdadMas25K(List<Empleado> empleados) {
        int sumaEdad = 0, count = 0;
        for (Empleado e : empleados) {
            if (e.getSalario() > 25000) {
                sumaEdad += e.getEdad();
                count++;
            }
        }
        return count == 0 ? 0 : (double) sumaEdad / count;
    }

    public static List<Empleado> menoresDe25(List<Empleado> empleados) {
        List<Empleado> res = new ArrayList<>();
        for (Empleado e : empleados) {
            if (e.getEdad() < 25) res.add(e);
        }
        return res;
    }

    public static int contarDeptoSistemas(List<Empleado> empleados) {
        int c = 0;
        for (Empleado e : empleados) {
            if ("sistemas".equalsIgnoreCase(e.getDepartamento())) c++;
        }
        return c;
    }

    public static Empleado maxSalarioMayor30(List<Empleado> empleados) {
        Empleado max = null;
        double maxSal = -1;
        for (Empleado e : empleados) {
            if (e.getEdad() > 30 && e.getSalario() > maxSal) {
                maxSal = e.getSalario();
                max = e;
            }
        }
        return max;
    }

    public static Empleado menorSalarioEdadMenosComun(List<Empleado> empleados) {
        if (empleados.isEmpty()) return null;
        Map<Integer,Integer> freq = new HashMap<>();
        for (Empleado e : empleados) {
            freq.put(e.getEdad(), freq.getOrDefault(e.getEdad(), 0) + 1);
        }
        int minF = Integer.MAX_VALUE;
        for (int f : freq.values()) {
            if (f < minF) minF = f;
        }
        Empleado mejor = null;
        double minSal = Double.MAX_VALUE;
        for (Empleado e : empleados) {
            if (freq.get(e.getEdad()) == minF && e.getSalario() < minSal) {
                minSal = e.getSalario();
                mejor = e;
            }
        }
        return mejor;
    }
}
