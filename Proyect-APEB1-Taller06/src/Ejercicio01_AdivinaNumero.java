import java.util.Scanner;
import java.util.Random;
/**
 * Ejercicio 01: "Adivina un número: Dada la dinámica de juego computacional, 
 * programar una solución que genere un número entero aleatorio entre 1-N, y 
 * solicite al usuario lo adivine; dé pistas si es que el usuario falla, 
 * advirtiendo la cantidad de intentos restantes. Si es que no logra adivinar, 
 * muestre el mensaje "GAME OVER"."
 * @author José Paccha
 * @version 1.0
 */
public class Ejercicio01_AdivinaNumero {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in); 
        Random ale = new Random();
        int numAle = ale.nextInt(21);
        int numAdiv = 0;
        int intentos;
        System.out.print("Cuantos intentos desea: ");
        intentos = tcl.nextInt();
        System.out.print("Adivina un numero entre 0 - 20: ");    
        while(intentos>0){
            numAdiv = tcl.nextInt();
            if (numAle == numAdiv){
                System.out.println("BIEN Adivinaste!!!");
            break;}
            else
                if (numAle > numAdiv){
                    System.out.println("MAL el numero es mayor, ahora tienes: " + (intentos-1) +" intentos");
                }
                else{
                    System.out.println("MAL el numero es menor, ahora tienes: " + (intentos-1) +" intentos");
                }     
            intentos --;
        }
        if( numAdiv != numAle){
            System.out.println("GAME OVER");
            System.out.println("El numero era: " + numAle);
        }
    }
} 
/***
 * EVIDENCIA DEL RUN:
 * run:
Cuantos intentos desea: 2
Adivina un numero entre 0 - 20: 10
MAL el numero es mayor, ahora tienes: 1 intentos
15
MAL el numero es menor, ahora tienes: 0 intentos
GAME OVER
El numero era: 12
 */