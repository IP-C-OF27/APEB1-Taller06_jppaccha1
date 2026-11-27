import java.util.Scanner;
/**
 * Ejercicio 08: "Generar e imprimir la siguiente serie y su sumatoria:"
 * sumatoria = -(1/1)+(1/2)-(1/3)+(1/4)-(1/5)+(1/6)-(1/7)+(1/8)-(1/9)+(1/10)
 * @author José Paccha
 * @version 1.0
 */
public class Ejercicio08_SerieNumerica3 {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int cont = 1;
        double sumatoria = 0;
        while (cont <= 10) {
            if (cont % 2 == 0) {
                System.out.print("+1/" + cont + " ");
                sumatoria = sumatoria + (1.0 / cont);
            } else {
                System.out.print("-1/" + cont + " ");
                sumatoria = sumatoria - (1.0 / cont);
            }
            cont++;
        }
        System.out.printf("\nSumatoria = %.2f\n" , sumatoria);
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
-1/1 +1/2 -1/3 +1/4 -1/5 +1/6 -1/7 +1/8 -1/9 +1/10 
Sumatoria = -0,65
BUILD SUCCESSFUL (total time: 0 seconds)
 */