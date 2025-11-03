import java.util.Scanner;
/**
 *Ejercicio01 : Generar un algoritmo que permite calcular y presentar el área de
 * un triángulo. Los datos deben ser pedidos al usuario.
 * @author Alexi Yauri
 * @version 1.0
 */

public class Ejercicio01 {
    public static void main(String[] args) {       
        Scanner tcl = new Scanner(System.in);
        double base, altura, area;
        System.out.print("Demme la base y altura del triangulo: ");
        base = tcl.nextDouble();
        altura = tcl.nextDouble();
        area = (base * altura) / 2;
        System.out.println("El area del triangulo es: " +area);
    }
}

/**
 * run:
Demme la base y altura del triangulo: 5 4 
El area del triangulo es: 10.0
BUILD SUCCESSFUL (total time: 7 seconds)  
 */