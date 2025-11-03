import java.util.Scanner;
/**
 *Ejercicio04 : Generar un algoritmo que permita calcular y mostrar el valor de
 * la planilla de teléfono de un casa. Se debe ingresar el costo por minutos, 
 * el número de minutos consumidos en el mes.
 * @author Alexi Yauri
 * @version 1.0
 */

public class Ejercicio04 {
    public static void main(String[] args) {       
        Scanner tcl = new Scanner(System.in);
        double costomin, minc, valorp;
        System.out.print("Deme el costo por minutos, minutos consumidos: ");
        costomin = tcl.nextDouble();
        minc = tcl.nextDouble();
        valorp = costomin * minc;
        System.out.println("El palor total de la planilla es: "+valorp);
    }
}

/**
 * run:
Deme el costo por minutos, minutos consumidos: 6 20
El palor total de la planilla es: 120.0
BUILD SUCCESSFUL (total time: 8 seconds)
 */