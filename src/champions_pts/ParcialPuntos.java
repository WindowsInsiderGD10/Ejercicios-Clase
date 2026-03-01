package parcial_pts;

import java.util.Scanner;

public class Parcial_Pts {

    public static void main(String[] args) {
        
        Scanner hp = new Scanner(System.in);
        
        String student;
        int f1, f2, f3, total;
        
        String message;
                
        message = "El puntaje del alumno ";
                
        System.out.println("Ingrese el nombre del alumno:");
        student = hp.nextLine();
    
        System.out.println("¿Cuantas preguntas respondio correctamente el alumno " + student + "?");
        f1 = hp.nextInt();
        
        System.out.println("¿Cuantas preguntas respondio incorrectamente el alumno " + student + "?");
        f2 = hp.nextInt();
        
        System.out.println("¿Cuantas preguntas dejo en blanco el alumno " + student + "?");
        f3 = hp.nextInt();
        
        total = (f1*4) - f2;
        
            System.out.println(message + student + " es de " + total + " puntos.");
    }
    
}


// Profe, puse este código aquí en la carpeta de Champions porque al intentar subirlo, me dió múltiples errores y pos eso, me estresé y lo puse aquí. ¿Cómo lo puse? Pues... creé un archivo dentro de esta carpeta del repositorio y Ctrl+C y Ctrl+V XD