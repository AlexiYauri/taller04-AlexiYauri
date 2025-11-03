
import java.util.Scanner;

/**
 * Ejercicio09 : Desarrolle una solución que determine el estado académico de
 * una persona estudiante en una asignatura universitaria a partir de una
 * calificación de evaluación continua, una calificación de examen final y un
 * porcentaje de asistencia. La regla institucional establece que: La asistencia
 * mínima debe alcanzarse para ser evaluado Existe una nota mínima en el examen
 * final, y La nota final se calcula combinando evaluación continua y examen
 * final.
 *
 * @author Alexi Yauri
 * @version 1.0
 */

public class Ejercicio09 {

    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        double evaluacion, examenf, asistencia, respuesta;
        double min_asistencia = 60;
        double min_notaexamenf = 7;
        System.out.print("Ingrese el porcentaje de asistencias: ");
        asistencia = tcl.nextDouble();
        if (asistencia < min_asistencia) {
            System.out.println("El estudiante no puede ser evaluado: (" + asistencia + "%)");
            return;
        }
        System.out.print("Ingrese la calificacion del examen final: ");
        examenf = tcl.nextDouble();
        if (examenf < min_notaexamenf) {
            System.out.println("Reprobado por baja calififcacion en el examen final: " + examenf);
            return;
        }
        System.out.print("Ingrese la calificacion de la evaluacion continua: ");
        evaluacion = tcl.nextDouble();
        respuesta = (evaluacion + examenf) / 2;
        if (respuesta < 4) {
            System.out.println("Reprobado: " + respuesta);
        } else if (respuesta < 7) {
            System.out.println("Supletorio: " + respuesta);
        } else {
            System.out.println("Aprobado: " + respuesta);
        }
    }
}
                    
/**
 * run:
Ingrese el porcentaje de asistencias: 50
El estudiante no puede ser evaluado: (50.0%)
BUILD SUCCESSFUL (total time: 4 seconds)
* run:
Ingrese el porcentaje de asistencias: 90
Ingrese la calificacion del examen final: 5
Reprobado por baja calififcacion en el examen final: 5.0
BUILD SUCCESSFUL (total time: 5 seconds)
* run:
Ingrese el porcentaje de asistencias: 90
Ingrese la calificacion del examen final: 7
Ingrese la calificacion de la evaluacion continua: 0
Reprobado: 3.5
BUILD SUCCESSFUL (total time: 24 seconds)
* run:
Ingrese el porcentaje de asistencias: 90
Ingrese la calificacion del examen final: 7
Ingrese la calificacion de la evaluacion continua: 6
Supletorio: 6.5
BUILD SUCCESSFUL (total time: 7 seconds)
* run:
Ingrese el porcentaje de asistencias: 90
Ingrese la calificacion del examen final: 10
Ingrese la calificacion de la evaluacion continua: 9
Aprobado: 9.5
BUILD SUCCESSFUL (total time: 15 seconds)
 */
