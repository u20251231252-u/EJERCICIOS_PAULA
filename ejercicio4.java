
import java.util.Scanner;


/**
 *
 * @author USUARIO
 */
public class ejercicio4 {
    public static void main(String[] args) {
   
   double descuento, valorTotal, numKilos;
   double valorKilo, valorTotKilos;
   Scanner in = new Scanner(System.in);
        System.out.print("Ingrese el valor por kilo de Manzana = ");
        valorKilo =in.nextDouble();
        System.out.print("Ingrese los Kilos a comprar = ");
        numKilos= in.nextDouble();
        
        valorTotKilos=(numKilos*valorKilo);
        
        if (numKilos>0 && numKilos<=2) {
            System.out.println("El valor a pagar es de = " + valorTotKilos);
        }
        
        else if (numKilos>2 && numKilos<=5){
            descuento=valorTotKilos - (valorTotKilos*0.10);
            System.out.println("Felicitaciones tienes un descuento del 10% en tu factura, el valor a pagar antes era = " +valorTotKilos );
            System.out.println("Con el descuento el valor a pagar es = "+descuento);
        }
        
        else if (numKilos>5 && numKilos<=10){
            descuento=valorTotKilos - (valorTotKilos*0.15);
            System.out.println("Felicitaciones tienes un descuento del 15% en tu factura, el valor a pagar antes era = " +valorTotKilos );
            System.out.println("Con el descuento el valor a pagar es = "+descuento);
        }
        
        else if (numKilos>10){
            descuento=valorTotKilos - (valorTotKilos*0.20);
            System.out.println("Felicitaciones tienes un descuento del 20% en tu factura, el valor a pagar antes era = " +valorTotKilos );
            System.out.println("Con el descuento el valor a pagar es = "+descuento);
        }
    
    
    
        
        
        
        
        
        
        
        
        
        
        
        
        
    }
  
}
