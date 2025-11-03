
import java.util.Scanner;

/**
 * Ejercicio07 : Generar un algoritmo que permita calcular y mostrar el valor a
 * cancelar de una planilla de luz. Se debe ingresar el valor de costo por
 * kilovatio/hora y el número de kilovatios consumidos en el mes. Si el usuario
 * tiene edad mayor a 65 años, se debe descontar el 10%.
 *
 * @author Alexi Yauri
 * @version 1.0
 */

public class Ejercicio07 {

    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int edad;
        double costo, nrokc, respuesta;
        System.out.print("Ingrese la edad de la persona: ");
        edad = tcl.nextInt();
        System.out.print("Ingrese el costo y el numero de kilovatios consumidos: ");
        costo = tcl.nextDouble();
        nrokc = tcl.nextDouble();
        respuesta = costo * nrokc;
        if (edad > 65) {
            System.out.println("Se le otorgara un descuento por lo que el valor "
                    + "total a pagar es: " +(respuesta - (respuesta * (10.0 / 100))));
        } else {
            System.out.println("El valor total a pagar es: " +respuesta);
        }
    }
}

/**
 * run:
Ingrese la edad de la persona: 25
Ingrese el costo y el numero de kilovatios consumidos: 3 30
El valor total a pagar es: 90.0
BUILD SUCCESSFUL (total time: 9 seconds)
*run:
Ingrese la edad de la persona: 69
Ingrese el costo y el numero de kilovatios consumidos: 3 30
Se le otorgara un descuento por lo que el valor total a pagar es: 81.0
BUILD SUCCESSFUL (total time: 18 seconds)
 */
