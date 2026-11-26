import java.util.Scanner;
/**
 * Ejercicio 05: "Generar una solución que permita ingresar jugadores de fútbol; 
*por cada jugador se debe solicitar:
*Nombre el jugador
*Posición en el campo de juego
*Edad
*Estatura
*El ciclo de ingreso de información deberá terminar cuando el usuario lo decida. 
*Se debe imprimir el siguiente reporte (usar una cadena de acumulación):"
* Listado de Jugadores
1. Alexander Dominguez -Arquero-, edad 32, estatura 1.95
2. Xavier Arreaga -Defensa-, edad 24, estatura 1.85
3. Moisés Caicedo -Mediocentro-, edad 19, estatura 1.88
4. Ángel Mena -Delantero-, edad 32, estatura 1.75
5. Michael Estrada -Delantero-, edad 27, estatura 1.93
Promedio de edades:  26.8
Promedio de estaturas: 1.87
 * @author José Paccha
 * @version 1.0
 */
public class Ejercicio05_EquipoFutbol {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int contador=1;
        double promEdad, promEst, totalEst=0, totalEdad=0;
        String resul= "";
        System.out.print("Cuantos jugadores va a ingresar: ");
        int cant= tcl.nextInt();
        tcl.nextLine();
        while (contador<=cant){
            System.out.println("Jugador "+ contador);
            System.out.print("Ingrese el nombre del jugador: ");
            String nombre = tcl.nextLine();
            System.out.print("Ingrese la posicion del jugador: ");
            String posicion = tcl.nextLine();
            System.out.print("Ingrese la edad del jugador: ");
            double edad = tcl.nextDouble();
            System.out.print("Ingrese la estatura del jugador: ");
            double estatura = tcl.nextDouble();
            tcl.nextLine();
            totalEdad+=edad;
            totalEst+=estatura;
            resul+= (contador+". "+ nombre + "  -" + posicion + "-," + " edad " + edad+", estatura "+estatura + "\n");
            contador++;
        }
        System.out.println("Listado de Jugadores");
        System.out.println(resul);
        promEdad=(totalEdad/cant);
        System.out.printf("El promedio de edades del equipo es: %.1f\n" , promEdad);
        promEst=(totalEst/cant);
        System.out.printf("El promedio de edades del equipo es: %.2f\n" , promEst);
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
Cuantos jugadores va a ingresar: 3
Jugador 1
Ingrese el nombre del jugador: Lionel Messi
Ingrese la posicion del jugador: Extremo Derecho
Ingrese la edad del jugador: 39
Ingrese la estatura del jugador: 1,65
Jugador 2
Ingrese el nombre del jugador: Neymar Junior
Ingrese la posicion del jugador: Extremo Izquierdo
Ingrese la edad del jugador: 38
Ingrese la estatura del jugador: 1,70
Jugador 3
Ingrese el nombre del jugador: Paulo Dybala
Ingrese la posicion del jugador: Mediocampista
Ingrese la edad del jugador: 38
Ingrese la estatura del jugador: 1,72
Listado de Jugadores
1. Lionel Messi  -Extremo Derecho-, edad 39.0, estatura 1.65
2. Neymar Junior  -Extremo Izquierdo-, edad 38.0, estatura 1.7
3. Paulo Dybala  -Mediocampista-, edad 38.0, estatura 1.72
El promedio de edades del equipo es: 38.3
El promedio de edades del equipo es: 1.68
BUILD SUCCESSFUL (total time: 1 minute 3 seconds)
 */