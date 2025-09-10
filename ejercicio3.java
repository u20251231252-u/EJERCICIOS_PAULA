package paulatrabajos;
import java.util.Scanner;
/*Un proveedor de reproductores de música ofrece un descuento del 10% sobre el precio sin IVA,
de algún aparato, si esta cuesta U$500 o más. Además, independientemente de esto, ofrece un
5% de descuento si la marca es “NOSY”. Determinar cuánto pagara, con IVA incluido, un cliente
cualquiera por la compra de su aparato. El IVA es del 19%.*/

public class Productor_musica {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double ValorAparatos, Valortotal, Iva = 0.19, Valortotal_iva;
        String Marca;
        System.out.println("¿Cual es el precio del aparato sin iva ?");
        ValorAparatos = in.nextDouble();
        System.out.println("¿ DE QUE MARCA ES EL PRODUCTO ");
        Marca = in.nextLine();
        in.nextLine();

        if (ValorAparatos < 500 && Marca.equals("NOSY")) {
            Valortotal = ValorAparatos - (ValorAparatos * 0.05);
            Valortotal_iva = Valortotal + (Valortotal * Iva);
            System.out.println("COMO ES DE MARCA NOSY TIENES UN DESCUENTO DE 5% " + Valortotal);
            System.out.println("INCLUYENDO EL IVA-19%- EL VALOR A PAGAR ES DE: " + Valortotal_iva);

        } else if (Marca.equals("NOSY") && ValorAparatos >= 500) {
            Valortotal = ValorAparatos - (ValorAparatos * 0.10);
            Valortotal = Valortotal - (Valortotal * 0.05);
            Valortotal_iva = ValorAparatos + (ValorAparatos * Iva);
            /*Valortotal=ValorAparatos+Iva*/
            System.out.println("COMO ES DE MARCA NOSY TIENES UN DESCUENTO DE 5% Y DE 10% " + Valortotal);
            System.out.println("INCLUYENDO EL IVA-19%- EL VALOR A PAGAR ES DE: " + Valortotal_iva);

        } else if (ValorAparatos < 500) {
            Valortotal_iva = ValorAparatos + (ValorAparatos * Iva);
            System.out.println("INCLUYENDO EL IVA-19%- EL VALOR A PAGAR ES DE: " + Valortotal_iva);

        } else if (ValorAparatos <= 500) {
            Valortotal = ValorAparatos - (ValorAparatos * 0.10);
            Valortotal_iva = ValorAparatos + (ValorAparatos * Iva);
            System.out.println("COMPRA IGUAL O MAYOR A 500 TIENES UN DESCUENTO DE 10% " + Valortotal);
            System.out.println("INCLUYENDO EL IVA-19%- EL VALOR A PAGAR ES DE: " + Valortotal_iva);
        }

    }

}
