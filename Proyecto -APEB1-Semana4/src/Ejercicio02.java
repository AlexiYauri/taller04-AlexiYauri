import java.util.Scanner;
/**
 *Ejercicio02 : Generar un algoritmo que permite ingresar los gastos de tres 
 * hijos de un padre de familia; calcular y mostrar el total de gastos de los
 * hijos del padre de familia.
 * @author Alexi Yauri
 * @version 1.0
 */

public class Ejercicio02 {
    public static void main(String[] args) {       
        Scanner tcl = new Scanner(System.in);
        double gasto1, gasto2, gasto3;
        double respuesta;
        System.out.print("Deme los gastos de los tres hijos: ");
        gasto1 = tcl.nextInt();
        gasto2 = tcl.nextInt();
        gasto3 = tcl.nextInt();
        respuesta = gasto1 + gasto2 + gasto3;
        System.out.println("El gasto total entre "+gasto1+" "+gasto2+" "+gasto3+" es: " +respuesta);
        
        
    }
}

/**
 * run:
Deme los gastos de los tres hijos: 9 8 4
El gasto total entre 9 8 4 es: 21.0
BUILD SUCCESSFUL (total time: 19 seconds)
 */
       