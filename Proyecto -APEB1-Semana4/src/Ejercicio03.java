import java.util.Scanner;
/**
 *Ejercicio03 : Se desea desarrollar un algoritmo que permita mostrar la tabla 
 * de multiplicar de un número ingresado por el usuario; solo en el caso que el 
 * valor del número esté entre 2 y 6. No use aún, ciclos repetitivos.
 * @author Alexi Yauri
 * @version 1.0
 */

public class Ejercicio03 {
    public static void main(String[] args) {       
        Scanner tcl = new Scanner(System.in);
        int tabla;
        System.out.print("Que tabla deseas? (2-6): ");
        tabla = tcl.nextInt();
        if ((tabla >= 2) && (tabla <= 6))
        {//Inicio del si
            System.out.println(tabla + "*" + 1 + "=" + (tabla*1));
            System.out.println(tabla + "*" + 2 + "=" + (tabla*2));
            System.out.println(tabla + "*" + 3 + "=" + (tabla*3));
            System.out.println(tabla + "*" + 4 + "=" + (tabla*4));
            System.out.println(tabla + "*" + 5 + "=" + (tabla*5));
            System.out.println(tabla + "*" + 6 + "=" + (tabla*6));
            System.out.println(tabla + "*" + 7 + "=" + (tabla*7));
            System.out.println(tabla + "*" + 8 + "=" + (tabla*8));
            System.out.println(tabla + "*" + 9 + "=" + (tabla*9));
            System.out.println(tabla + "*" + 10 + "=" + (tabla*10));
            System.out.println(tabla + "*" + 11 + "=" + (tabla*11));
            System.out.println(tabla + "*" + 12 + "=" + (tabla*12));
            }//Fin del si
        else
        {
            System.out.println("ERRORRRRRRRR");
            System.out.println("No te puedo presentar esa tabla");
            }
        }
        
    }

/**
 * run:
Que tabla deseas? (2-6): 4
4*1=4
4*2=8
4*3=12
4*4=16
4*5=20
4*6=24
4*7=28
4*8=32
4*9=36
4*10=40
4*11=44
4*12=48
BUILD SUCCESSFUL (total time: 4 seconds)
* run:
Que tabla deseas? (2-6): 7
ERRORRRRRRRR
No te puedo presentar esa tabla
BUILD SUCCESSFUL (total time: 5 seconds)
 */