import java.util.Scanner;
/**
 * Ejercicio 04: "Realizar un programa Java que permita pedir por teclado el 
 * nombre de 5 empleados. Por cada empleado se debe solicitar el nombre, numero 
 * de días trabajados y costo del día trabajo. Calcular el valor a cancelar por 
 * la empresa para cada empleado. Presentar un reporte como el siguiente:"
 * NOMBRE	NUMERO DE DÍAS TRABAJADOS   COSTO DEL DÍA   CANTIDAD A CANCELAR
Nombre 1	10                          $2.5            $25
Nombre 2	11                          $2              $22
Nombre 3	9                           $3              $27
Nombre 4	5                           $4              $20
Nombre 5	12                          $2              $24
 * @author José Paccha
 * @version 1.0
 */
public class Ejercicio04_NominaEmpresa {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        double total;
        String resul = "";
        int cont;
        for (cont = 1; cont <= 5; cont++) {
            System.out.println("Trabajador " + cont);
            System.out.print("Ingrese el nombre del empleado: ");
            String nombre = tcl.nextLine();
            System.out.print("Ingrese el numero de dias trabajados: ");
            int diasTra = tcl.nextInt();
            System.out.print("Ingrese el costo del dia de trabajo: ");
            double costoDia = tcl.nextDouble();
            tcl.nextLine();
            total = costoDia * diasTra;
            resul += "Empleado " + cont + " :  "+ nombre + "   Dias trabajados: " + diasTra + "    Costo por dia: $" + costoDia + "     Total a pagar: $" + total + "\n";
        }
        System.out.println(resul);
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
Trabajador 1
Ingrese el nombre del empleado: Jose
Ingrese el numero de dias trabajados: 11
Ingrese el costo del dia de trabajo: 2,5
Trabajador 2
Ingrese el nombre del empleado: Paula
Ingrese el numero de dias trabajados: 6
Ingrese el costo del dia de trabajo: 3
Trabajador 3
Ingrese el nombre del empleado: Maria
Ingrese el numero de dias trabajados: 8
Ingrese el costo del dia de trabajo: 7,5
Trabajador 4
Ingrese el nombre del empleado: Carlos
Ingrese el numero de dias trabajados: 8
Ingrese el costo del dia de trabajo: 4,25
Trabajador 5
Ingrese el nombre del empleado: Paul
Ingrese el numero de dias trabajados: 10
Ingrese el costo del dia de trabajo: 5
Empleado 1 :  Jose   Dias trabajados: 11    Costo por dia: $2.5     Total a pagar: $27.5
Empleado 2 :  Paula   Dias trabajados: 6    Costo por dia: $3.0     Total a pagar: $18.0
Empleado 3 :  Maria   Dias trabajados: 8    Costo por dia: $7.5     Total a pagar: $60.0
Empleado 4 :  Carlos   Dias trabajados: 8    Costo por dia: $4.25     Total a pagar: $34.0
Empleado 5 :  Paul   Dias trabajados: 10    Costo por dia: $5.0     Total a pagar: $50.0
BUILD SUCCESSFUL (total time: 47 seconds)
 */