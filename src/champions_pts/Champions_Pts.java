
package champions_pts;

import java.util.Scanner;

public class Champions_Pts {

    public static void main(String[] args) {
        
        Scanner jk = new Scanner(System.in);
        
        String team;
        int k1, k2, k3, total;
        String message;
                
        message = "Tu equipo tiene ";
                
        System.out.println("Ingrese el nombre de su equipo:");
        team = jk.nextLine();
    
        System.out.println("¿Cuantos partidos gano " + team + "?");
        k1 = jk.nextInt();
        
        System.out.println("¿Cuantos partidos perdio " + team + "?");
        k2 = jk.nextInt();
        
        System.out.println("¿Cuantos partidos empato " + team + "?");
        k3 = jk.nextInt();
        
        total = (k1*3) + k3;
        
            System.out.println(message + total + " puntos.");
            
    }
    
}
