import java.util.Scanner;
/**
 * Ejercicio 06: "Generar un programa Java que permita ingresar 4 estudiantes; 
 * por cada uno de ellos ingresar el nombre del estudiante, el promedio de ciclo. 
 * Presentar el siguiente reporte"
NOMBRE DEL ESTUDIANTE	PROMEDIO	ESTADO
Estudiante 1            10              Aprobado
Estudiante 2            6.9             Reprobado
Estudiante 3            7               Aprobado
Estudiante 4            5               Reprobado
* Atención: con base al valor del promedio, usted debe asignar en cada registro 
el ESTADO de: Aprobado o Reprobado. (Nota: se reprueba cuando la nota es menor a 7 pts.)
 * @author José Paccha
 * @version 1.0
 */
public class Ejercicio06_ReporteNotas {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String resul= "", estado;
        int cont;
        for (cont=1; cont<=4; cont++){
        System.out.println("Estudiante "+ cont);
        System.out.print("Ingrese el nombre del estudiante: ");
        String nombre= tcl.nextLine();
        System.out.print("Ingrese el promedio de ciclo: ");
        double prom = tcl.nextDouble();
        tcl.nextLine();
        if (prom>=7)
            estado = "APROBADO";
        else
            estado="REPROBADO";
        resul+= (cont+ ". Nombre "+ nombre + "  Promedio: " + prom + "  Estado: " + estado+ "\n");
        }
        System.out.println(resul);
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
Estudiante 1
Ingrese el nombre del estudiante: Jose
Ingrese el promedio de ciclo: 8,32
Estudiante 2
Ingrese el nombre del estudiante: Alejandro
Ingrese el promedio de ciclo: 7,31
Estudiante 3
Ingrese el nombre del estudiante: David
Ingrese el promedio de ciclo: 6,54
Estudiante 4
Ingrese el nombre del estudiante: Carla
Ingrese el promedio de ciclo: 6,99
1. Nombre Jose  Promedio: 8.32  Estado: APROBADO
2. Nombre Alejandro  Promedio: 7.31  Estado: APROBADO
3. Nombre David  Promedio: 6.54  Estado: REPROBADO
4. Nombre Carla  Promedio: 6.99  Estado: REPROBADO
BUILD SUCCESSFUL (total time: 46 seconds)
 */