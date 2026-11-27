import java.util.Scanner;
/**
 * Ejercicio 07: "Factura de compras: Una empresa de comercialización de 
computadoras realiza el proceso de venta haciendo un descuento por tipo de cliente:
Si es cliente tipo 1 hay un descuento del 10%
Si es cliente tipo 2 hay un descuento del 20%
En caso que sea otro tipo de cliente, no hay descuento.
Generar un proceso que permita ingresar 7 ventas: por cada venta preguntar los 
siguiente datos:
Nombre del cliente
Costo de la computadora (solo se vende una computadora por transacción)
Tipo de cliente
Presentar el siguiente reporte:
Cliente tipo 1, compra computadora con precio $100"
 * @author José Paccha
 * @version 1.0
 */
import java.util.Scanner;

/**
 * Ejercicio 07: "Factura de compras"
 * @author José Paccha
 * @version 1.0
 */
public class Ejercicio07_FacturaCompras {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int cont;
        String resul = "";
        double desc, total;
        for (cont=1; cont<=7; cont ++){
            System.out.println("Cliente " +cont );
            System.out.print("Nombre del cliente: ");
            String nombre = tcl.nextLine();
            System.out.print("Costo de la computadora: ");
            double costo = tcl.nextDouble();
            System.out.print("Tipo de cliente: ");
            int tipo = tcl.nextInt();
            tcl.nextLine();
            switch (tipo){
                case 1:
                    desc = 0.10;
                    break;
                case 2:
                    desc = 0.20;
                    break;
                default:
                    desc = 0;
                    break;
            }
            total = costo - (costo * desc);
            resul += (cont + ". Cliente: " + nombre + " Tipo: " + tipo 
                    + " Precio del computador: $" + costo + " Descuento: " 
                    + (desc * 100) + "%"  + " Precio Final: $" + total + "\n");
        }
        System.out.println("REPORTE");
        System.out.println(resul);
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
Cliente 1
Nombre del cliente: Jose
Costo de la computadora: 150
Tipo de cliente: 1
Cliente 2
Nombre del cliente: Carlos
Costo de la computadora: 200
Tipo de cliente: 2
Cliente 3
Nombre del cliente: Maria
Costo de la computadora: 450
Tipo de cliente: 3
Cliente 4
Nombre del cliente: Pedro
Costo de la computadora: 975,5
Tipo de cliente: 1
Cliente 5
Nombre del cliente: Sofia
Costo de la computadora: 1200,52
Tipo de cliente: 2
Cliente 6
Nombre del cliente: Juan
Costo de la computadora: 600
Tipo de cliente: 1
Cliente 7
Nombre del cliente: Jhon
Costo de la computadora: 379
Tipo de cliente: 5
REPORTE
1. Cliente: Jose Tipo: 1 Precio del computador: $150.0 Descuento: 10.0% Precio Final: $135.0
2. Cliente: Carlos Tipo: 2 Precio del computador: $200.0 Descuento: 20.0% Precio Final: $160.0
3. Cliente: Maria Tipo: 3 Precio del computador: $450.0 Descuento: 0.0% Precio Final: $450.0
4. Cliente: Pedro Tipo: 1 Precio del computador: $975.5 Descuento: 10.0% Precio Final: $877.95
5. Cliente: Sofia Tipo: 2 Precio del computador: $1200.52 Descuento: 20.0% Precio Final: $960.41
6. Cliente: Juan Tipo: 1 Precio del computador: $600.0 Descuento: 10.0% Precio Final: $540.0
7. Cliente: Jhon Tipo: 5 Precio del computador: $379.0 Descuento: 0.0% Precio Final: $379.0
BUILD SUCCESSFUL (total time: 1 minute 44 seconds)
 */