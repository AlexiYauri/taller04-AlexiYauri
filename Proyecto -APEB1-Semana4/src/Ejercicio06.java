import java.util.Scanner;
/**
 *Ejercicio06 : Generar un solución que permita calcular y mostrar el pago 
 * mensual de un préstamo de 1 año de plazo. Se debe ingresar el monto del 
 * préstamo y el interés mensual a cobrar.
 * @author Alexi Yauri
 * @version 1.0
 */

public class Ejercicio06 {
    public static void main(String[] args) {       
        Scanner tcl = new Scanner(System.in);
        int montop;
        double tasain;
        double pago;
        System.out.println("Ingrese el monto del prestamo: ");
        montop = tcl.nextInt();
        System.out.println("Ingrese la tasa de interes mensual: ");
        tasain = tcl.nextDouble();
        pago = ((montop * (tasain/100)) + (montop)) /12;
        System.out.println("Los pagos mensuales son: "+pago);
        
               
    }
}

/**
 * run:
Ingrese el monto del prestamo: 
8000
Ingrese la tasa de interes mensual: 
2
Los pagos mensuales son: 680.0
BUILD SUCCESSFUL (total time: 4 seconds)
 */