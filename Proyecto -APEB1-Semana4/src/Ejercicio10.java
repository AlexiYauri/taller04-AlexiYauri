import java.util.Scanner;
/**
 *Ejercicio10 : El programa debe calcular el área del polígono. La figura se 
 * compone de un cuadrado perfecto (A), tres triángulos rectángulos iguales 
 * (B, C, E), cuya base mide lo mismo que uno de los lados del cuadrado, y un 
 * rectángulo (D) cuyo ancho mide lo mismo que uno de los lados del cuadrado, 
 * mientras que la altura mide lo mismo que la altura de los triángulos. Se 
 * pide que haga un programa que calcule el área total.
 * @author Alexi Yauri
 * @version 1.0
 */

public class Ejercicio10 {
    public static void main(String[] args) {       
        Scanner tcl = new Scanner(System.in);
        double ladoc, alturat;
        double areac, areat, arear, area_total;
        System.out.println("Ingrese el valor del lado del cuadrado: ");
        ladoc = tcl.nextDouble();
        System.out.println("Ingrese la altura del triangulo rectangulo: ");
        alturat = tcl.nextDouble();
        areac = ladoc * ladoc;
        areat = (ladoc * alturat) * 3;
        arear = ladoc * alturat;
        area_total = areac + areat + arear;
        System.out.println("El area total del poligono es: " +area_total);
    }
}

/**
 * run:
Ingrese el valor del lado del cuadrado: 
5
Ingrese la altura del triangulo rectangulo: 
2
El area total del poligono es: 65.0
BUILD SUCCESSFUL (total time: 14 seconds)
 */