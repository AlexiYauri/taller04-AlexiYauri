
import java.util.Scanner;

/**
 * Ejercicio08 : Se debe generar una solución que permita calcular y mostrar el
 * valor total a pagar mensual de servicios digitales de una persona. Los
 * servicios digitales son: netflix, youtube premium, dropbox, spotify. Si la
 * persona es menor a 30 años se descuenta el 20% del total mensual.
 *
 * @author Alexi Yauri
 * @version 1.0
 */
public class Ejercicio08 {

    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int edad;
        double netflix, youtube, dropbox, spotify, respuesta;
        System.out.print("Ingrese la edad de la persona: ");
        edad = tcl.nextInt();
        System.out.print("Ingrese el valor de los servicios digitales a los "
                + "que esta suscrito: ");
        netflix = tcl.nextDouble();
        youtube = tcl.nextDouble();
        dropbox = tcl.nextDouble();
        spotify = tcl.nextDouble();
        respuesta = netflix + youtube + dropbox + spotify;
        if (edad < 30) {
            System.out.println("Se le dara un descuento por lo que el total a "
                    + "pagar mensualmente es: " + (respuesta - (respuesta
                    * (20.0 / 100))));
        } else {
            System.out.println("El valor total a pagar por todos los servicios "
                    + "es: " + respuesta);
        }
    }
}

/**
 * run: 
Ingrese la edad de la persona: 40 
Ingrese el valor de los servicios digitales a los que esta suscrito: 10 15 6 4 
El valor total a pagar por todos los servicios es: 35.0 
BUILD SUCCESSFUL (total time: 24 seconds) 
 * run: 
Ingresela edad de la persona: 25
Ingrese el valor de los servicios digitales a los que esta suscrito: 10 15 6 4
Se le dara un descuento por lo que el total a pagar es: 28.0 
BUILD SUCCESSFUL (total time: 20 seconds)
 */
