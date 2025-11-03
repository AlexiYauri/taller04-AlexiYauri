import java.util.Scanner;
/**
 *Ejercicio05 : Generar un algoritmo que permita calcular y mostrar el costos
 * de una computadora de escritorio. La misma es comprada por partes; CPU, 
 * teclado, pantalla, ratón.
 * @author Alexi Yauri
 * @version 1.0
 */

public class Ejercicio05 {
    public static void main(String[] args) {       
        Scanner tcl = new Scanner(System.in);
        double cpu, teclado, pantalla, raton, total;
        System.out.println("Ingrese el precio del cpu, teclado, pantalla y raton: ");
        cpu = tcl.nextDouble();
        teclado = tcl.nextDouble();
        pantalla = tcl.nextDouble();
        raton = tcl.nextDouble();
        total = cpu + teclado + pantalla + raton;
        System.out.println("El precio total de la computadora es: "+total);
    }
}

/**
 * run:
Ingrese el precio del cpu, teclado, pantalla y raton: 
100
30
100
25
El precio total de la computadora es: 255.0
BUILD SUCCESSFUL (total time: 41 seconds)
 */