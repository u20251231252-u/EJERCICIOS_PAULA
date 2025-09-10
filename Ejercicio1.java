
package paulatrabajos;

import java.util.Scanner;

/**
 *
 * @author u20251231252
 */
public class Ejercicios {
    public static void main(String[] args) {
        double totalCompu;
        float descuento,precioCompu, precioTotal, valorTotal, factura;
        Scanner in = new Scanner (System.in);
        System.out.print("Cuantas computadoras compro? : ");
        totalCompu=in.nextDouble();
        precioCompu=500;
        precioTotal=(float) (totalCompu*precioCompu);
        if (totalCompu<5) {
            descuento=(float) (precioTotal*0.10);
            factura=(precioTotal-descuento);
            System.out.println("Se aplico un descuento del 10% en tu fatura su valor inicial era de ="+precioTotal);
            System.out.println("por lo tanto te queda en = "+factura);
            
            
        }
        
        
            else if (totalCompu>=5 && totalCompu<10) {
                    descuento=(float) (precioTotal*0.20);
                    factura=(precioTotal-descuento);
                    System.out.println("Se aplico un descuento del 20% en tu fatura su valor inicial era de ="+precioTotal);
            System.out.println("por lo tanto te queda en = "+factura);
                    }
        
            else {
                descuento=(float) (precioTotal*0.40);
                    factura=(precioTotal-descuento);
                    System.out.println("Se aplico un descuento del 40% en tu fatura su valor inicial era de ="+precioTotal);
            System.out.println("por lo tanto te queda en = "+factura);
                
                
    }
        
    }
    
}
