
package paulatrabajos;

import java.util.Scanner;

/**
 *Realiza un programa que calcula la nota de un trimestre de la asignatura Programación. El programa pedirá las dos notas que ha sacado el alumno en los dos primeros exámenes. Si la media de los dos exámenes da un número mayor o igual a 5, el alumno está aprobado y se mostrará la media. En caso de que la media sea un número menor que 5, el alumno habrá tenido que hacer el examen de recuperación que se califica como 'apto' o 'no apto', por tanto se debe preguntar al usuario
¿Cuál ha sido el resultado de la recuperación? (apto/no apto). Si el resultado de la recuperación es apto, la nota será un 5; en caso contrario, se mantiene la nota media anterior.

 */
public class PaulaTrabajos {
    public static void main(String[] args) {
        double nota1,nota2, media;
        
        Scanner in = new Scanner(System.in);
        System.out.println("INGRESE LA PRIMERA NOTA: ");
        
        nota1= in.nextDouble();
        System.out.println("INGRESE LA SEGUNDAN NOTA:");
        nota2=in.nextDouble();
        media=(nota1+nota2)/2;
        in.nextLine();
        if(media>=3){
            System.out.println("EL ESTUDIANTE APROBO CON UNA MEDIA DE: "+ media);
        }else{
            System.out.println("EL ESTUDIANTE REPROBO EL EXAMEN CON MEDIA DE: "+ media);
            System.out.println("¿cual ha sido el resultado de la recuperacion (apto / no apto)");
            String resultado= in.nextLine();
            if(resultado.equals("apto")){
                media=5;
                System.out.println("su nota finsl es de: "+ media);
                
            }else{
                System.out.println("REPROBO, SU NOTA FINAL ES DE: "+ media);
            }
            
            
            
            
        }
        
       
    }
    
}
