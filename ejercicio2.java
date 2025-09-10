

package paulatrabajos;

import java.util.Scanner;

/**
 *
 * @author u20251231252
 * En una serviteca se ha establecido una promoción de las llantas marca “Pinchadas”, que consiste
en lo siguiente:
• Si se compran menos de cinco llantas el precio es de U$100 cada una, de U$75 si se
compran de cinco a 10 y de U$50 si se compran más de 10.
• Obtener la cantidad de dinero que una persona tiene que pagar por cada una de las llantas
que compra y la que tiene que pagar por el total de la compra.
 */
public class ejercicio2 {
  // Promocion de llantas  
    public static void main(String[] args) {
        double nLlantas;
        double Total;
        Scanner in  = new Scanner (System.in);
        System.out.println("¡ HOLA ESTAMOS EN PROMO EN LA MARCA PINCHADAS!");
        System.out.print("¿CUANTAS LLANTAS -PINCHADAS. LLEVAS: ");
        nLlantas=in.nextDouble();
        
        if(nLlantas<5){
            Total=nLlantas*100;
            System.out.println("COMPRASTE: "+ nLlantas + " con valor de llanta de 100-- y tu valor a pagar es de:"+ Total);
            
        }else if (nLlantas>=5 && nLlantas<10){
            Total=nLlantas*75;
            System.out.println("COMPRASTE: "+ nLlantas + " con valor de llanta de 75--  y tu valor a pagar es de:"+ Total);
        } else if(nLlantas>10){
            Total=nLlantas*50;
            System.out.println("COMPRASTE: "+ nLlantas + " con valor de llanta de 50-- y tu valor a pagar es de:"+ Total);
        }
        
        
        
        
        
        
        
    }
       
   
   
   
   
}
